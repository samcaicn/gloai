package WV;

import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwRenderProcess;
import org.chromium.base.ThreadUtils;
import org.chromium.content.browser.AppWebMessagePort;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;
import org.chromium.content_public.browser.NavigationEntry;
import org.chromium.content_public.browser.RenderFrameHost;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.iP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1221iP {
    public static final WebViewClient g = new WebViewClient();
    public final WZ a;
    public final com.android.webview.chromium.N b;
    public AwContents c;
    public AbstractC1284jP d;
    public WebViewClient e = g;
    public WebChromeClient f;

    public C1221iP(WZ wz, com.android.webview.chromium.N n) {
        this.a = wz;
        this.b = n;
    }

    public final boolean a() {
        boolean z = true;
        if (this.b.j.get() == 1 && ThreadUtils.f()) {
            z = false;
        }
        if (!z && this.c == null) {
            throw new IllegalStateException("AwContents must be created if we are not posting!");
        }
        return z;
    }

    public final MessagePort[] b() {
        this.b.j(true);
        if (a()) {
            return (MessagePort[]) this.a.d(new CallableC1026fP(this, 0));
        }
        if (this.c.p(1)) {
            return null;
        }
        return (AppWebMessagePort[]) J.N.O(19);
    }

    public final XI c() {
        if (a()) {
            return (XI) this.a.d(new CallableC0768bP(this, 0));
        }
        AwContents awContents = this.c;
        if (!awContents.p(0)) {
            awContents.L = true;
            String str = awContents.c.f;
            ThreadUtils.a();
            if (ZI.b == null) {
                ZI.b = new ZI();
            }
            return ZI.b.a(str);
        }
        throw new IllegalStateException("Cannot get profile for destroyed WebView.");
    }

    public final AwRenderProcess d() {
        this.b.j(true);
        if (a()) {
            return (AwRenderProcess) this.a.d(new CallableC0768bP(this, 1));
        }
        AwContents awContents = this.c;
        if (awContents.p(1)) {
            return null;
        }
        return (AwRenderProcess) J.N.OJ(3, awContents.b);
    }

    public final AbstractC1348kP e() {
        this.b.j(true);
        if (a()) {
            return (AbstractC1348kP) this.a.d(new CallableC1026fP(this, 1));
        }
        return this.d.j;
    }

    public final void f(AwContents.VisualStateCallback visualStateCallback, long j) {
        if (a()) {
            this.a.a(new RunnableC0961eP(this, j, visualStateCallback));
            return;
        }
        AwContents awContents = this.c;
        if (!awContents.p(0)) {
            if (visualStateCallback != null) {
                J.N.VJJO(0, awContents.b, j, visualStateCallback);
                return;
            }
            throw new IllegalArgumentException("VisualStateCallback shouldn't be null");
        }
        throw new IllegalStateException("insertVisualStateCallback cannot be called after the WebView has been destroyed");
    }

    public final void g(MessagePayload messagePayload, String str, MessagePort[] messagePortArr) {
        RenderFrameHost b;
        if (a()) {
            this.a.a(new RunnableC1091gP(this, messagePayload, str, messagePortArr));
            return;
        }
        AwContents awContents = this.c;
        if (!awContents.p(1) && (b = awContents.j.b()) != null && b.d()) {
            awContents.j.m(messagePayload, str, messagePortArr);
        }
    }

    public final void h(String str) {
        if (a()) {
            this.a.a(new RunnableC0703aP(this, str, 1));
        } else {
            AwContents awContents = this.c;
            if (awContents.p(1)) {
                return;
            }
            J.N.VJO(5, awContents.b, str);
        }
    }

    public final void i(String str) {
        C1529nE f;
        if (a()) {
            this.a.a(new RunnableC0703aP(this, str, 0));
            return;
        }
        AwContents awContents = this.c;
        AwBrowserContext a = AbstractC1007f6.a(str, true);
        if (a == awContents.c) {
            return;
        }
        if (!awContents.p(0)) {
            if (!awContents.L) {
                if (!awContents.M) {
                    if (!awContents.N) {
                        if (awContents.p(1)) {
                            f = null;
                        } else {
                            f = awContents.m.f();
                        }
                        if (f.a.size() != 0 && !((NavigationEntry) f.a.get(0)).e) {
                            throw new IllegalStateException("Cannot set new profile on a WebView that has been previously navigated.");
                        }
                        Z6 i = awContents.i();
                        awContents.c = a;
                        awContents.M = true;
                        awContents.G(J.N.JJ(1, a.e));
                        awContents.D(i);
                        return;
                    }
                    throw new IllegalStateException("Cannot set new profile after call to evaluateJavascript");
                }
                throw new IllegalStateException("Cannot set new profile after one has already been setvia. setProfile");
            }
            throw new IllegalStateException("Cannot set new profile after the current one has been retrieved via. getProfile");
        }
        throw new IllegalStateException("Cannot set new profile on a WebView that has been destroyed");
    }

    public final void j(AbstractC1348kP abstractC1348kP) {
        if (a()) {
            this.a.a(new RunnableC1156hP(this, abstractC1348kP));
        } else {
            this.d.j = abstractC1348kP;
        }
    }
}
