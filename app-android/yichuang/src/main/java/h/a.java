package h;

import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a {
    public static Locale a = Locale.CHINA;

    public static String a(int i2) {
        String[] strArr = b.a;
        if (a.equals(Locale.US)) {
            strArr = c.a;
        } else if (a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = d.a_;
        }
        return (i2 <= 0 || i2 >= strArr.length) ? b(1) : strArr[i2];
    }

    public static String b(int i2) {
        String[] strArr = b.b;
        if (a.equals(Locale.US)) {
            strArr = c.b;
        } else if (a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = d.b;
        }
        return (i2 < 0 || i2 >= strArr.length) ? "" : strArr[i2];
    }
}
