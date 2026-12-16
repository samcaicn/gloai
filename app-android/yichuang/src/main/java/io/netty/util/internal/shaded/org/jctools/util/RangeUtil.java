package io.netty.util.internal.shaded.org.jctools.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class RangeUtil {
    public static int checkGreaterThanOrEqual(int i2, int i3, String str) {
        if (i2 >= i3) {
            return i2;
        }
        throw new IllegalArgumentException(str + ": " + i2 + " (expected: >= " + i3 + ')');
    }

    public static int checkLessThan(int i2, int i3, String str) {
        if (i2 < i3) {
            return i2;
        }
        throw new IllegalArgumentException(str + ": " + i2 + " (expected: < " + i3 + ')');
    }

    public static int checkLessThanOrEqual(int i2, long j2, String str) {
        if (i2 <= j2) {
            return i2;
        }
        throw new IllegalArgumentException(str + ": " + i2 + " (expected: <= " + j2 + ')');
    }

    public static long checkPositive(long j2, String str) {
        if (j2 > 0) {
            return j2;
        }
        throw new IllegalArgumentException(str + ": " + j2 + " (expected: > 0)");
    }

    public static int checkPositiveOrZero(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        throw new IllegalArgumentException(str + ": " + i2 + " (expected: >= 0)");
    }
}
