package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gL, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1087gL implements Runnable {
    public final /* synthetic */ C0300Lo a;
    public final /* synthetic */ Object b;

    public RunnableC1087gL(C0300Lo c0300Lo, Object obj) {
        this.a = c0300Lo;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.accept(this.b);
    }
}
