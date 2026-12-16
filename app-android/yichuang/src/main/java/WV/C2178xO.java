package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xO, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2178xO extends AbstractRunnableC2240yM {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ C2178xO(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // WV.AbstractRunnableC2240yM
    public final void b() {
        switch (this.b) {
            case 0:
                synchronized (((AO) this.c).f) {
                    try {
                        if (((AO) this.c).l.get() > 0 && ((AO) this.c).l.decrementAndGet() > 0) {
                            ((AO) this.c).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        AO ao = (AO) this.c;
                        if (ao.n != null) {
                            ao.b.b("Unbind from service.", new Object[0]);
                            AO ao2 = (AO) this.c;
                            ao2.a.unbindService(ao2.m);
                            AO ao3 = (AO) this.c;
                            ao3.g = false;
                            ao3.n = null;
                            ao3.m = null;
                        }
                        ((AO) this.c).b();
                        return;
                    } finally {
                    }
                }
            default:
                AO ao4 = ((ServiceConnectionC2306zO) this.c).a;
                ao4.b.b("unlinkToDeath", new Object[0]);
                ((AbstractC0467Sa) ao4.n).a.unlinkToDeath(ao4.k, 0);
                ao4.n = null;
                ao4.g = false;
                return;
        }
    }
}
