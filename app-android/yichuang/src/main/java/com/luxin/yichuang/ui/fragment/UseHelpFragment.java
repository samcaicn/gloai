package com.luxin.yichuang.ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import butterknife.BindView;
import com.luxin.yichuang.R;
import com.luxin.yichuang.ui.fragment.UseHelpFragment;
import com.sgl.library.view.LollipopFixedWebView;
import com.six.common.base.BaseFragment;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UseHelpFragment extends BaseFragment {
    public static final FrameLayout.LayoutParams l = new FrameLayout.LayoutParams(-1, glide.w_.a.m.c.x() - glide.w_.a.m.c.w());
    public String g = "http://go.ycxj.top/yc/h5/index.html#/pages/yichuang/course";
    public View h;
    public WebChromeClient.CustomViewCallback i;

    @BindView(R.id.iv_search_tip)
    public ImageView ivSearchTip;
    public e j;
    public boolean k;

    @BindView(R.id.fl_video)
    public FrameLayout mLayout;

    @BindView(2131363684)
    public ProgressBar mProgressBar;

    @BindView(2131365824)
    public LollipopFixedWebView webView;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            UseHelpFragment.this.ivSearchTip.setVisibility(8);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            super.onHideCustomView();
            if (UseHelpFragment.this.h == null) {
                return;
            }
            UseHelpFragment.this.G(true);
            ((FrameLayout) UseHelpFragment.this.e().getWindow().getDecorView()).removeView(UseHelpFragment.this.j);
            UseHelpFragment.this.j = null;
            UseHelpFragment.this.h = null;
            UseHelpFragment.this.i.onCustomViewHidden();
            UseHelpFragment.this.webView.setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i != 100) {
                ProgressBar progressBar = UseHelpFragment.this.mProgressBar;
                if (progressBar != null) {
                    progressBar.setVisibility(0);
                    UseHelpFragment.this.mProgressBar.setProgress(i);
                    return;
                }
                return;
            }
            ProgressBar progressBar2 = UseHelpFragment.this.mProgressBar;
            if (progressBar2 != null) {
                progressBar2.setVisibility(8);
            }
            if (UseHelpFragment.this.k) {
                UseHelpFragment.this.H();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            if (UseHelpFragment.this.h != null) {
                customViewCallback.onCustomViewHidden();
                return;
            }
            FrameLayout frameLayout = (FrameLayout) UseHelpFragment.this.e().getWindow().getDecorView();
            UseHelpFragment.this.j = new e(UseHelpFragment.this.e());
            e eVar = UseHelpFragment.this.j;
            FrameLayout.LayoutParams layoutParams = UseHelpFragment.l;
            eVar.addView(view, layoutParams);
            frameLayout.addView(UseHelpFragment.this.j, layoutParams);
            UseHelpFragment.this.G(false);
            UseHelpFragment.this.h = view;
            UseHelpFragment.this.i = customViewCallback;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements DownloadListener {
        public c() {
        }

        @Override // android.webkit.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            UseHelpFragment.this.e().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends WebViewClient {
        public String a;

        public d() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            this.a = str;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            try {
                if (TextUtils.isEmpty(this.a) || !this.a.equals(str)) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                if (!str.startsWith("http:") && !str.startsWith("https:")) {
                    UseHelpFragment.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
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
    public static class e extends FrameLayout {
        public e(Context context) {
            super(context);
            setBackgroundColor(context.getResources().getColor(android.R.color.black));
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                LollipopFixedWebView lollipopFixedWebView = UseHelpFragment.this.webView;
                if (lollipopFixedWebView == null || !lollipopFixedWebView.canGoBack()) {
                    return;
                }
                UseHelpFragment.this.webView.goBack();
            }
        }

        public f() {
        }

        public /* synthetic */ f(UseHelpFragment useHelpFragment, a aVar) {
            this();
        }

        @JavascriptInterface
        public void goBack() {
            UseHelpFragment.this.e().runOnUiThread(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void D() {
        LollipopFixedWebView lollipopFixedWebView = this.webView;
        if (lollipopFixedWebView == null) {
            return;
        }
        lollipopFixedWebView.setWebChromeClient(new b());
        WebSettings settings = this.webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(2);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setDefaultTextEncodingName("UTF-8");
        HashMap hashMap = new HashMap();
        String c2 = glide.w_.a.b.b.c();
        if (glide.w_.a.b.b.n()) {
            this.g += "?userToken=" + glide.w_.a.b.b.k();
        }
        if (TextUtils.isEmpty(c2)) {
            this.webView.loadUrl(this.g);
        } else {
            hashMap.put("equipmentToken", c2);
            this.webView.loadUrl(this.g, hashMap);
        }
        this.webView.addJavascriptInterface(new f(this, null), "Android");
        glide.w_.a.m.a.a("loadUrl:" + this.g);
        this.webView.setDownloadListener(new c());
        this.webView.setWebViewClient(new d());
    }

    public static UseHelpFragment E() {
        return new UseHelpFragment();
    }

    public boolean B() {
        LollipopFixedWebView lollipopFixedWebView = this.webView;
        if (lollipopFixedWebView == null || !lollipopFixedWebView.canGoBack()) {
            return false;
        }
        this.webView.goBack();
        return true;
    }

    public void F(boolean z) {
        this.k = z;
    }

    public final void G(boolean z) {
        e().getWindow().setFlags(z ? 0 : 1024, 1024);
    }

    public void H() {
        this.ivSearchTip.setVisibility(0);
        e().m().postDelayed(new a(), 3000L);
        this.k = false;
    }

    public final void I() {
        e().m().postDelayed(new Runnable() { // from class: glide.r_.a.o.b.a
            @Override // java.lang.Runnable
            public final void run() {
                UseHelpFragment.this.D();
            }
        }, 300L);
    }

    @Override // com.six.common.base.BaseFragment
    public int d() {
        return R.layout.fragment_use_help;
    }

    @Override // com.six.common.base.BaseFragment
    public void g() {
    }

    @Override // com.six.common.base.BaseFragment
    public void h(View view) {
        I();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment
    public void onResume() {
        super.onResume();
        if (this.mProgressBar.getVisibility() == 8 && this.k) {
            H();
        }
    }
}
