package WV;

import com.google.android.gms.usagereporting.UsageReportingOptInOptions;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class YG implements BL {
    public final UsageReportingOptInOptions a;

    public YG(UsageReportingOptInOptions usageReportingOptInOptions) {
        this.a = usageReportingOptInOptions;
    }

    public final String toString() {
        boolean z = true;
        if (this.a.a != 1) {
            z = false;
        }
        return "OptInOptionsResultImpl[" + z + "]";
    }
}
