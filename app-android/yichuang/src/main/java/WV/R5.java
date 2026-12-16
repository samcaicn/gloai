package WV;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.chromium.components.autofill.FormData;
import org.chromium.components.autofill.FormFieldData;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class R5 {
    public static final long f = TimeUnit.SECONDS.toMillis(2);
    public static final /* synthetic */ int g = 0;
    public Q5 a;
    public Boolean b;
    public final boolean c;
    public P5 d;
    public final int e;

    public R5(C1299je c1299je, boolean z, String str) {
        int i = 5;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1714881973:
                if (str.equals("com.dashlane")) {
                    c = 0;
                    break;
                }
                break;
            case -740357007:
                if (str.equals("com.lastpass.lpandroid")) {
                    c = 1;
                    break;
                }
                break;
            case 325967270:
                if (str.equals("com.google.android.gms")) {
                    c = 2;
                    break;
                }
                break;
            case 481334421:
                if (str.equals("com.onepassword.android")) {
                    c = 3;
                    break;
                }
                break;
            case 627210916:
                if (str.equals("com.x8bit.bitwarden")) {
                    c = 4;
                    break;
                }
                break;
            case 1693408221:
                if (str.equals("com.samsung.android.samsungpassautofill")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                i = 4;
                break;
            case 1:
                i = 3;
                break;
            case 2:
                i = 1;
                break;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                break;
            case 4:
                i = 6;
                break;
            case 5:
                i = 2;
                break;
            default:
                i = 0;
                break;
        }
        this.e = i;
        AbstractC1663pK.c("Autofill.WebView.CreatedByActivityContext", AbstractC0721ah.a(c1299je) != null);
        this.c = z;
    }

    public final void a(FormData formData, boolean z) {
        int i;
        boolean z2 = true;
        this.a.c = true;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        AbstractC1663pK.h(i, 3, "Autofill.WebView.ServerPredicton.PredictionAvailability");
        Iterator it = formData.d.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!((FormFieldData) it.next()).t.equals("NO_SERVER_DATA")) {
                    break;
                }
            } else {
                z2 = false;
                break;
            }
        }
        AbstractC1663pK.c("Autofill.WebView.ServerPredicton.HasValidServerPrediction", z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0081, code lost:
    
        if (r2 == 72) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.R5.b():void");
    }
}
