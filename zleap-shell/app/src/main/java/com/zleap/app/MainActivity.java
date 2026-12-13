// Zleap 全屏 WebView 壳 —— 纯原生（抄 /Volumes/d/ai/zhibo/mobile 的骨架：
// 自定义 MainActivity + 无 Capacitor webDir + GitHub Actions CI 签名构建 + 热更新）。
//
// 缓存策略（用户要求「网页要做缓存 性能优化」）：
//   1. 冷启动秒开：本地缓存 HTML 直接 loadDataWithBaseURL 渲染，不发网络请求
//   2. 在线静默更新：后台线程拉最新 HTML → hash 比对 → 变化才 silent swap
//   3. 离线兜底：缓存即最后内容，一直显示
//   4. 子资源（js/css/图片）仍走 WebView HTTP 栈：带 hash 文件名天然不可变，
//      命中即用，index.html no-cache 后台校验

package com.zleap.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends Activity {

    private static final String TAG = "zleap-shell";
    static final String TARGET_URL = "https://os.zleap.com";
    private static final String PREFS = "zleap_html_cache";
    private static final String KEY_HTML = "index_html";
    private static final String KEY_HASH = "index_hash";
    /** 静默更新最小间隔：避免开机瞬间高频请求（秒开后 5s 再刷新一次即可） */
    private static final long REFETCH_MIN_INTERVAL_MS = 5_000;

    private WebView webView;
    private final ExecutorService bg = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());
    private long lastFetchAt = 0;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ── 全屏：无状态栏/导航栏/内容栏，任何按钮都不留 ──────────────
        // 注意：必须在 setContentView 之后、DecorView attach 之后再调用；
        // 某些 ROM（如 Android 11 广电定制）在 onCreate 早期 getInsetsController()
        // 内部 DecorView 为 null 会直接 NPE，用 post 延后 + onWindowFocusChanged 兜底。

        // 根容器：WebView + 右上角系统设置按钮（桌面模式下唯一可见的原生控件）
        FrameLayout root = new FrameLayout(this);
        webView = new WebView(this);
        root.addView(webView, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));

        // 右上角小齿轮按钮：点开出厂设置应用（vanzeaksettings），图标代码绘制保证全版本一致
        ImageButton settingsBtn = new ImageButton(this);
        settingsBtn.setImageBitmap(drawGearIcon(dp(22)));
        settingsBtn.setBackgroundColor(0x00000000);
        settingsBtn.setAlpha(0.55f);
        settingsBtn.setContentDescription("系统设置");
        FrameLayout.LayoutParams bp = new FrameLayout.LayoutParams(
                dp(44), dp(44), Gravity.TOP | Gravity.END);
        bp.setMargins(0, dp(12), dp(12), 0);
        settingsBtn.setLayoutParams(bp);
        settingsBtn.setOnClickListener(v -> {
            // 优先启动出厂设置应用（广电定制 vanzeaksettings），回退 AOSP Settings
            try {
                startActivity(new Intent().setClassName(
                        "com.vanzeak.vanzeaksettings",
                        "com.vanzeak.vanzeaksettings.ui.activity.SettingsActivity2"));
            } catch (Exception e) {
                Log.w(TAG, "factory settings failed: " + e);
                try {
                    startActivity(new Intent(Settings.ACTION_SETTINGS));
                } catch (Exception ignored) {
                }
            }
        });
        root.addView(settingsBtn);
        setContentView(root);
        getWindow().getDecorView().post(this::hideSystemBars);

        WebSettings ws = webView.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);
        ws.setDatabaseEnabled(true);
        ws.setAllowFileAccess(false);
        ws.setAllowContentAccess(false);
        ws.setMediaPlaybackRequiresUserGesture(false);
        ws.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        ws.setLoadWithOverviewMode(true);
        ws.setUseWideViewPort(true);
        ws.setSupportZoom(false);
        ws.setBuiltInZoomControls(false);
        ws.setDisplayZoomControls(false);

        // ── WebView HTTP 栈缓存：子资源（hash 文件名，不可变）命中即用；
        //    index.html no-cache 走后台校验（下面 loadDataWithBaseURL 已接管主文档）──
        ws.setCacheMode(WebSettings.LOAD_DEFAULT);

        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);

        webView.setWebViewClient(new ShellWebClient());
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onGeolocationPermissionsShowPrompt(String origin,
                    GeolocationPermissions.Callback callback) {
                callback.invoke(origin, true, false);
            }
        });

        // 桌面模式：返回键优先页面后退；无后退则回主页，不退出（避免退回 FallbackHome 黑屏）
        webView.setOnKeyListener((v, keyCode, event) -> {
            if (keyCode == KeyEvent.KEYCODE_BACK && event.getAction() == KeyEvent.ACTION_UP) {
                if (webView.canGoBack()) webView.goBack();
                else webView.loadUrl(TARGET_URL);
                return true;
            }
            return false;
        });

        // ── 缓存秒开 + 后台静默更新 ────────────────────────────────
        String cached = readCachedHtml();
        if (cached != null) {
            // 缓存秒开：直接用本地 HTML 渲染（baseUrl 保留真实 origin，
            // 子资源 js/css 仍走 WebView HTTP 栈缓存与网络）
            webView.loadDataWithBaseURL(TARGET_URL, cached,
                    "text/html", "UTF-8", null);
            Log.i(TAG, "boot from cache, " + cached.length() + " chars");
        } else {
            // 首次运行（无缓存）：直接网络加载
            webView.loadUrl(TARGET_URL);
        }
        // 在线静默更新
        checkUpdateInBackground();

        // ── 热更新：首屏渲染后静默检查新版（不阻塞）──────────────────
        ZleapUpdater.INSTANCE.startCheck(this, currentVersionCode());
    }

    /** 读 HTML 缓存（SharedPreferences 里 base64 存储）。 */
    private String readCachedHtml() {
        try {
            SharedPreferences sp = getSharedPreferences(PREFS, MODE_PRIVATE);
            String b64 = sp.getString(KEY_HTML, null);
            if (b64 == null || b64.isEmpty()) return null;
            return new String(Base64.decode(b64, Base64.DEFAULT), "UTF-8");
        } catch (Exception e) {
            return null;
        }
    }

    /** 后台线程拉最新 HTML：成功则存缓存；内容变化 → 主线程 silent swap。 */
    private void checkUpdateInBackground() {
        bg.execute(() -> {
            try {
                if (System.currentTimeMillis() - lastFetchAt < REFETCH_MIN_INTERVAL_MS) {
                    return; // 5s 内不重复请求
                }
                lastFetchAt = System.currentTimeMillis();

                HttpURLConnection conn = (HttpURLConnection)
                        new URL(TARGET_URL).openConnection();
                conn.setRequestProperty("Accept-Encoding", "identity");
                conn.setConnectTimeout(8000);
                conn.setReadTimeout(10000);
                conn.setInstanceFollowRedirects(true);
                int code = conn.getResponseCode();
                if (code != 200) {
                    conn.disconnect();
                    return;
                }
                String fresh = readStream(conn);
                conn.disconnect();

                String hash = sha256(fresh);
                SharedPreferences sp = getSharedPreferences(PREFS, MODE_PRIVATE);
                String oldHash = sp.getString(KEY_HASH, null);
                if (!hash.equals(oldHash)) {
                    // 内容变了 → 存缓存并 silent swap（同一 baseURL，WebView 平滑替换）
                    sp.edit()
                            .putString(KEY_HTML, Base64.encodeToString(
                                    fresh.getBytes("UTF-8"), Base64.DEFAULT))
                            .putString(KEY_HASH, hash)
                            .apply();
                    Log.i(TAG, "html updated, silent swap");
                    main.post(() -> webView.loadDataWithBaseURL(
                            TARGET_URL, fresh, "text/html", "UTF-8", null));
                } else {
                    Log.i(TAG, "html unchanged");
                }
            } catch (Exception e) {
                Log.w(TAG, "bg fetch failed: " + e);
            }
        });
    }

    /** 强制刷新（错误页重试键用）：忽略间隔直接拉。 */
    void forceRefresh() {
        lastFetchAt = 0;
        checkUpdateInBackground();
    }

    private static String readStream(HttpURLConnection conn) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (InputStream in = conn.getInputStream()) {
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) bos.write(buf, 0, n);
        }
        return new String(bos.toByteArray(), "UTF-8");
    }

    private static String sha256(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] d = md.digest(s.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(d.length * 2);
            for (byte b : d) sb.append(Character.forDigit((b >> 4) & 0xF, 16))
                                  .append(Character.forDigit(b & 0xF, 16));
            return sb.toString();
        } catch (Exception e) {
            return String.valueOf(s.length());
        }
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    /** 小齿轮图标（代码绘制，API 21+ 全版本一致，不依赖系统资源）。 */
    private android.graphics.Bitmap drawGearIcon(int sizePx) {
        android.graphics.Bitmap bmp = android.graphics.Bitmap.createBitmap(
                sizePx, sizePx, android.graphics.Bitmap.Config.ARGB_8888);
        android.graphics.Canvas c = new android.graphics.Canvas(bmp);
        float cx = sizePx / 2f, cy = sizePx / 2f;
        float outerR = sizePx * 0.42f, innerR = sizePx * 0.30f, holeR = sizePx * 0.14f;
        android.graphics.Paint p = new android.graphics.Paint(
                android.graphics.Paint.ANTI_ALIAS_FLAG);
        p.setColor(0xFFB8C0D0);
        p.setStyle(android.graphics.Paint.Style.FILL);
        // 齿轮齿（12 个矩形绕圆心旋转）
        for (int i = 0; i < 12; i++) {
            c.save();
            c.rotate(i * 30f, cx, cy);
            c.drawRect(cx - outerR * 0.13f, cy - outerR,
                       cx + outerR * 0.13f, cy - outerR * 0.72f, p);
            c.restore();
        }
        // 主体圆 + 中心孔
        c.drawCircle(cx, cy, innerR, p);
        p.setColor(0x00000000);
        p.setXfermode(new android.graphics.PorterDuffXfermode(
                android.graphics.PorterDuff.Mode.CLEAR));
        c.drawCircle(cx, cy, holeR, p);
        p.setXfermode(null);
        return bmp;
    }

    /** 当前安装包的 versionCode（热更新比对用）。 */
    private int currentVersionCode() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
        } catch (Exception e) {
            return 1;
        }
    }

    /** 全屏：沉浸式、无任何系统栏。 */
    private void hideSystemBars() {
        try {
            Window w = getWindow();
            w.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
                    WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                WindowInsetsController ctrl = w.getInsetsController();
                if (ctrl != null) {
                    ctrl.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                    ctrl.setSystemBarsAppearance(0,
                            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS);
                    ctrl.setSystemBarsBehavior(
                            WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
                }
            } else {
                w.getDecorView().setSystemUiVisibility(
                        View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
            }
        } catch (Throwable t) {
            // 某些 ROM 上 getInsetsController() 内部 DecorView 尚未 attach 会 NPE；
            // 全屏失败不影响 WebView 主体，忽略即可（onWindowFocusChanged 会再试）。
            Log.w(TAG, "hideSystemBars ignored: " + t);
        }
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideSystemBars();
    }

    /** 断网/加载失败 → 内嵌错误页（全屏，无任何 UI 残留）+ 手动重试。 */
    private void showErrorPage() {
        webView.loadDataWithBaseURL(null,
                "<html><head><meta name='viewport' content='width=device-width,initial-scale=1'>"
                + "<style>html,body{margin:0;height:100%;background:#0b0f19;color:#e6e9f0;"
                + "font-family:-apple-system,sans-serif;display:flex;align-items:center;"
                + "justify-content:center;text-align:center}"
                + "h1{font-size:18px;font-weight:600}p{font-size:13px;color:#8b93a7;line-height:1.8}"
                + "button{margin-top:18px;padding:10px 28px;border:0;border-radius:8px;"
                + "background:#2f6bff;color:#fff;font-size:14px}</style></head>"
                + "<body><div><h1>网络不可用</h1><p>无法连接 os.zleap.com<br/>请检查网络后重试</p>"
                + "<button onclick='location.reload()'>重试</button></div></body></html>",
                "text/html", "UTF-8", null);
    }

    private class ShellWebClient extends WebViewClient {

        @Override
        public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest req) {
            Uri u = req.getUrl();
            String host = u.getHost() == null ? "" : u.getHost().toLowerCase();
            // 只放行 zleap.com 及其子域，其他一律拦回主站（防第三方跳转钓鱼）
            if (host.equals("zleap.com") || host.endsWith(".zleap.com")
                    || host.equals("os.zleap.com")) {
                return false;
            }
            v.loadUrl(TARGET_URL);
            return true;
        }

        @Override
        public void onReceivedError(WebView v, WebResourceRequest req,
                android.webkit.WebResourceError err) {
            if (req.isForMainFrame()) {
                Log.w(TAG, "main frame error: " + err.getDescription());
                showErrorPage();
            }
        }

        @Override
        public void onReceivedHttpError(WebView v, WebResourceRequest req,
                android.webkit.WebResourceResponse resp) {
            if (req.isForMainFrame() && resp.getStatusCode() >= 500) {
                Log.w(TAG, "http error " + resp.getStatusCode());
                showErrorPage();
            }
        }

        @Override
        public void onPageFinished(WebView v, String url) {
            Log.i(TAG, "page finished: " + url);
        }
    }
}