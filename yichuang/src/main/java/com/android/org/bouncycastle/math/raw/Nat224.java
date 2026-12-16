package com.android.org.bouncycastle.math.raw;

import com.android.org.bouncycastle.util.Pack;
import java.math.BigInteger;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class Nat224 {
    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        long j6 = (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L) + (j5 >>> 32);
        iArr3[5] = (int) j6;
        long j7 = (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L) + (j6 >>> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (iArr[0] & 4294967295L) + (iArr2[0] & 4294967295L) + (iArr3[0] & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = (iArr[1] & 4294967295L) + (iArr2[1] & 4294967295L) + (iArr3[1] & 4294967295L) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (iArr[2] & 4294967295L) + (iArr2[2] & 4294967295L) + (iArr3[2] & 4294967295L) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (iArr[3] & 4294967295L) + (iArr2[3] & 4294967295L) + (iArr3[3] & 4294967295L) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (iArr[4] & 4294967295L) + (iArr2[4] & 4294967295L) + (iArr3[4] & 4294967295L) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        long j6 = (iArr[5] & 4294967295L) + (iArr2[5] & 4294967295L) + (iArr3[5] & 4294967295L) + (j5 >>> 32);
        iArr3[5] = (int) j6;
        long j7 = (iArr[6] & 4294967295L) + (iArr2[6] & 4294967295L) + (iArr3[6] & 4294967295L) + (j6 >>> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static boolean eq(int[] iArr, int[] iArr2) {
        for (int i = 6; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0 && bigInteger.bitLength() <= 224) {
            int[] iArr = new int[7];
            for (int i = 0; i < 7; i++) {
                iArr[i] = bigInteger.intValue();
                bigInteger = bigInteger.shiftRight(32);
            }
            return iArr;
        }
        throw new IllegalArgumentException();
    }

    public static int getBit(int[] iArr) {
        return iArr[0] & 1;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i = 6; i >= 0; i--) {
            int i2 = iArr[i] ^ Integer.MIN_VALUE;
            int i3 = Integer.MIN_VALUE ^ iArr2[i];
            if (i2 < i3) {
                return false;
            }
            if (i2 > i3) {
                return true;
            }
        }
        return true;
    }

    public static boolean isOne(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 7; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i = 0; i < 7; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = iArr2[0] & 4294967295L;
        long j2 = iArr2[1] & 4294967295L;
        long j3 = iArr2[2] & 4294967295L;
        long j4 = iArr2[3] & 4294967295L;
        long j5 = iArr2[4] & 4294967295L;
        long j6 = iArr2[5] & 4294967295L;
        long j7 = iArr2[6] & 4294967295L;
        long j8 = iArr[0] & 4294967295L;
        long j9 = j8 * j;
        iArr3[0] = (int) j9;
        long j10 = (j8 * j2) + (j9 >>> 32);
        iArr3[1] = (int) j10;
        long j11 = (j8 * j3) + (j10 >>> 32);
        iArr3[2] = (int) j11;
        long j12 = (j8 * j4) + (j11 >>> 32);
        iArr3[3] = (int) j12;
        long j13 = (j8 * j5) + (j12 >>> 32);
        iArr3[4] = (int) j13;
        long j14 = (j8 * j6) + (j13 >>> 32);
        iArr3[5] = (int) j14;
        long j15 = (j8 * j7) + (j14 >>> 32);
        iArr3[6] = (int) j15;
        iArr3[7] = (int) (j15 >>> 32);
        int i = 1;
        for (int i2 = 7; i < i2; i2 = 7) {
            long j16 = iArr[i] & 4294967295L;
            long j17 = j;
            long j18 = (j16 * j) + (iArr3[i] & 4294967295L);
            iArr3[i] = (int) j18;
            int i3 = i + 1;
            long j19 = (j16 * j2) + (iArr3[i3] & 4294967295L) + (j18 >>> 32);
            iArr3[i3] = (int) j19;
            long j20 = j2;
            long j21 = (j16 * j3) + (iArr3[r18] & 4294967295L) + (j19 >>> 32);
            iArr3[i + 2] = (int) j21;
            long j22 = (j16 * j4) + (iArr3[r6] & 4294967295L) + (j21 >>> 32);
            iArr3[i + 3] = (int) j22;
            long j23 = (j16 * j5) + (iArr3[r6] & 4294967295L) + (j22 >>> 32);
            iArr3[i + 4] = (int) j23;
            long j24 = (j16 * j6) + (iArr3[r6] & 4294967295L) + (j23 >>> 32);
            iArr3[i + 5] = (int) j24;
            long j25 = j24 >>> 32;
            long j26 = (j16 * j7) + (iArr3[r3] & 4294967295L) + j25;
            iArr3[i + 6] = (int) j26;
            iArr3[i + 7] = (int) (j26 >>> 32);
            j = j17;
            i = i3;
            j2 = j20;
        }
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = iArr2[0] & 4294967295L;
        long j2 = iArr2[1] & 4294967295L;
        long j3 = iArr2[2] & 4294967295L;
        long j4 = iArr2[3] & 4294967295L;
        long j5 = iArr2[4] & 4294967295L;
        long j6 = iArr2[5] & 4294967295L;
        long j7 = iArr2[6] & 4294967295L;
        long j8 = 0;
        int i = 0;
        while (i < 7) {
            long j9 = j7;
            long j10 = iArr[i] & 4294967295L;
            long j11 = j6;
            long j12 = (iArr3[i] & 4294967295L) + (j10 * j);
            iArr3[i] = (int) j12;
            int i2 = i + 1;
            long j13 = j2;
            long j14 = (j10 * j2) + (iArr3[i2] & 4294967295L) + (j12 >>> 32);
            iArr3[i2] = (int) j14;
            long j15 = (j10 * j3) + (iArr3[r25] & 4294967295L) + (j14 >>> 32);
            iArr3[i + 2] = (int) j15;
            long j16 = (j10 * j4) + (iArr3[r8] & 4294967295L) + (j15 >>> 32);
            iArr3[i + 3] = (int) j16;
            long j17 = (j10 * j5) + (iArr3[r8] & 4294967295L) + (j16 >>> 32);
            iArr3[i + 4] = (int) j17;
            long j18 = (j10 * j11) + (iArr3[r8] & 4294967295L) + (j17 >>> 32);
            iArr3[i + 5] = (int) j18;
            long j19 = (j10 * j9) + (iArr3[r8] & 4294967295L) + (j18 >>> 32);
            iArr3[i + 6] = (int) j19;
            long j20 = (j19 >>> 32) + (iArr3[r2] & 4294967295L) + j8;
            iArr3[i + 7] = (int) j20;
            j8 = j20 >>> 32;
            i = i2;
            j7 = j9;
            j6 = j11;
            j2 = j13;
            j3 = j3;
        }
        return (int) j8;
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j = iArr[0] & 4294967295L;
        int i = 14;
        int i2 = 0;
        int i3 = 6;
        while (true) {
            int i4 = i3 - 1;
            long j2 = iArr[i3] & 4294967295L;
            long j3 = j2 * j2;
            iArr2[i - 1] = (i2 << 31) | ((int) (j3 >>> 33));
            i -= 2;
            iArr2[i] = (int) (j3 >>> 1);
            i2 = (int) j3;
            if (i4 <= 0) {
                long j4 = j * j;
                long j5 = (j4 >>> 33) | ((i2 << 31) & 4294967295L);
                iArr2[0] = (int) j4;
                long j6 = iArr[1] & 4294967295L;
                long j7 = j5 + (j6 * j);
                int i5 = (int) j7;
                iArr2[1] = (i5 << 1) | (((int) (j4 >>> 32)) & 1);
                int i6 = i5 >>> 31;
                long j8 = (iArr2[2] & 4294967295L) + (j7 >>> 32);
                long j9 = iArr[2] & 4294967295L;
                long j10 = j8 + (j9 * j);
                int i7 = (int) j10;
                iArr2[2] = (i7 << 1) | i6;
                long m = Mod$$ExternalSyntheticOutline0.m(j9, j6, j10 >>> 32, iArr2[3] & 4294967295L);
                long j11 = (iArr2[4] & 4294967295L) + (m >>> 32);
                long j12 = iArr[3] & 4294967295L;
                long j13 = (iArr2[5] & 4294967295L) + (j11 >>> 32);
                long j14 = (j12 * j) + (m & 4294967295L);
                int i8 = (int) j14;
                iArr2[3] = (i8 << 1) | (i7 >>> 31);
                long m2 = Mod$$ExternalSyntheticOutline0.m(j12, j6, j14 >>> 32, j11 & 4294967295L);
                long m3 = Mod$$ExternalSyntheticOutline0.m(j12, j9, m2 >>> 32, j13 & 4294967295L);
                long j15 = (iArr2[6] & 4294967295L) + (j13 >>> 32) + (m3 >>> 32);
                long j16 = m3 & 4294967295L;
                long j17 = iArr[4] & 4294967295L;
                long j18 = (iArr2[7] & 4294967295L) + (j15 >>> 32);
                long j19 = (iArr2[8] & 4294967295L) + (j18 >>> 32);
                long j20 = j18 & 4294967295L;
                long j21 = (j17 * j) + (m2 & 4294967295L);
                int i9 = (int) j21;
                iArr2[4] = (i8 >>> 31) | (i9 << 1);
                long m4 = Mod$$ExternalSyntheticOutline0.m(j17, j6, j21 >>> 32, j16);
                long m5 = Mod$$ExternalSyntheticOutline0.m(j17, j9, m4 >>> 32, j15 & 4294967295L);
                long j22 = m4 & 4294967295L;
                long m6 = Mod$$ExternalSyntheticOutline0.m(j17, j12, m5 >>> 32, j20);
                long j23 = m5 & 4294967295L;
                long j24 = j19 + (m6 >>> 32);
                long j25 = m6 & 4294967295L;
                long j26 = iArr[5] & 4294967295L;
                long j27 = (iArr2[9] & 4294967295L) + (j24 >>> 32);
                long j28 = (iArr2[10] & 4294967295L) + (j27 >>> 32);
                long j29 = j27 & 4294967295L;
                long j30 = (j26 * j) + j22;
                int i10 = (int) j30;
                iArr2[5] = (i10 << 1) | (i9 >>> 31);
                int i11 = i10 >>> 31;
                long m7 = Mod$$ExternalSyntheticOutline0.m(j26, j6, j30 >>> 32, j23);
                long m8 = Mod$$ExternalSyntheticOutline0.m(j26, j9, m7 >>> 32, j25);
                long m9 = Mod$$ExternalSyntheticOutline0.m(j26, j12, m8 >>> 32, j24 & 4294967295L);
                long j31 = m8 & 4294967295L;
                long m10 = Mod$$ExternalSyntheticOutline0.m(j26, j17, m9 >>> 32, j29);
                long j32 = j28 + (m10 >>> 32);
                long j33 = iArr[6] & 4294967295L;
                long j34 = (iArr2[11] & 4294967295L) + (j32 >>> 32);
                long j35 = j32 & 4294967295L;
                long j36 = (iArr2[12] & 4294967295L) + (j34 >>> 32);
                long j37 = 4294967295L & j34;
                long j38 = (j33 * j) + (m7 & 4294967295L);
                int i12 = (int) j38;
                iArr2[6] = (i12 << 1) | i11;
                int i13 = i12 >>> 31;
                long m11 = Mod$$ExternalSyntheticOutline0.m(j33, j6, j38 >>> 32, j31);
                long m12 = Mod$$ExternalSyntheticOutline0.m(j33, j9, m11 >>> 32, m9 & 4294967295L);
                long m13 = Mod$$ExternalSyntheticOutline0.m(j33, j12, m12 >>> 32, m10 & 4294967295L);
                long m14 = Mod$$ExternalSyntheticOutline0.m(j33, j17, m13 >>> 32, j35);
                long m15 = Mod$$ExternalSyntheticOutline0.m(j33, j26, m14 >>> 32, j37);
                long j39 = j36 + (m15 >>> 32);
                int i14 = (int) m11;
                iArr2[7] = (i14 << 1) | i13;
                int i15 = (int) m12;
                iArr2[8] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) m13;
                iArr2[9] = i16 | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) m14;
                iArr2[10] = i18 | (i19 << 1);
                int i20 = (int) m15;
                iArr2[11] = (i20 << 1) | (i19 >>> 31);
                int i21 = (int) j39;
                iArr2[12] = (i20 >>> 31) | (i21 << 1);
                iArr2[13] = (i21 >>> 31) | ((iArr2[13] + ((int) (j39 >>> 32))) << 1);
                return;
            }
            i3 = i4;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (iArr[0] & 4294967295L) - (iArr2[0] & 4294967295L);
        iArr3[0] = (int) j;
        long j2 = ((iArr[1] & 4294967295L) - (iArr2[1] & 4294967295L)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((iArr[2] & 4294967295L) - (iArr2[2] & 4294967295L)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j4 = ((iArr[3] & 4294967295L) - (iArr2[3] & 4294967295L)) + (j3 >> 32);
        iArr3[3] = (int) j4;
        long j5 = ((iArr[4] & 4294967295L) - (iArr2[4] & 4294967295L)) + (j4 >> 32);
        iArr3[4] = (int) j5;
        long j6 = ((iArr[5] & 4294967295L) - (iArr2[5] & 4294967295L)) + (j5 >> 32);
        iArr3[5] = (int) j6;
        long j7 = ((iArr[6] & 4294967295L) - (iArr2[6] & 4294967295L)) + (j6 >> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i = 0; i < 7; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                Pack.intToBigEndian(bArr, i2, (6 - i) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void copy(int i, int[] iArr, int[] iArr2) {
        iArr2[i] = iArr[0];
        iArr2[i + 1] = iArr[1];
        iArr2[i + 2] = iArr[2];
        iArr2[i + 3] = iArr[3];
        iArr2[i + 4] = iArr[4];
        iArr2[i + 5] = iArr[5];
        iArr2[i + 6] = iArr[6];
    }
}
