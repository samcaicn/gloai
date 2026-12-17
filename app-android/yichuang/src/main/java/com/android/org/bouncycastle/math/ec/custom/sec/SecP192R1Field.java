package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat192;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class SecP192R1Field {
    public static final int[] P = {-1, -1, -2, -1, -1, -1};
    public static final int[] PExt = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};
    public static final int[] PExtInv = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void addPInvTo(int[] iArr) {
        long j = (iArr[0] & 4294967295L) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (iArr[1] & 4294967295L);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j4 = (4294967295L & iArr[2]) + 1 + j2;
        iArr[2] = (int) j4;
        if ((j4 >> 32) != 0) {
            Nat.incAt(6, iArr, 3);
        }
    }

    public static int isZero(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[12];
        Nat192.mul(iArr, iArr2, iArr4);
        reduce(iArr4, iArr3);
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j = iArr[6] & 4294967295L;
        long j2 = iArr[7] & 4294967295L;
        long j3 = (iArr[10] & 4294967295L) + j;
        long j4 = (iArr[11] & 4294967295L) + j2;
        long j5 = (iArr[1] & 4294967295L) + j4 + (((iArr[0] & 4294967295L) + j3) >> 32);
        int i = (int) j5;
        iArr2[1] = i;
        long j6 = j3 + (iArr[8] & 4294967295L);
        long j7 = j4 + (iArr[9] & 4294967295L);
        long j8 = (iArr[2] & 4294967295L) + j6 + (j5 >> 32);
        long j9 = j8 & 4294967295L;
        long j10 = (iArr[3] & 4294967295L) + j7 + (j8 >> 32);
        iArr2[3] = (int) j10;
        long j11 = (iArr[4] & 4294967295L) + (j6 - j) + (j10 >> 32);
        iArr2[4] = (int) j11;
        long j12 = (iArr[5] & 4294967295L) + (j7 - j2) + (j11 >> 32);
        iArr2[5] = (int) j12;
        long j13 = j12 >> 32;
        long j14 = j9 + j13;
        long j15 = j13 + (((int) r6) & 4294967295L);
        iArr2[0] = (int) j15;
        long j16 = j15 >> 32;
        if (j16 != 0) {
            long j17 = j16 + (i & 4294967295L);
            iArr2[1] = (int) j17;
            j14 += j17 >> 32;
        }
        iArr2[2] = (int) j14;
        if (((j14 >> 32) != 0 && Nat.incAt(6, iArr2, 3) != 0) || (iArr2[5] == -1 && Nat192.gte(iArr2, P))) {
            addPInvTo(iArr2);
        }
    }

    public static void reduce32(int i, int[] iArr) {
        long j;
        if (i != 0) {
            long j2 = i & 4294967295L;
            long j3 = (iArr[0] & 4294967295L) + j2;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (iArr[1] & 4294967295L);
                iArr[1] = (int) j5;
                j4 = j5 >> 32;
            }
            long j6 = (4294967295L & iArr[2]) + j2 + j4;
            iArr[2] = (int) j6;
            j = j6 >> 32;
        } else {
            j = 0;
        }
        if ((j != 0 && Nat.incAt(6, iArr, 3) != 0) || (iArr[5] == -1 && Nat192.gte(iArr, P))) {
            addPInvTo(iArr);
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        Nat192.square(iArr, iArr3);
        reduce(iArr3, iArr2);
    }

    public static void squareN(int i, int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        Nat192.square(iArr, iArr3);
        reduce(iArr3, iArr2);
        while (true) {
            i--;
            if (i > 0) {
                Nat192.square(iArr2, iArr3);
                reduce(iArr3, iArr2);
            } else {
                return;
            }
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat192.sub(iArr, iArr2, iArr3) != 0) {
            long j = (iArr3[0] & 4294967295L) - 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (iArr3[1] & 4294967295L);
                iArr3[1] = (int) j3;
                j2 = j3 >> 32;
            }
            long j4 = ((4294967295L & iArr3[2]) - 1) + j2;
            iArr3[2] = (int) j4;
            if ((j4 >> 32) != 0) {
                Nat.decAt(6, iArr3, 3);
            }
        }
    }
}
