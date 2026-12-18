package com.alipay.sdk.widget;

import android.content.Context;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import glide.c_.b.j.k;
import glide.c_.b.k.n;
import glide.c_.b.k.p;
import glide.c_.b.k.q;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class WebViewWindow extends LinearLayout {

    /* renamed from: k, reason: collision with root package name */
    public static Handler f9324k = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public ImageView f9325a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f9326b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f9327c;

    /* renamed from: d, reason: collision with root package name */
    public ProgressBar f9328d;

    /* renamed from: e, reason: collision with root package name */
    public WebView f9329e;

    /* renamed from: f, reason: collision with root package name */
    public a f9330f;

    /* renamed from: g, reason: collision with root package name */
    public b f9331g;

    /* renamed from: h, reason: collision with root package name */
    public c f9332h;

    /* renamed from: i, reason: collision with root package name */
    public View.OnClickListener f9333i;

    /* renamed from: j, reason: collision with root package name */
    public final float f9334j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface a {
        boolean a(WebViewWindow webViewWindow, String str, String str2, String str3, JsPromptResult jsPromptResult);

        void e(WebViewWindow webViewWindow, String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface b {
        boolean b(WebViewWindow webViewWindow, SslErrorHandler sslErrorHandler, SslError sslError);

        boolean c(WebViewWindow webViewWindow, String str);

        boolean f(WebViewWindow webViewWindow, int i2, String str, String str2);

        boolean g(WebViewWindow webViewWindow, String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface c {
        void d(WebViewWindow webViewWindow);

        void h(WebViewWindow webViewWindow);
    }

    public WebViewWindow(Context context) {
        this(context, null);
    }

    public WebViewWindow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9333i = new n(this);
        this.f9334j = context.getResources().getDisplayMetrics().density;
        setOrientation(1);
        d(context);
        j(context);
        l(context);
    }

    public final int a(int i2) {
        return (int) (i2 * this.f9334j);
    }

    public void c() {
        removeAllViews();
        this.f9329e.removeAllViews();
        this.f9329e.setWebViewClient(null);
        this.f9329e.setWebChromeClient(null);
        this.f9329e.destroy();
    }

    public final void d(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setBackgroundColor(-218103809);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        ImageView imageView = new ImageView(context);
        this.f9325a = imageView;
        imageView.setOnClickListener(this.f9333i);
        this.f9325a.setScaleType(ImageView.ScaleType.CENTER);
        this.f9325a.setImageDrawable(k.a("iVBORw0KGgoAAAANSUhEUgAAAEgAAABIBAMAAACnw650AAAAFVBMVEUAAAARjusRkOkQjuoRkeoRj+oQjunya570AAAABnRSTlMAinWeSkk7CjRNAAAAZElEQVRIx+3MOw6AIBQF0YsrMDGx1obaLeGH/S9BQgkJ82rypp4ceTN1ilvyKizmZIAyU7FML0JVYig55BBAfQ2EU4V4CpZJ+2AiSj11C6rUoTannBpRn4W6xNQjLBSI2+TN0w/+3HT2wPClrQAAAABJRU5ErkJggg==", context));
        this.f9325a.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.f9325a, new LinearLayout.LayoutParams(-2, -2));
        View view = new View(context);
        view.setBackgroundColor(-2500135);
        linearLayout.addView(view, new LinearLayout.LayoutParams(a(1), a(25)));
        TextView textView = new TextView(context);
        this.f9326b = textView;
        textView.setTextColor(-15658735);
        this.f9326b.setTextSize(17.0f);
        this.f9326b.setMaxLines(1);
        this.f9326b.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(a(17), 0, 0, 0);
        layoutParams.weight = 1.0f;
        linearLayout.addView(this.f9326b, layoutParams);
        ImageView imageView2 = new ImageView(context);
        this.f9327c = imageView2;
        imageView2.setOnClickListener(this.f9333i);
        this.f9327c.setScaleType(ImageView.ScaleType.CENTER);
        this.f9327c.setImageDrawable(k.a("iVBORw0KGgoAAAANSUhEUgAAAEgAAABICAMAAABiM0N1AAAAmVBMVEUAAAARj+oQjuoRkOsVk/AQj+oRjuoQj+oSkO3///8Rj+kRj+oQkOsTk+whm/8Qj+oRj+oQj+oSkus2p/8QjuoQj+oQj+oQj+oQj+oRj+oTkuwRj+oQj+oRj+oRj+oSkOsSkO0ZlfMbk+8XnPgQj+oRj+oQj+oQj+sSj+sRkOoSkescqv8Rj+oQj+oSj+sXku4Rj+kQjuoQjumXGBCVAAAAMnRSTlMAxPtPF8ry7CoB9npbGwe6lm0wBODazb1+aSejm5GEYjcTDwvls6uJc0g/CdWfRCF20AXrk5QAAAJqSURBVFjD7ZfXmpswEIUFphmDCxi3talurGvm/R8uYSDe5FNBwlzsxf6XmvFBmiaZ/PCdWDk9CWn61OhHCMAaXfoRAth7wx6EkMXnWyrho4yg4bDpquI8Jy78Q7eoj9cmUFijsaLM0JsD9CD0uQAa9aNdPuCFvbA7B9t/Becap8Pu6Q/2jcyH81VHc/WCHDQZXwbvtUhQ61iDlqadncU6Rp31yGkZIzOAu7AjtPpYGREzq/pY5DRFHS1siyO6HfkOKTrMjdb2qevV4zosK7MbkFY2LmYk55hL6juCIFWMOI2KGzblmho3b18EIbxL1hs6r5m2Q2WaEElwS3NW4xh6ZZJuzTtUsBKT4G0h35s4y1mNgkNoS6TZ8SKBXTZQGBNYdPTozXGYKoyLAmOasttjThT4xT6Ch+2qIjRhV9Ja3NC87Kyo5We1vCNEMW1T+j1VLZ9UhE54Q1DL52r5piJ0YxdegvWlHOwTu76uKkJX+MOTHno4YFSEbHYdhViojsLrCTg/MKnhKWaEYzvkZFM8aOkPH7iTSvoFZKD7jGEJbarkRaxQyOeWvGVIbsji152jK7TbDgRzcIuz7SGj89BFU8d30TqWeDtrILxyTkD1IXfvmHseuU3lVHDz607bw0f3xDqejm5ncd0j8VDwfoibRy8RcgTkWHBvocbDbMlJsQAkGnAOHwGy90kLmQY1Wkob07/GaCNRIzdoWK7/+6y/XkLDJCcynOGFuUrKIMuCMonNr9VpSOQoIxBgJ0SacGbzZNy4ICrkscvU2fpElYz+U3sd+aQThjfVmjNa5i15kLcojM3Gz8kP34jf4VaV3X55gNEAAAAASUVORK5CYII=", context));
        this.f9327c.setPadding(a(12), 0, a(12), 0);
        linearLayout.addView(this.f9327c, new LinearLayout.LayoutParams(-2, -2));
        addView(linearLayout, new LinearLayout.LayoutParams(-1, a(48)));
    }

    public void e(WebView webView, Context context) {
        webView.getSettings().setUserAgentString(webView.getSettings().getUserAgentString() + " AlipaySDK(" + context.getPackageName() + "/" + glide.c_.b.j.n.F(context) + "/15.6.5)");
    }

    public void f(String str) {
        this.f9329e.loadUrl(str);
    }

    public void g(String str, byte[] bArr) {
        this.f9329e.postUrl(str, bArr);
    }

    public ImageView getBackButton() {
        return this.f9325a;
    }

    public ProgressBar getProgressbar() {
        return this.f9328d;
    }

    public ImageView getRefreshButton() {
        return this.f9327c;
    }

    public TextView getTitle() {
        return this.f9326b;
    }

    public String getUrl() {
        return this.f9329e.getUrl();
    }

    public WebView getWebView() {
        return this.f9329e;
    }

    public final void j(Context context) {
        ProgressBar progressBar = new ProgressBar(context, null, 16973855);
        this.f9328d = progressBar;
        progressBar.setProgressDrawable(context.getResources().getDrawable(17301612));
        this.f9328d.setMax(100);
        this.f9328d.setBackgroundColor(-218103809);
        addView(this.f9328d, new LinearLayout.LayoutParams(-1, a(2)));
    }

    public final void l(Context context) {
        WebView webView = new WebView(context);
        this.f9329e = webView;
        webView.setVerticalScrollbarOverlay(true);
        e(this.f9329e, context);
        WebSettings settings = this.f9329e.getSettings();
        settings.setUseWideViewPort(true);
        settings.setAppCacheMaxSize(5242880L);
        settings.setAppCachePath(context.getCacheDir().getAbsolutePath());
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        try {
            this.f9329e.removeJavascriptInterface("searchBoxJavaBridge_");
            this.f9329e.removeJavascriptInterface("accessibility");
            this.f9329e.removeJavascriptInterface("accessibilityTraversal");
        } catch (Exception unused) {
        }
        addView(this.f9329e, new LinearLayout.LayoutParams(-1, -1));
    }

    public void setChromeProxy(a aVar) {
        this.f9330f = aVar;
        if (aVar == null) {
            this.f9329e.setWebChromeClient(null);
        } else {
            this.f9329e.setWebChromeClient(new p(this));
        }
    }

    public void setWebClientProxy(b bVar) {
        this.f9331g = bVar;
        if (bVar == null) {
            this.f9329e.setWebViewClient(null);
        } else {
            this.f9329e.setWebViewClient(new q(this));
        }
    }

    public void setWebEventProxy(c cVar) {
        this.f9332h = cVar;
    }
}
