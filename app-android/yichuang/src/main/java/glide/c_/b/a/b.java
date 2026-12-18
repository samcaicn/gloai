package glide.c_.b.a;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import glide.c_.b.j.n;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b extends WebViewClient {
    public Activity a;
    public boolean b;

    /* renamed from: c, reason: collision with root package name */
    public Handler f783c;

    /* renamed from: d, reason: collision with root package name */
    public glide.c_.b.k.a f784d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f785e;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a implements Runnable {
        public final WeakReference<b> a;

        public a(b bVar) {
            this.a = new WeakReference<>(bVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = this.a.get();
            if (bVar != null) {
                bVar.f();
            }
        }
    }

    public b(Activity activity) {
        this.a = activity;
        this.f783c = new Handler(this.a.getMainLooper());
    }

    public void a() {
        this.f783c = null;
        this.a = null;
    }

    public boolean d() {
        return this.f785e;
    }

    public final void e() {
        Activity activity = this.a;
        if (activity == null) {
            return;
        }
        if (this.f784d == null) {
            glide.c_.b.k.a aVar = new glide.c_.b.k.a(activity, "正在加载");
            this.f784d = aVar;
            aVar.c(true);
        }
        this.f784d.e();
    }

    public final void f() {
        glide.c_.b.k.a aVar = this.f784d;
        if (aVar != null) {
            aVar.g();
        }
        this.f784d = null;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Activity activity = this.a;
        if (this.f783c == null || activity == null || activity.isFinishing()) {
            return;
        }
        f();
        this.f783c.removeCallbacksAndMessages(null);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Activity activity = this.a;
        if (this.f783c != null && activity != null && !activity.isFinishing()) {
            e();
            this.f783c.postDelayed(new a(this), 30000L);
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.f785e = true;
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.a;
        if (activity == null) {
            return;
        }
        glide.c_.b.a.k.a.c("net", "SSLError", "1" + sslError);
        if (this.b) {
            sslErrorHandler.proceed();
            this.b = false;
        } else {
            activity.runOnUiThread(new c(this, activity, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return n.l(webView, str, this.a);
    }
}
