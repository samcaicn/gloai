package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VU implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ CharSequence b;
    public final /* synthetic */ int c;
    public final /* synthetic */ WU d;

    public /* synthetic */ VU(WU wu, CharSequence charSequence, int i, int i2) {
        this.a = i2;
        this.b = charSequence;
        this.c = i;
        this.d = wu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                WU wu = this.d;
                wu.h = 0;
                wu.d.k(this.b, this.c, false, 0);
                return;
            default:
                WU wu2 = this.d;
                wu2.h = 0;
                wu2.d.k(this.b, this.c, true, 0);
                return;
        }
    }
}
