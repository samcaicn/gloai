package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xT, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2183xT {
    public final ET a = new ET();

    public C2183xT() {
    }

    public final void a(Exception exc) {
        this.a.k(exc);
    }

    public final void b(Object obj) {
        this.a.l(obj);
    }

    public final void c(Exception exc) {
        ET et = this.a;
        synchronized (et.a) {
            try {
                if (et.c) {
                    return;
                }
                et.c = true;
                et.f = exc;
                et.b.b(et);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C2183xT(C0028Bc c0028Bc) {
        C2119wT c2119wT = new C2119wT(this);
        c0028Bc.getClass();
        c0028Bc.a.d(new C0002Ac(c2119wT));
    }
}
