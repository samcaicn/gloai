package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OZ implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ com.android.webview.chromium.N b;

    public OZ(com.android.webview.chromium.N n, int i) {
        this.a = i;
        this.b = n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.g) {
            this.b.g(this.a, false);
        }
    }
}
