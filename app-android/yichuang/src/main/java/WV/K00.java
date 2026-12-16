package WV;

import android.content.Context;
import java.util.Calendar;
import java.util.TimeZone;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class K00 extends AbstractAlertDialogC1994uW {
    @Override // WV.AbstractAlertDialogC1994uW
    public final AbstractC1930tW a(Context context, double d, double d2) {
        AbstractC1930tW abstractC1930tW = new AbstractC1930tW(context, d, d2);
        abstractC1930tW.a.setContentDescription(abstractC1930tW.getResources().getString(AbstractC0763bK.m));
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setFirstDayOfWeek(2);
        calendar.setMinimalDaysInFirstWeek(4);
        calendar.setTimeInMillis(System.currentTimeMillis());
        abstractC1930tW.h(J00.k(calendar), calendar.get(3));
        abstractC1930tW.i();
        abstractC1930tW.c = null;
        return abstractC1930tW;
    }
}
