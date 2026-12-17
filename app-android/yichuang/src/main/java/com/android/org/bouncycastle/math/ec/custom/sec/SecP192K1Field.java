package com.android.org.bouncycastle.math.ec.custom.sec;

import com.android.org.bouncycastle.math.raw.Nat;
import com.android.org.bouncycastle.math.raw.Nat192;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class SecP192K1Field {
    public static final int[] P = {-4553, -2, -1, -1, -1, -1};
    public static final int[] PExt = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};
    public static final int[] PExtInv = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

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
        int incAt;
        long j = 4553 & 4294967295L;
        long j2 = iArr[6] & 4294967295L;
        long j3 = (j * j2) + (iArr[0] & 4294967295L);
        int i = (int) j3;
        iArr2[0] = i;
        long j4 = iArr[7] & 4294967295L;
        long j5 = (j * j4) + j2 + (iArr[1] & 4294967295L) + (j3 >>> 32);
        int i2 = (int) j5;
        iArr2[1] = i2;
        long j6 = iArr[8] & 4294967295L;
        long j7 = (j * j6) + j4 + (iArr[2] & 4294967295L) + (j5 >>> 32);
        int i3 = (int) j7;
        iArr2[2] = i3;
        long j8 = iArr[9] & 4294967295L;
        long j9 = (j * j8) + j6 + (iArr[3] & 4294967295L) + (j7 >>> 32);
        int i4 = (int) j9;
        iArr2[3] = i4;
        long j10 = iArr[10] & 4294967295L;
        long j11 = (j * j10) + j8 + (iArr[4] & 4294967295L) + (j9 >>> 32);
        iArr2[4] = (int) j11;
        long j12 = iArr[11] & 4294967295L;
        long j13 = (j * j12) + j10 + (iArr[5] & 4294967295L) + (j11 >>> 32);
        iArr2[5] = (int) j13;
        long j14 = (j13 >>> 32) + j12;
        long j15 = j14 & 4294967295L;
        long j16 = (j * j15) + (i & 4294967295L);
        iArr2[0] = (int) j16;
        long j17 = j14 >>> 32;
        long j18 = (j * j17) + j15 + (i2 & 4294967295L) + (j16 >>> 32);
        iArr2[1] = (int) j18;
        long j19 = j17 + (i3 & 4294967295L) + (j18 >>> 32);
        iArr2[2] = (int) j19;
        long j20 = (j19 >>> 32) + (i4 & 4294967295L);
        iArr2[3] = (int) j20;
        if ((j20 >>> 32) == 0) {
            incAt = 0;
        } else {
            incAt = Nat.incAt(6, iArr2, 0, 4);
        }
        if (incAt != 0 || (iArr2[5] == -1 && Nat192.gte(iArr2, P))) {
            Nat.add33To(6, 4553, iArr2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x003d, code lost:
    
        if (r12 == 0) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void reduce32(int r12, int[] r13) {
        /*
            r0 = 6
            r1 = 4553(0x11c9, float:6.38E-42)
            if (r12 == 0) goto L3f
            long r2 = (long) r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r6 = (long) r12
            long r6 = r6 & r4
            long r2 = r2 * r6
            r12 = 0
            r8 = r13[r12]
            long r8 = (long) r8
            long r8 = r8 & r4
            long r2 = r2 + r8
            int r8 = (int) r2
            r13[r12] = r8
            r8 = 32
            long r2 = r2 >>> r8
            r9 = 1
            r10 = r13[r9]
            long r10 = (long) r10
            long r10 = r10 & r4
            long r6 = r6 + r10
            long r6 = r6 + r2
            int r2 = (int) r6
            r13[r9] = r2
            long r2 = r6 >>> r8
            r6 = 2
            r7 = r13[r6]
            long r9 = (long) r7
            long r4 = r4 & r9
            long r2 = r2 + r4
            int r4 = (int) r2
            r13[r6] = r4
            long r2 = r2 >>> r8
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L38
            goto L3d
        L38:
            r2 = 3
            int r12 = com.android.org.bouncycastle.math.raw.Nat.incAt(r0, r13, r12, r2)
        L3d:
            if (r12 != 0) goto L4d
        L3f:
            r12 = 5
            r12 = r13[r12]
            r2 = -1
            if (r12 != r2) goto L50
            int[] r12 = com.android.org.bouncycastle.math.ec.custom.sec.SecP192K1Field.P
            boolean r12 = com.android.org.bouncycastle.math.raw.Nat192.gte(r13, r12)
            if (r12 == 0) goto L50
        L4d:
            com.android.org.bouncycastle.math.raw.Nat.add33To(r0, r1, r13)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.math.ec.custom.sec.SecP192K1Field.reduce32(int, int[]):void");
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
            Nat.sub33From(6, 4553, iArr3);
        }
    }
}
