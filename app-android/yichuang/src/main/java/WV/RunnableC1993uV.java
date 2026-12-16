package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.uV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1993uV implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AV b;

    public /* synthetic */ RunnableC1993uV(AV av, int i) {
        this.a = i;
        this.b = av;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AV av = this.b;
                av.b.postDelayed(new RunnableC1993uV(av, 1), 500L);
                return;
            default:
                AV av2 = this.b;
                C1865sV c1865sV = (C1865sV) av2.a.poll();
                av2.d = c1865sV;
                if (c1865sV != null) {
                    c1865sV.a.show();
                    av2.c.a(av2.d);
                    return;
                }
                return;
        }
    }
}
