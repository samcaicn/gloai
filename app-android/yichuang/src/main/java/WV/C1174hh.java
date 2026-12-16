package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1174hh implements InterfaceC1991uT, HG, EG, InterfaceC2170xG {
    public final C2194xe a;
    public final ET b;

    public C1174hh(C2194xe c2194xe, ET et) {
        this.a = c2194xe;
        this.b = et;
    }

    @Override // WV.InterfaceC1991uT
    public final void a(ET et) {
        new RunnableC1109gh(this, et).run();
    }

    @Override // WV.HG
    public final void b(Object obj) {
        this.b.l(obj);
    }

    @Override // WV.InterfaceC2170xG
    public final void c() {
        this.b.m();
    }

    @Override // WV.EG
    public final void d(Exception exc) {
        this.b.k(exc);
    }
}
