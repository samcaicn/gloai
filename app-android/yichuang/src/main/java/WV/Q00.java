package WV;

import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Q00 implements InterfaceC0982ek, InterfaceC1803rX {
    public final C1403lG a = new C1403lG();
    public WindowAndroid b;
    public final EY c;
    public boolean d;
    public int e;
    public float f;

    public Q00(WebContentsImpl webContentsImpl) {
        this.c = EY.a(webContentsImpl);
        WindowAndroid O = webContentsImpl.O();
        if (O != null) {
            l(O);
        }
        a(webContentsImpl);
    }

    public static Q00 c(WebContents webContents) {
        C1550nZ a;
        C1867sX c1867sX;
        WebContentsImpl webContentsImpl = (WebContentsImpl) webContents;
        InterfaceC1803rX interfaceC1803rX = null;
        if (webContentsImpl.k) {
            H6 h6 = webContentsImpl.i;
            if (h6 == null || (a = h6.a()) == null) {
                c1867sX = null;
            } else {
                c1867sX = a.a;
            }
            if (c1867sX != null) {
                InterfaceC1803rX b = c1867sX.b(Q00.class);
                if (b == null) {
                    Q00 q00 = new Q00(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(Q00.class, q00);
                    b = c1867sX.b(Q00.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) Q00.class.cast(b);
            }
        }
        return (Q00) interfaceC1803rX;
    }

    public final void a(P00 p00) {
        this.a.b(p00);
        if (this.d) {
            p00.onAttachedToWindow();
        }
    }

    public final void b() {
        WindowAndroid windowAndroid;
        WindowAndroid windowAndroid2;
        if (this.d && (windowAndroid2 = this.b) != null) {
            AbstractC1047fk abstractC1047fk = windowAndroid2.c;
            abstractC1047fk.a.put(this, null);
            o(abstractC1047fk.k);
            f(abstractC1047fk.f);
        }
        if (this.d && (windowAndroid = this.b) != null) {
            windowAndroid.k.b(this.c);
            this.b.b();
        }
    }

    @Override // WV.InterfaceC0982ek
    public final void f(float f) {
        if (this.f != f) {
            this.f = f;
            C1403lG c1403lG = this.a;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            while (a.hasNext()) {
                ((P00) a.next()).f(f);
            }
        }
    }

    public final void l(WindowAndroid windowAndroid) {
        WindowAndroid windowAndroid2;
        WindowAndroid windowAndroid3 = this.b;
        if (windowAndroid != windowAndroid3) {
            if (windowAndroid3 != null) {
                windowAndroid3.c.a.remove(this);
            }
            if (this.d && (windowAndroid2 = this.b) != null) {
                windowAndroid2.k.c(this.c);
            }
            this.b = windowAndroid;
            b();
            C1403lG c1403lG = this.a;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            while (a.hasNext()) {
                ((P00) a.next()).l(windowAndroid);
            }
        }
    }

    @Override // WV.InterfaceC0982ek
    public final void o(int i) {
        if (this.e != i) {
            this.e = i;
            C1403lG c1403lG = this.a;
            C1339kG a = Q6.a(c1403lG, c1403lG);
            while (a.hasNext()) {
                ((P00) a.next()).o(i);
            }
        }
    }
}
