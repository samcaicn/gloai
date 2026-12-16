package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pN, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1666pN implements Runnable {
    public final /* synthetic */ C1793rN a;

    public RunnableC1666pN(C1793rN c1793rN) {
        this.a = c1793rN;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1793rN c1793rN = this.a;
        if (!c1793rN.d) {
            c1793rN.a.sendMessage(c1793rN.a.obtainMessage(1));
        } else {
            c1793rN.d = false;
        }
        if (c1793rN.c) {
            c1793rN.a.postDelayed(this, 100L);
        }
    }
}
