package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC2166xC implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC2166xC(Object obj, Integer num, int i) {
        this.a = i;
        this.c = obj;
        this.b = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                C2294zC c2294zC = (C2294zC) this.c;
                c2294zC.getClass();
                c2294zC.b(this.b.intValue());
                return;
            default:
                ((ComponentCallbacks2C2230yC) this.c).a.b(this.b.intValue());
                return;
        }
    }
}
