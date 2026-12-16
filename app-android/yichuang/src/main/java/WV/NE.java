package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NE implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ SE d;

    public NE(SE se, long j, int i, boolean z) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.d = se;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SE se = this.d;
        UE ue = se.b.d;
        long j = this.a;
        int i = this.b;
        ue.a(i, j);
        if (this.c) {
            se.b.d.b(i);
            se.b.d.c(new long[]{j});
        }
    }
}
