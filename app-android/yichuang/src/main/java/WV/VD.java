package WV;

import android.content.Context;
import android.widget.NumberPicker;
import java.text.DateFormatSymbols;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class VD extends AbstractC1930tW {
    public final String[] g;

    public VD(Context context, double d, double d2) {
        super(context, d, d2);
        this.a.setContentDescription(getResources().getString(AbstractC0763bK.l));
        String[] shortMonths = DateFormatSymbols.getInstance(Locale.getDefault()).getShortMonths();
        this.g = shortMonths;
        int i = 0;
        if (Character.isDigit(shortMonths[0].charAt(0))) {
            while (true) {
                String[] strArr = this.g;
                if (i >= strArr.length) {
                    break;
                }
                int i2 = i + 1;
                strArr[i] = String.format("%d", Integer.valueOf(i2));
                i = i2;
            }
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        h(calendar.get(1), calendar.get(2));
        i();
        this.c = null;
    }

    public static Calendar j(double d) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.clear();
        calendar.set((int) Math.min((d / 12.0d) + 1970.0d, 2.147483647E9d), (int) (d % 12.0d), 1);
        return calendar;
    }

    @Override // WV.AbstractC1930tW
    public final Calendar a(double d) {
        return j(d);
    }

    @Override // WV.AbstractC1930tW
    public final int b(int i) {
        Calendar calendar = this.e;
        if (i == calendar.get(1)) {
            return calendar.get(2);
        }
        return 11;
    }

    @Override // WV.AbstractC1930tW
    public final int c() {
        return this.e.get(1);
    }

    @Override // WV.AbstractC1930tW
    public final int d(int i) {
        Calendar calendar = this.d;
        if (i == calendar.get(1)) {
            return calendar.get(2);
        }
        return 0;
    }

    @Override // WV.AbstractC1930tW
    public final int e() {
        return this.d.get(1);
    }

    @Override // WV.AbstractC1930tW
    public final int f() {
        return this.f.get(2);
    }

    @Override // WV.AbstractC1930tW
    public final void h(int i, int i2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.set(i, i2, 1);
        Calendar calendar2 = this.d;
        if (calendar.before(calendar2)) {
            this.f = calendar2;
            return;
        }
        Calendar calendar3 = this.e;
        if (calendar.after(calendar3)) {
            this.f = calendar3;
        } else {
            this.f = calendar;
        }
    }

    @Override // WV.AbstractC1930tW
    public final void i() {
        super.i();
        NumberPicker numberPicker = this.a;
        numberPicker.setDisplayedValues((String[]) Arrays.copyOfRange(this.g, numberPicker.getMinValue(), numberPicker.getMaxValue() + 1));
    }
}
