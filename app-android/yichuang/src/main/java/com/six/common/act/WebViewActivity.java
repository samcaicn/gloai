package com.six.common.act;

import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.sgl.library.view.LollipopFixedWebView;
import com.six.common.act.WebViewActivity;
import com.six.common.app.CommonApp;
import com.six.common.base.BaseActivity;
import java.io.File;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class WebViewActivity extends BaseActivity {
    public static final FrameLayout.LayoutParams v = new FrameLayout.LayoutParams(-1, -1);
    public LollipopFixedWebView g;
    public ProgressBar h;
    public String i;
    public String j;
    public boolean k;
    public boolean l;
    public View m;
    public j n;
    public WebChromeClient.CustomViewCallback o;
    public boolean p;
    public String q;
    public Uri r;
    public Intent s;
    public ValueCallback<Uri> t;
    public ValueCallback<Uri[]> u;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewActivity.this.E();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends WebChromeClient {
        public b() {
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.six.common.base.BaseActivity, com.six.common.act.WebViewActivity, android.app.Activity] */
        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            if (WebViewActivity.this.m == null) {
                return;
            }
            var r0 = WebViewActivity.this;
            r0.l();
            ((FrameLayout) r0.getWindow().getDecorView()).removeView(WebViewActivity.this.n);
            WebViewActivity.this.n = null;
            WebViewActivity.this.m = null;
            WebViewActivity.this.o.onCustomViewHidden();
            WebViewActivity.this.g.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i != 100) {
                ProgressBar progressBar = WebViewActivity.this.h;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                    WebViewActivity.this.h.setProgress(i);
                    return;
                }
                return;
            }
            ProgressBar progressBar2 = WebViewActivity.this.h;
            if (progressBar2 != null) {
                progressBar2.setVisibility(8);
            }
            if (!TextUtils.isEmpty(WebViewActivity.this.j) || TextUtils.isEmpty(webView.getTitle())) {
                return;
            }
            WebViewActivity.this.e.setTitle(webView.getTitle());
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.six.common.base.BaseActivity, com.six.common.act.WebViewActivity, android.app.Activity] */
        /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context, com.six.common.base.BaseActivity, com.six.common.act.WebViewActivity] */
        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            if (WebViewActivity.this.m != null) {
                customViewCallback.onCustomViewHidden();
                return;
            }
            var r0 = WebViewActivity.this;
            r0.l();
            FrameLayout frameLayout = (FrameLayout) r0.getWindow().getDecorView();
            WebViewActivity webViewActivity = WebViewActivity.this;
            var r3 = WebViewActivity.this;
            r3.l();
            webViewActivity.n = new j(r3);
            j jVar = WebViewActivity.this.n;
            FrameLayout.LayoutParams layoutParams = WebViewActivity.v;
            jVar.addView(view, layoutParams);
            frameLayout.addView(WebViewActivity.this.n, layoutParams);
            WebViewActivity.this.m = view;
            WebViewActivity.this.o = customViewCallback;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            WebViewActivity.this.u = valueCallback;
            if (fileChooserParams.getMode() == 0) {
                WebViewActivity.this.b0();
            } else if (fileChooserParams.getMode() == 1) {
                WebViewActivity.this.a0();
            }
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements DownloadListener {
        public c() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            WebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends WebViewClient {
        public d() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            WebViewActivity.this.q = str;
            glide.w_.a.m.a.b("aaat", "onPageStarted_startUrl:" + WebViewActivity.this.q);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            glide.w_.a.m.a.b("aaat", "shouldOverrideUrlLoading_url:" + str);
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            try {
                if (str.startsWith("weixin://")) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    WebViewActivity.this.startActivity(intent);
                    WebViewActivity.this.p = true;
                    if (WebViewActivity.this.g.canGoBack()) {
                        WebViewActivity.this.g.goBack();
                    }
                    return true;
                }
                if (TextUtils.isEmpty(WebViewActivity.this.q) || !WebViewActivity.this.q.equals(str)) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                if (!str.startsWith("http:") && !str.startsWith("https:")) {
                    WebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    return true;
                }
                webView.loadUrl(str);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements View.OnLongClickListener {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements DialogInterface.OnClickListener {
            public final /* synthetic */ WebView.HitTestResult a;

            /* renamed from: com.six.common.act.WebViewActivity$e$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
            public class C0163a implements glide.g_.a.n.d<File> {
                public C0163a() {
                }

                public boolean a(@Nullable GlideException glideException, Object obj, glide.g_.a.n.h.j<File> jVar, boolean z) {
                    WebViewActivity.this.o();
                    return false;
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context, com.six.common.base.BaseActivity, com.six.common.act.WebViewActivity] */
                /* renamed from: c, reason: merged with bridge method [inline-methods] */
                public boolean b(File file, Object obj, glide.g_.a.n.h.j<File> jVar, DataSource dataSource, boolean z) {
                    String str = glide.w_.a.m.e.o() + File.separator + System.currentTimeMillis() + ".jpg";
                    glide.w_.a.m.e.d(file, str);
                    var r1 = WebViewActivity.this;
                    r1.l();
                    glide.w_.a.m.e.B(r1, str);
                    glide.w_.a.m.b.f("图片保存成功");
                    WebViewActivity.this.o();
                    return false;
                }
            }

            public a(WebView.HitTestResult hitTestResult) {
                this.a = hitTestResult;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                WebViewActivity.this.C("正在保存图片，请稍后...");
                String extra = this.a.getExtra();
                WebViewActivity webViewActivity = WebViewActivity.this;
                webViewActivity.l();
                glide.g_.a.e m = glide.g_.a.b.w(webViewActivity).m();
                m.G0(extra);
                m.C0(new C0163a());
                m.J0();
            }
        }

        public e() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context, com.six.common.base.BaseActivity, com.six.common.act.WebViewActivity] */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            WebView.HitTestResult hitTestResult = WebViewActivity.this.g.getHitTestResult();
            if (hitTestResult.getType() != 5 && hitTestResult.getType() != 8) {
                return false;
            }
            var r1 = WebViewActivity.this;
            r1.l();
            new AlertDialog.Builder(r1).setItems(new String[]{"保存图片"}, new a(hitTestResult)).show();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == 0) {
                WebViewActivity.this.Y();
            } else {
                WebViewActivity.this.Z();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements DialogInterface.OnClickListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (i == 0) {
                WebViewActivity.this.Y();
            } else if (i == 1) {
                WebViewActivity.this.Z();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LollipopFixedWebView lollipopFixedWebView;
            if (!WebViewActivity.this.p || (lollipopFixedWebView = WebViewActivity.this.g) == null) {
                return;
            }
            lollipopFixedWebView.loadUrl("javascript:flush()");
            glide.w_.a.m.a.b("aaat", "调用JS");
            WebViewActivity.this.p = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements DialogInterface.OnCancelListener {
        public i() {
        }

        public /* synthetic */ i(WebViewActivity webViewActivity, a aVar) {
            this();
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            WebViewActivity.this.V();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class j extends FrameLayout {
        public j(Context context) {
            super(context);
            setBackgroundColor(context.getResources().getColor(R.color.black));
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ String a;

            public a(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                WebViewActivity.this.e.setTitle(this.a);
            }
        }

        public k() {
        }

        public /* synthetic */ k(WebViewActivity webViewActivity, a aVar) {
            this();
        }

        @JavascriptInterface
        public void finish() {
            WebViewActivity.this.finish();
        }

        @JavascriptInterface
        public void qrCode(String str, String str2) {
            glide.w_.a.d.b bVar = new glide.w_.a.d.b(4);
            bVar.f(str);
            bVar.g(str2);
            q.a.a.c.c().l(bVar);
        }

        @JavascriptInterface
        public void setTitleName(String str) {
            glide.w_.a.m.a.b("aaat", "titleName:" + str);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            WebViewActivity.this.m().post(new a(str));
        }

        @JavascriptInterface
        public void share(String str, String str2, String str3) {
            glide.w_.a.d.b bVar = new glide.w_.a.d.b(3);
            bVar.f(str);
            bVar.e(str2);
            bVar.g(str3);
            q.a.a.c.c().l(bVar);
        }

        @JavascriptInterface
        public void skipBindWx() {
            glide.w_.a.m.a.b("aaat", "skipBindWx:");
            q.a.a.c.c().l(new glide.w_.a.d.b(1));
        }

        @JavascriptInterface
        public void skipVip() {
            glide.w_.a.m.a.b("aaat", "skipVip:");
            q.a.a.c.c().l(new glide.w_.a.d.b(2));
            WebViewActivity.this.finish();
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [android.content.Context, com.six.common.base.BaseActivity, com.six.common.act.WebViewActivity] */
        @JavascriptInterface
        public void skipWebView(String str, String str2) {
            glide.w_.a.m.a.b("aaat", "url:" + str + ",title:" + str2);
            var r0 = WebViewActivity.this;
            r0.l();
            WebViewActivity.d0(r0, str2, str, false);
        }

        @JavascriptInterface
        public void wxKf() {
            q.a.a.c.c().l(new glide.w_.a.d.b(5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void X(String str) {
        this.g.setWebChromeClient(new b());
        WebSettings settings = this.g.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(2);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setDefaultTextEncodingName("UTF-8");
        settings.setPluginState(WebSettings.PluginState.ON);
        a aVar = null;
        this.g.addJavascriptInterface(new k(this, aVar), "android");
        this.g.addJavascriptInterface(new k(this, aVar), "Android");
        this.g.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        glide.t_.a.f.b("webUrl:" + str);
        if (this.k) {
            HashMap hashMap = new HashMap();
            String c2 = glide.w_.a.b.b.c();
            if (TextUtils.isEmpty(c2)) {
                this.g.loadUrl(str);
            } else {
                hashMap.put("equipmentToken", c2);
                hashMap.put("userToken", glide.w_.a.b.b.k());
                String str2 = str + "?userToken=" + glide.w_.a.b.b.k() + "&equipmentToken=" + c2;
                this.g.loadUrl(str2, hashMap);
                glide.t_.a.f.b("url:" + str2);
            }
        } else {
            this.g.loadUrl(str);
        }
        this.g.setDownloadListener(new c());
        this.g.setWebViewClient(new d());
        this.g.setOnLongClickListener(new e());
    }

    public static void d0(Context context, String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str2) && str2.startsWith("www")) {
            str2 = "http://" + str2;
        }
        Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
        intent.putExtra("titleName", str);
        intent.putExtra("loadUrl", str2);
        intent.putExtra("isAddHead", z);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void e0(Context context, String str, String str2, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str2) && str2.startsWith("www")) {
            str2 = "http://" + str2;
        }
        Intent intent = new Intent(context, (Class<?>) WebViewActivity.class);
        intent.putExtra("titleName", str);
        intent.putExtra("loadUrl", str2);
        intent.putExtra("isAddHead", z);
        intent.putExtra("isShowTitleBar", z2);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // com.six.common.base.BaseActivity
    public void E() {
        if (this.g.canGoBack()) {
            this.g.goBack();
        } else {
            super.E();
        }
    }

    public final void V() {
        ValueCallback<Uri[]> valueCallback = this.u;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.u = null;
        }
        ValueCallback<Uri> valueCallback2 = this.t;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
            this.t = null;
        }
    }

    public final void Y() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            Intent createChooser = Intent.createChooser(intent, null);
            this.s = createChooser;
            startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            e2.printStackTrace();
            V();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        try {
            String o = glide.w_.a.m.e.o();
            File file = new File(o);
            if (!file.exists() && !file.mkdirs()) {
                V();
                return;
            }
            File file2 = new File(o, System.currentTimeMillis() + ".jpg");
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 24) {
                this.r = FileProvider.getUriForFile(this, CommonApp.e().getPackageName() + ".fileProvider", file2);
            } else {
                this.r = Uri.fromFile(file2);
            }
            Intent intent = new Intent();
            if (i2 >= 24) {
                intent.addFlags(1);
            }
            intent.setAction("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", this.r);
            startActivityForResult(intent, 2);
        } catch (Exception e2) {
            e2.printStackTrace();
            V();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setOnCancelListener(new i(this, null));
        builder.setTitle("请选择操作");
        builder.setItems(new String[]{"相册", "拍照"}, new g()).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b0() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setOnCancelListener(new i(this, null));
        builder.setTitle("请选择操作");
        builder.setItems(new String[]{"相册", "拍照"}, new f()).show();
    }

    public final void c0(final String str) {
        this.g.setVisibility(0);
        m().postDelayed(new Runnable() { // from class: glide.w_.a.a.a
            @Override // java.lang.Runnable
            public final void run() {
                WebViewActivity.this.X(str);
            }
        }, 300L);
    }

    @Override // com.six.common.base.BaseActivity
    public int n() {
        return com.six.common.R.layout.activity_web_view;
    }

    @Override // com.six.common.base.BaseActivity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 != -1) {
            V();
            return;
        }
        if (i2 == 1) {
            Uri l = glide.w_.a.m.e.l(intent, this.s);
            if (l == null) {
                V();
                return;
            }
            ValueCallback<Uri[]> valueCallback = this.u;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(new Uri[]{l});
                this.u = null;
                return;
            }
            ValueCallback<Uri> valueCallback2 = this.t;
            if (valueCallback2 != null) {
                valueCallback2.onReceiveValue(l);
                this.t = null;
                return;
            }
            return;
        }
        if (i2 == 2) {
            ValueCallback<Uri[]> valueCallback3 = this.u;
            if (valueCallback3 != null) {
                valueCallback3.onReceiveValue(new Uri[]{this.r});
                this.u = null;
                return;
            } else {
                if (this.t != null) {
                    this.t.onReceiveValue(intent == null ? this.r : intent.getData());
                    this.t = null;
                    return;
                }
                return;
            }
        }
        if (i2 != 3) {
            return;
        }
        if (intent == null) {
            V();
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            V();
            return;
        }
        ValueCallback<Uri[]> valueCallback4 = this.u;
        if (valueCallback4 != null) {
            valueCallback4.onReceiveValue(new Uri[]{data});
            this.u = null;
            return;
        }
        ValueCallback<Uri> valueCallback5 = this.t;
        if (valueCallback5 != null) {
            valueCallback5.onReceiveValue(data);
            this.t = null;
        }
    }

    public void onBackPressed() {
        if (this.g.canGoBack()) {
            this.g.goBack();
        } else {
            super/*androidx.activity.ComponentActivity*/.onBackPressed();
        }
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onDestroy() {
        super.onDestroy();
        V();
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onPause() {
        super.onPause();
        glide.w_.a.m.a.b("aaat", "onPause:");
    }

    @Override // com.six.common.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onResume() {
        super.onResume();
        glide.w_.a.m.a.b("aaat", "onResume_skipWxPay:" + this.p);
        m().postDelayed(new h(), 500L);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity
    public void onStop() {
        super.onStop();
        glide.w_.a.m.a.b("aaat", "onStop:");
    }

    @Override // com.six.common.base.BaseActivity
    public void p() {
    }

    @Override // com.six.common.base.BaseActivity
    public void q() {
        this.g = (LollipopFixedWebView) findViewById(com.six.common.R.id.web_view);
        this.h = (ProgressBar) findViewById(com.six.common.R.id.progress_bar);
        View findViewById = findViewById(com.six.common.R.id.view_state_bar_bg);
        ImageView imageView = (ImageView) findViewById(com.six.common.R.id.iv_web_view_back);
        findViewById.setVisibility(8);
        imageView.setVisibility(8);
        c0(this.i);
        if (!this.l) {
            this.e.setVisibility(8);
            findViewById.setVisibility(0);
            findViewById.getLayoutParams().height = glide.w_.a.m.c.z();
        }
        if (TextUtils.equals(this.j, "智能客服")) {
            findViewById.setVisibility(0);
            findViewById.getLayoutParams().height = glide.w_.a.m.c.z();
            this.e.setVisibility(8);
            findViewById.setBackgroundColor(Color.parseColor("#0094FE"));
            imageView.setVisibility(0);
            imageView.setOnClickListener(new a());
        }
        this.e.setTitle(this.j);
        this.e.setIvBg(com.six.common.R.color.white);
        this.e.f(0);
        if (TextUtils.equals("返回", this.j)) {
            this.e.e();
        } else {
            this.e.a();
        }
    }

    @Override // com.six.common.base.BaseActivity
    public void v(Intent intent) {
        super.v(intent);
        this.i = intent.getStringExtra("loadUrl");
        this.j = intent.getStringExtra("titleName");
        this.k = intent.getBooleanExtra("isAddHead", false);
        this.l = intent.getBooleanExtra("isShowTitleBar", true);
    }
}
