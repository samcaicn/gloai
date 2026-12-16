package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OE implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ SE c;

    public OE(SE se, long j, int i) {
        this.a = j;
        this.b = i;
        this.c = se;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.b.d.a(this.b, this.a);
    }
}
