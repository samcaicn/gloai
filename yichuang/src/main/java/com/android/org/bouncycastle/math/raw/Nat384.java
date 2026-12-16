package com.android.org.bouncycastle.math.raw;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class Nat384 {
    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z;
        int i;
        int subFrom;
        Nat192.mul(iArr, iArr2, iArr3);
        long j = iArr2[6] & 4294967295L;
        long j2 = iArr2[7] & 4294967295L;
        long j3 = iArr2[8] & 4294967295L;
        long j4 = iArr2[9] & 4294967295L;
        long j5 = iArr2[10] & 4294967295L;
        long j6 = iArr2[11] & 4294967295L;
        long j7 = iArr[6] & 4294967295L;
        long j8 = j7 * j;
        iArr3[12] = (int) j8;
        long j9 = (j7 * j2) + (j8 >>> 32);
        iArr3[13] = (int) j9;
        long j10 = (j7 * j3) + (j9 >>> 32);
        iArr3[14] = (int) j10;
        long j11 = (j7 * j4) + (j10 >>> 32);
        iArr3[15] = (int) j11;
        long j12 = (j7 * j5) + (j11 >>> 32);
        iArr3[16] = (int) j12;
        long j13 = (j7 * j6) + (j12 >>> 32);
        iArr3[17] = (int) j13;
        iArr3[18] = (int) (j13 >>> 32);
        int i2 = 12;
        int i3 = 1;
        for (int i4 = 6; i3 < i4; i4 = 6) {
            int i5 = i2 + 1;
            long j14 = j3;
            long j15 = iArr[i4 + i3] & 4294967295L;
            long j16 = j4;
            long j17 = (j15 * j) + (iArr3[i5] & 4294967295L);
            iArr3[i5] = (int) j17;
            long j18 = (j15 * j2) + (iArr3[r14] & 4294967295L) + (j17 >>> 32);
            iArr3[i2 + 2] = (int) j18;
            long j19 = (j15 * j14) + (iArr3[r28] & 4294967295L) + (j18 >>> 32);
            iArr3[i2 + 3] = (int) j19;
            long j20 = (j15 * j16) + (iArr3[r1] & 4294967295L) + (j19 >>> 32);
            iArr3[i2 + 4] = (int) j20;
            long j21 = (j15 * j5) + (iArr3[r1] & 4294967295L) + (j20 >>> 32);
            iArr3[i2 + 5] = (int) j21;
            long j22 = (j15 * j6) + (iArr3[r1] & 4294967295L) + (j21 >>> 32);
            iArr3[i2 + 6] = (int) j22;
            iArr3[i2 + 7] = (int) (j22 >>> 32);
            i3++;
            i2 = i5;
            j3 = j14;
            j4 = j16;
            j = j;
        }
        int addToEachOther = Nat192.addToEachOther(iArr3, iArr3);
        int addTo = Nat192.addTo(iArr3, 18, iArr3, 12, Nat192.addTo(iArr3, 0, iArr3, 6, 0) + addToEachOther) + addToEachOther;
        int[] iArr4 = new int[6];
        int[] iArr5 = new int[6];
        if (Nat192.diff(iArr, iArr, iArr4) != Nat192.diff(iArr2, iArr2, iArr5)) {
            i = 12;
            z = true;
        } else {
            z = false;
            i = 12;
        }
        int[] iArr6 = new int[i];
        Nat192.mul(iArr4, iArr5, iArr6);
        if (z) {
            subFrom = Nat.addTo(i, iArr6, 0, iArr3, 6);
        } else {
            subFrom = Nat.subFrom(i, iArr6, 0, iArr3, 6);
        }
        Nat.addWordAt(24, addTo + subFrom, iArr3, 18);
    }

    public static void square(int[] iArr, int[] iArr2) {
        Nat192.square(iArr, iArr2);
        long j = 4294967295L;
        long j2 = iArr[6] & 4294967295L;
        int i = 5;
        int i2 = 12;
        int i3 = 0;
        while (true) {
            int i4 = i - 1;
            long j3 = iArr[i + 6] & j;
            long j4 = j3 * j3;
            iArr2[i2 + 11] = ((int) (j4 >>> 33)) | (i3 << 31);
            int i5 = i2 - 2;
            iArr2[i2 + 10] = (int) (j4 >>> 1);
            i3 = (int) j4;
            if (i4 <= 0) {
                long j5 = j2 * j2;
                iArr2[12] = (int) j5;
                long j6 = iArr[7] & 4294967295L;
                long j7 = (j6 * j2) + (((i3 << 31) & 4294967295L) | (j5 >>> 33));
                int i6 = (int) j7;
                iArr2[13] = (((int) (j5 >>> 32)) & 1) | (i6 << 1);
                long j8 = iArr[8] & 4294967295L;
                long j9 = (j8 * j2) + (iArr2[14] & 4294967295L) + (j7 >>> 32);
                int i7 = (int) j9;
                iArr2[14] = (i6 >>> 31) | (i7 << 1);
                long m = Mod$$ExternalSyntheticOutline0.m(j8, j6, j9 >>> 32, iArr2[15] & 4294967295L);
                long j10 = (iArr2[16] & 4294967295L) + (m >>> 32);
                long j11 = iArr[9] & 4294967295L;
                long j12 = (iArr2[17] & 4294967295L) + (j10 >>> 32);
                long j13 = (iArr2[18] & 4294967295L) + (j12 >>> 32);
                long j14 = (j11 * j2) + (m & 4294967295L);
                int i8 = (int) j14;
                iArr2[15] = (i8 << 1) | (i7 >>> 31);
                long m2 = Mod$$ExternalSyntheticOutline0.m(j11, j6, j14 >>> 32, j10 & 4294967295L);
                long m3 = Mod$$ExternalSyntheticOutline0.m(j11, j8, m2 >>> 32, j12 & 4294967295L);
                long j15 = j13 + (m3 >>> 32);
                long j16 = m3 & 4294967295L;
                long j17 = iArr[10] & 4294967295L;
                long j18 = (iArr2[19] & 4294967295L) + (j15 >>> 32);
                long j19 = j15 & 4294967295L;
                long j20 = (iArr2[20] & 4294967295L) + (j18 >>> 32);
                long j21 = j18 & 4294967295L;
                long j22 = (j17 * j2) + (m2 & 4294967295L);
                int i9 = (int) j22;
                iArr2[16] = (i8 >>> 31) | (i9 << 1);
                int i10 = i9 >>> 31;
                long m4 = Mod$$ExternalSyntheticOutline0.m(j17, j6, j22 >>> 32, j16);
                long m5 = Mod$$ExternalSyntheticOutline0.m(j17, j8, m4 >>> 32, j19);
                long m6 = Mod$$ExternalSyntheticOutline0.m(j17, j11, m5 >>> 32, j21);
                long j23 = j20 + (m6 >>> 32);
                long j24 = iArr[11] & 4294967295L;
                long j25 = (iArr2[21] & 4294967295L) + (j23 >>> 32);
                long j26 = j23 & 4294967295L;
                long j27 = (j2 * j24) + (m4 & 4294967295L);
                int i11 = (int) j27;
                iArr2[17] = i10 | (i11 << 1);
                int i12 = i11 >>> 31;
                long m7 = Mod$$ExternalSyntheticOutline0.m(j24, j6, j27 >>> 32, m5 & 4294967295L);
                long m8 = Mod$$ExternalSyntheticOutline0.m(j24, j8, m7 >>> 32, m6 & 4294967295L);
                long m9 = Mod$$ExternalSyntheticOutline0.m(j24, j11, m8 >>> 32, j26);
                long m10 = Mod$$ExternalSyntheticOutline0.m(j24, j17, m9 >>> 32, j25 & 4294967295L);
                long j28 = (iArr2[22] & 4294967295L) + (j25 >>> 32) + (m10 >>> 32);
                int i13 = (int) m7;
                iArr2[18] = i12 | (i13 << 1);
                int i14 = (int) m8;
                iArr2[19] = (i13 >>> 31) | (i14 << 1);
                int i15 = (int) m9;
                iArr2[20] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) m10;
                iArr2[21] = i16 | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) j28;
                iArr2[22] = i18 | (i19 << 1);
                iArr2[23] = (i19 >>> 31) | ((iArr2[23] + ((int) (j28 >>> 32))) << 1);
                int addToEachOther = Nat192.addToEachOther(iArr2, iArr2);
                int addTo = addToEachOther + Nat192.addTo(iArr2, 18, iArr2, 12, Nat192.addTo(iArr2, 0, iArr2, 6, 0) + addToEachOther);
                int[] iArr3 = new int[6];
                Nat192.diff(iArr, iArr, iArr3);
                int[] iArr4 = new int[12];
                Nat192.square(iArr3, iArr4);
                Nat.addWordAt(24, Nat.subFrom(12, iArr4, 0, iArr2, 6) + addTo, iArr2, 18);
                return;
            }
            i2 = i5;
            i = i4;
            j = 4294967295L;
        }
    }
}
