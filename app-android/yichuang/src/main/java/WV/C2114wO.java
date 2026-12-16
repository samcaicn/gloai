package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2114wO extends AbstractRunnableC2240yM {
    public final /* synthetic */ C2183xT b;
    public final /* synthetic */ WQ c;
    public final /* synthetic */ AO d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2114wO(AO ao, C2183xT c2183xT, C2183xT c2183xT2, WQ wq) {
        super(c2183xT);
        this.b = c2183xT2;
        this.c = wq;
        this.d = ao;
    }

    @Override // WV.AbstractRunnableC2240yM
    public final void b() {
        synchronized (this.d.f) {
            try {
                final C2183xT c2183xT = this.b;
                final AO ao = this.d;
                ao.e.add(c2183xT);
                ET et = c2183xT.a;
                AG ag = new AG() { // from class: WV.uO
                    @Override // WV.AG
                    public final void a(ET et2) {
                        AO ao2 = AO.this;
                        C2183xT c2183xT2 = c2183xT;
                        synchronized (ao2.f) {
                            ao2.e.remove(c2183xT2);
                        }
                    }
                };
                et.getClass();
                et.a(CT.a, ag);
                if (this.d.l.getAndIncrement() > 0) {
                    this.d.b.b("Already connected to the service.", new Object[0]);
                }
                AO.a(this.d, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
