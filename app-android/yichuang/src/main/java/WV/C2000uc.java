package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.uc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2000uc {
    public final C2122wW a;
    public final ExecutorC1022fL b;

    public C2000uc(C2122wW c2122wW, ExecutorC1022fL executorC1022fL) {
        this.a = c2122wW;
        this.b = executorC1022fL;
    }

    public final void a(C0325Mo c0325Mo) {
        int i = c0325Mo.b;
        ExecutorC1022fL executorC1022fL = this.b;
        C2122wW c2122wW = this.a;
        if (i == 0) {
            executorC1022fL.execute(new RunnableC1872sc(c2122wW, c0325Mo.a));
        } else {
            executorC1022fL.execute(new RunnableC1936tc(c2122wW, i));
        }
    }
}
