package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC2234yG implements Runnable {
    public final /* synthetic */ ET a;
    public final /* synthetic */ C2298zG b;

    public RunnableC2234yG(C2298zG c2298zG, ET et) {
        this.a = et;
        this.b = c2298zG;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            this.b.c.a(this.a);
        }
    }
}
