package WV;

import android.widget.DatePicker;
import java.util.Calendar;
import java.util.TimeZone;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Di, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0086Di {
    public static void a(DatePicker datePicker, DatePicker.OnDateChangedListener onDateChangedListener, int i, int i2, int i3, long j, long j2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.clear();
        calendar.set(i, i2, i3);
        long timeInMillis = calendar.getTimeInMillis();
        C0060Ci c0060Ci = new C0060Ci(i, i2, i3, timeInMillis);
        C0060Ci a = C0060Ci.a(j);
        C0060Ci a2 = C0060Ci.a(j2);
        long j3 = a2.a;
        long j4 = a.a;
        if (j3 < j4) {
            a2 = a;
        }
        long j5 = a2.a;
        if (timeInMillis < j4) {
            c0060Ci = a;
        } else if (timeInMillis > j5) {
            c0060Ci = a2;
        }
        if (j4 > datePicker.getMaxDate()) {
            datePicker.setMaxDate(j5);
            datePicker.setMinDate(j4);
        } else {
            datePicker.setMinDate(j4);
            datePicker.setMaxDate(j5);
        }
        datePicker.init(c0060Ci.b, c0060Ci.c, c0060Ci.d, onDateChangedListener);
    }
}
