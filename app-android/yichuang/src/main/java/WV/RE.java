package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RE implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SE b;

    public RE(SE se, int i) {
        this.a = i;
        this.b = se;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.d.b(this.a);
    }
}
