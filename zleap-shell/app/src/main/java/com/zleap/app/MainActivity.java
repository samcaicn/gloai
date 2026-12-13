// Zleap 全屏 WebView 壳 —— 纯原生（抄 /Volumes/d/ai/zhibo/mobile 的骨架：
// 自定义 MainActivity + 无 Capacitor webDir + GitHub Actions CI 签名构建 + 热更新）。
//
// 缓存策略（用户要求「离线不刷新，在线即时加载但不刷新」）：
//   引擎 = WebView 自己的 HTTP 栈协商缓存 + SW 为辅
//   - LOAD_DEFAULT：命中且无失效 → 完全不请求（离线秒开，无刷新）
//   - 命中但 no-cache（index.html）→ 后台校验，拿到新内容立刻渲染；
//     已加载页面不动（在线无需整页刷新）
//   - 未命中 → 正常网络加载；离线时显示错误页 + 重试按钮

package com.zleap.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {

    private static final String TAG = "zleap-shell";
    static final String TARGET_URL = "https://os.zleap.com";

    private WebView webView;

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

        // 右上角齿轮按钮：点开系统设置（WiFi/网络等），不覆盖 WebView 主体
        ImageButton settingsBtn = new ImageButton(this);
        settingsBtn.setImageResource(android.R.drawable.ic_menu_manage);
        settingsBtn.setBackgroundColor(0x00000000);
        settingsBtn.setAlpha(0.55f);
        settingsBtn.setContentDescription("系统设置");
        FrameLayout.LayoutParams bp = new FrameLayout.LayoutParams(
                dp(44), dp(44), Gravity.TOP | Gravity.END);
        bp.setMargins(0, dp(12), dp(12), 0);
        settingsBtn.setLayoutParams(bp);
        settingsBtn.setOnClickListener(v -> {
            try {
                startActivity(new Intent(Settings.ACTION_SETTINGS));
            } catch (Exception e) {
                Log.w(TAG, "open settings failed: " + e);
                try {
                    startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS));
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

        // ── 缓存策略核心：LOAD_DEFAULT
        //    命中 & 未失效 → 用缓存，不发网络请求（离线秒开不刷新）
        //    命中 & no-cache → 后台校验；新内容直接替换渲染（页面不整页刷新）
        //    未命中 → 正常网络加载（离线失败进错误页，可重试）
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

        // 启动即加载目标站点
        webView.loadUrl(TARGET_URL);

        // ── 热更新：首屏渲染后静默检查新版（不阻塞）──────────────────
        ZleapUpdater.INSTANCE.startCheck(this, currentVersionCode());
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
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

    /** 断网/加载失败 → 内嵌错误页（全屏，无任何 UI 残留）。 */
    private void showErrorPage(int resId) {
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
                showErrorPage(0);
            }
        }

        @Override
        public void onReceivedHttpError(WebView v, WebResourceRequest req,
                android.webkit.WebResourceResponse resp) {
            if (req.isForMainFrame() && resp.getStatusCode() >= 500) {
                Log.w(TAG, "http error " + resp.getStatusCode());
                showErrorPage(0);
            }
        }

        @Override
        public void onPageFinished(WebView v, String url) {
            Log.i(TAG, "page finished: " + url);
        }
    }
}