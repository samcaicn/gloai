package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JE implements Runnable {
    public final /* synthetic */ WE a;

    public JE(WE we) {
        this.a = we;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WE we = this.a;
        if (we.l) {
            we.l = false;
        } else {
            we.b();
        }
    }
}
