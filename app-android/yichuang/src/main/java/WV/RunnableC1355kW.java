package WV;

import org.chromium.content.browser.TtsPlatformImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1355kW implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ TtsPlatformImpl b;
    public final /* synthetic */ String c;

    public /* synthetic */ RunnableC1355kW(TtsPlatformImpl ttsPlatformImpl, String str, int i) {
        this.a = i;
        this.b = ttsPlatformImpl;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                long j = this.b.a;
                if (j != 0) {
                    J.N.VIJ(16, Integer.parseInt(this.c), j);
                    return;
                }
                return;
            case 1:
                long j2 = this.b.a;
                if (j2 != 0) {
                    J.N.VIJ(17, Integer.parseInt(this.c), j2);
                    return;
                }
                return;
            default:
                long j3 = this.b.a;
                if (j3 != 0) {
                    J.N.VIJ(18, Integer.parseInt(this.c), j3);
                    return;
                }
                return;
        }
    }
}
