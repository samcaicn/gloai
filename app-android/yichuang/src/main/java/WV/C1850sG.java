package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1850sG implements InterfaceC0465Ry, InterfaceC2256yc {
    public final C0569Vy a;
    public final C0015Ap b;
    public C1914tG c;
    public final /* synthetic */ C2042vG d;

    public C1850sG(C2042vG c2042vG, C0569Vy c0569Vy, C0015Ap c0015Ap) {
        this.d = c2042vG;
        this.a = c0569Vy;
        this.b = c0015Ap;
        c0569Vy.a(this);
    }

    @Override // WV.InterfaceC0465Ry
    public final void a(InterfaceC0517Ty interfaceC0517Ty, EnumC0413Py enumC0413Py) {
        if (enumC0413Py == EnumC0413Py.ON_START) {
            C2042vG c2042vG = this.d;
            R3 r3 = c2042vG.b;
            C0015Ap c0015Ap = this.b;
            r3.addLast(c0015Ap);
            C1914tG c1914tG = new C1914tG(c2042vG, c0015Ap);
            c0015Ap.b.add(c1914tG);
            c2042vG.d();
            c0015Ap.c = new C1978uG(0, c2042vG, C2042vG.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 1);
            this.c = c1914tG;
            return;
        }
        if (enumC0413Py == EnumC0413Py.ON_STOP) {
            C1914tG c1914tG2 = this.c;
            if (c1914tG2 != null) {
                c1914tG2.cancel();
                return;
            }
            return;
        }
        if (enumC0413Py == EnumC0413Py.ON_DESTROY) {
            cancel();
        }
    }

    @Override // WV.InterfaceC2256yc
    public final void cancel() {
        this.a.f(this);
        this.b.b.remove(this);
        C1914tG c1914tG = this.c;
        if (c1914tG != null) {
            c1914tG.cancel();
        }
        this.c = null;
    }
}
