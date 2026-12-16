package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.a1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0678a1 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ com.google.common.util.concurrent.o b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC0678a1(com.google.common.util.concurrent.o oVar, int i, InterfaceFutureC1704pz interfaceFutureC1704pz) {
        this.b = oVar;
        this.c = interfaceFutureC1704pz;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.H((InterfaceFutureC1704pz) this.c);
                return;
            default:
                this.b.E((AbstractC2275yv) this.c);
                return;
        }
    }

    public /* synthetic */ RunnableC0678a1(com.google.common.util.concurrent.o oVar, AbstractC2275yv abstractC2275yv) {
        this.b = oVar;
        this.c = abstractC2275yv;
    }
}
