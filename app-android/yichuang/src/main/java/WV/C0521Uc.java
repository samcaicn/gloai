package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Uc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0521Uc implements InterfaceC1746qd {
    public final /* synthetic */ InterfaceC1746qd a;
    public final /* synthetic */ AbstractC0651Zc b;

    public C0521Uc(AbstractC0651Zc abstractC0651Zc, InterfaceC1746qd interfaceC1746qd) {
        this.a = interfaceC1746qd;
        this.b = abstractC0651Zc;
    }

    @Override // WV.InterfaceC1746qd
    public final void a(C1809rd c1809rd) {
        AbstractC0651Zc abstractC0651Zc = this.b;
        abstractC0651Zc.c.post(new RunnableC0495Tc(this, c1809rd, 0));
        abstractC0651Zc.c.postDelayed(new RunnableC0495Tc(this, c1809rd, 2), 1L);
    }

    @Override // WV.InterfaceC1746qd
    public final void b(C1809rd c1809rd) {
        AbstractC0651Zc abstractC0651Zc = this.b;
        abstractC0651Zc.c.post(new RunnableC0495Tc(this, c1809rd, 1));
        abstractC0651Zc.c.postDelayed(new RunnableC0495Tc(this, c1809rd, 2), 1L);
    }

    @Override // WV.InterfaceC1746qd
    public final void c() {
        this.b.c.post(new RunnableC0469Sc(this));
    }
}
