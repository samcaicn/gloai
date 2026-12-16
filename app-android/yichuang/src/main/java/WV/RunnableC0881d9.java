package WV;

import org.chromium.android_webview.AwSettings;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.d9, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0881d9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwSettings b;

    public /* synthetic */ RunnableC0881d9(AwSettings awSettings, int i) {
        this.a = i;
        this.b = awSettings;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AwSettings awSettings = this.b;
                if (awSettings.x0 != 0) {
                    awSettings.a();
                    long j = awSettings.x0;
                    if (j != 0) {
                        J.N.VJO(28, j, awSettings);
                    }
                    J.N.VJO(17, awSettings.x0, awSettings);
                    return;
                }
                return;
            case 1:
                AwSettings awSettings2 = this.b;
                awSettings2.a();
                long j2 = awSettings2.x0;
                if (j2 != 0) {
                    J.N.VJO(25, j2, awSettings2);
                    return;
                }
                return;
            case 2:
                AwSettings awSettings3 = this.b;
                awSettings3.a();
                long j3 = awSettings3.x0;
                if (j3 != 0) {
                    J.N.VJO(24, j3, awSettings3);
                    return;
                }
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                AwSettings awSettings4 = this.b;
                awSettings4.a();
                long j4 = awSettings4.x0;
                if (j4 != 0) {
                    J.N.VJO(27, j4, awSettings4);
                    return;
                }
                return;
            case 4:
                AwSettings awSettings5 = this.b;
                awSettings5.a();
                long j5 = awSettings5.x0;
                if (j5 != 0) {
                    J.N.VJO(27, j5, awSettings5);
                    return;
                }
                return;
            case 5:
                AwSettings awSettings6 = this.b;
                awSettings6.a();
                long j6 = awSettings6.x0;
                if (j6 != 0) {
                    J.N.VJO(29, j6, awSettings6);
                    return;
                }
                return;
            case 6:
                AwSettings awSettings7 = this.b;
                awSettings7.a();
                long j7 = awSettings7.x0;
                if (j7 != 0) {
                    J.N.VJO(23, j7, awSettings7);
                    return;
                }
                return;
            case 7:
                AwSettings awSettings8 = this.b;
                long j8 = awSettings8.x0;
                if (j8 != 0) {
                    J.N.VJO(26, j8, awSettings8);
                    return;
                }
                return;
            case 8:
                AwSettings awSettings9 = this.b;
                awSettings9.a();
                long j9 = awSettings9.x0;
                if (j9 != 0) {
                    J.N.VJO(18, j9, awSettings9);
                    return;
                }
                return;
            case 9:
                AwSettings awSettings10 = this.b;
                long j10 = awSettings10.x0;
                if (j10 != 0) {
                    J.N.VJO(19, j10, awSettings10);
                    return;
                }
                return;
            case 10:
                AwSettings awSettings11 = this.b;
                long j11 = awSettings11.x0;
                if (j11 != 0) {
                    J.N.VJO(22, j11, awSettings11);
                    return;
                }
                return;
            case 11:
                AwSettings awSettings12 = this.b;
                awSettings12.a();
                long j12 = awSettings12.x0;
                if (j12 != 0) {
                    J.N.VJO(28, j12, awSettings12);
                    return;
                }
                return;
            default:
                AwSettings awSettings13 = this.b;
                awSettings13.a();
                long j13 = awSettings13.x0;
                if (j13 != 0) {
                    J.N.VJO(20, j13, awSettings13);
                    return;
                }
                return;
        }
    }
}
