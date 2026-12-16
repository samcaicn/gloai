package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PE implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ SE b;

    public PE(SE se, long j) {
        this.a = j;
        this.b = se;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.d.f(this.a);
    }
}
