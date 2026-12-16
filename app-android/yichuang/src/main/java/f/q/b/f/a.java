package f.q.b.f;

import android.graphics.BitmapFactory;
import kotlin.Pair;
import l.m.b.f;

/* compiled from: BitmapSampleSizeCalculator.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a {
    public static final a a = new a();

    public final int a(BitmapFactory.Options options, int i, int i2) {
        f.f(options, "options");
        Pair a2 = l.f.a(Integer.valueOf(options.outHeight), Integer.valueOf(options.outWidth));
        int intValue = ((Number) a2.component1()).intValue();
        int intValue2 = ((Number) a2.component2()).intValue();
        int i3 = 1;
        if (i2 > 0 && i > 0 && (intValue > i2 || intValue2 > i)) {
            int i4 = intValue / 2;
            int i5 = intValue2 / 2;
            while (i4 / i3 >= i2 && i5 / i3 >= i) {
                i3 *= 2;
            }
        }
        return i3;
    }
}
