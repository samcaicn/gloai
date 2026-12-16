package l.n;

/* compiled from: _Ranges.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e extends d {
    public static final int a(int i2, int i3) {
        return i2 < i3 ? i3 : i2;
    }

    public static final int b(int i2, int i3) {
        return i2 > i3 ? i3 : i2;
    }

    public static final int c(int i2, int i3, int i4) {
        if (i3 <= i4) {
            return i2 < i3 ? i3 : i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static final a d(int i2, int i3) {
        return a.d.a(i2, i3, -1);
    }

    public static final c e(int i2, int i3) {
        if (i3 <= Integer.MIN_VALUE) {
            return c.f113f.a();
        }
        return new c(i2, i3 - 1);
    }
}
