package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JG implements InterfaceC1991uT, HG, EG, InterfaceC2170xG {
    public final BT a;
    public final MQ b;
    public final ET c;

    public JG(BT bt, MQ mq, ET et) {
        this.a = bt;
        this.b = mq;
        this.c = et;
    }

    @Override // WV.InterfaceC1991uT
    public final void a(ET et) {
        this.a.execute(new IG(this, et));
    }

    @Override // WV.HG
    public final void b(Object obj) {
        this.c.l(obj);
    }

    @Override // WV.InterfaceC2170xG
    public final void c() {
        this.c.m();
    }

    @Override // WV.EG
    public final void d(Exception exc) {
        this.c.k(exc);
    }
}
