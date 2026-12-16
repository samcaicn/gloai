package com.android.org.bouncycastle.math.raw;

import com.android.org.bouncycastle.util.Integers;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class Mod {
    public static int add30(int i, int[] iArr, int[] iArr2) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = iArr[i4] + iArr2[i4] + i3;
            iArr[i4] = 1073741823 & i5;
            i3 = i5 >> 30;
        }
        int i6 = iArr[i2] + iArr2[i2] + i3;
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static void checkedModOddInverse(int[] iArr, int[] iArr2, int[] iArr3) {
        if (modOddInverse(iArr, iArr2, iArr3) != 0) {
        } else {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    public static void decode30(int i, int[] iArr, int[] iArr2) {
        int i2 = 0;
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        while (i > 0) {
            while (i4 < Math.min(32, i)) {
                j |= iArr[i2] << i4;
                i4 += 30;
                i2++;
            }
            iArr2[i3] = (int) j;
            j >>>= 32;
            i4 -= 32;
            i -= 32;
            i3++;
        }
    }

    public static void encode30(int i, int[] iArr, int[] iArr2) {
        int i2 = 0;
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        while (i > 0) {
            if (i2 < Math.min(30, i)) {
                j |= (iArr[i3] & 4294967295L) << i2;
                i2 += 32;
                i3++;
            }
            iArr2[i4] = ((int) j) & 1073741823;
            j >>>= 30;
            i2 -= 30;
            i -= 30;
            i4++;
        }
    }

    public static int modOddInverse(int[] iArr, int[] iArr2, int[] iArr3) {
        int i;
        int length = iArr.length;
        int i2 = 1;
        int numberOfLeadingZeros = (length << 5) - Integers.numberOfLeadingZeros(iArr[length - 1]);
        int i3 = 30;
        int i4 = (numberOfLeadingZeros + 29) / 30;
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[i4];
        int[] iArr6 = new int[i4];
        int[] iArr7 = new int[i4];
        int[] iArr8 = new int[i4];
        int i5 = 0;
        iArr5[0] = 1;
        encode30(numberOfLeadingZeros, iArr2, iArr7);
        encode30(numberOfLeadingZeros, iArr, iArr8);
        System.arraycopy(iArr8, 0, iArr6, 0, i4);
        int i6 = iArr8[0];
        int i7 = (2 - (i6 * i6)) * i6;
        int i8 = (2 - (i6 * i7)) * i7;
        int i9 = (2 - (i6 * i8)) * i8;
        int i10 = (2 - (i6 * i9)) * i9;
        int i11 = numberOfLeadingZeros * 49;
        if (numberOfLeadingZeros < 46) {
            i = 80;
        } else {
            i = 47;
        }
        int i12 = (i11 + i) / 17;
        int i13 = -1;
        int i14 = 0;
        while (i14 < i12) {
            int i15 = iArr6[i5];
            int i16 = iArr7[i5];
            int i17 = i13;
            int i18 = i14;
            int i19 = i12;
            int i20 = i5;
            int i21 = i20;
            int i22 = i2;
            int i23 = i22;
            int i24 = i21;
            while (i20 < i3) {
                int i25 = i17 >> 31;
                int i26 = -(i16 & 1);
                int i27 = i16 + (((i15 ^ i25) - i25) & i26);
                i21 += ((i23 ^ i25) - i25) & i26;
                i22 += ((i24 ^ i25) - i25) & i26;
                int i28 = i25 & i26;
                i17 = (i17 ^ i28) - (i28 + 1);
                i15 += i27 & i28;
                i16 = i27 >> 1;
                i23 = (i23 + (i21 & i28)) << 1;
                i24 = (i24 + (i28 & i22)) << 1;
                i20++;
                i3 = 30;
            }
            int[] iArr9 = {i23, i24, i21, i22};
            updateDE30(i4, iArr4, iArr5, iArr9, i10, iArr8);
            updateFG30(i4, iArr6, iArr7, iArr9);
            i14 = i18 + 30;
            i13 = i17;
            i5 = 0;
            i12 = i19;
            i2 = 1;
            i3 = 30;
        }
        int i29 = i5;
        int i30 = i4 - 1;
        int i31 = iArr6[i30] >> 31;
        int i32 = i29;
        int i33 = i32;
        while (i33 < i30) {
            int i34 = ((iArr6[i33] ^ i31) - i31) + i32;
            iArr6[i33] = i34 & 1073741823;
            i33++;
            i32 = i34 >> 30;
        }
        iArr6[i30] = ((iArr6[i30] ^ i31) - i31) + i32;
        int i35 = iArr4[i30] >> 31;
        int i36 = i29;
        int i37 = i36;
        while (i37 < i30) {
            int i38 = (((iArr4[i37] + (iArr8[i37] & i35)) ^ i31) - i31) + i36;
            iArr4[i37] = i38 & 1073741823;
            i37++;
            i36 = i38 >> 30;
        }
        int i39 = (((iArr4[i30] + (i35 & iArr8[i30])) ^ i31) - i31) + i36;
        iArr4[i30] = i39;
        int i40 = i39 >> 31;
        for (int i41 = i29; i41 < i30; i41++) {
            int i42 = iArr4[i41] + (iArr8[i41] & i40) + i29;
            iArr4[i41] = i42 & 1073741823;
            i29 = i42 >> 30;
        }
        iArr4[i30] = iArr4[i30] + (i40 & iArr8[i30]) + i29;
        decode30(numberOfLeadingZeros, iArr4, iArr3);
        return Nat.equalTo(i4, iArr6, 1) & Nat.equalToZero(i4, iArr7);
    }

    public static int negate30(int i, int[] iArr) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 - iArr[i4];
            iArr[i4] = 1073741823 & i5;
            i3 = i5 >> 30;
        }
        int i6 = i3 - iArr[i2];
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static void updateDE30(int i, int[] iArr, int[] iArr2, int[] iArr3, int i2, int[] iArr4) {
        int i3 = i;
        int i4 = iArr3[0];
        int i5 = iArr3[1];
        int i6 = iArr3[2];
        int i7 = iArr3[3];
        int i8 = i3 - 1;
        int i9 = iArr[i8] >> 31;
        int i10 = iArr2[i8] >> 31;
        int i11 = (i4 & i9) + (i5 & i10);
        int i12 = (i9 & i6) + (i10 & i7);
        int i13 = iArr4[0];
        long j = i4;
        long j2 = iArr[0];
        long j3 = i5;
        long j4 = iArr2[0];
        long j5 = (j3 * j4) + (j * j2);
        long j6 = i6;
        long j7 = i7;
        long j8 = (j4 * j7) + (j2 * j6);
        long j9 = i13;
        long j10 = i11 - (((((int) j5) * i2) + i11) & 1073741823);
        long j11 = (j9 * j10) + j5;
        long j12 = i12 - (((((int) j8) * i2) + i12) & 1073741823);
        long j13 = ((j9 * j12) + j8) >> 30;
        long j14 = j11 >> 30;
        int i14 = 1;
        while (i14 < i3) {
            int i15 = iArr4[i14];
            int i16 = iArr[i14];
            int i17 = iArr2[i14];
            long j15 = j12;
            int i18 = i14;
            long j16 = i16;
            long j17 = i17;
            int i19 = i8;
            long j18 = i15;
            long m = Mod$$ExternalSyntheticOutline0.m(j18, j10, (j3 * j17) + (j * j16), j14);
            long m2 = Mod$$ExternalSyntheticOutline0.m(j18, j15, (j17 * j7) + (j16 * j6), j13);
            int i20 = i18 - 1;
            iArr[i20] = ((int) m) & 1073741823;
            j14 = m >> 30;
            iArr2[i20] = ((int) m2) & 1073741823;
            i14 = i18 + 1;
            j13 = m2 >> 30;
            i8 = i19;
            j12 = j15;
            i3 = i;
        }
        int i21 = i8;
        iArr[i21] = (int) j14;
        iArr2[i21] = (int) j13;
    }

    public static void updateFG30(int i, int[] iArr, int[] iArr2, int[] iArr3) {
        int i2 = i;
        int i3 = iArr3[0];
        boolean z = true;
        int i4 = iArr3[1];
        int i5 = iArr3[2];
        int i6 = iArr3[3];
        long j = i3;
        long j2 = iArr[0];
        long j3 = i4;
        long j4 = iArr2[0];
        long j5 = i5;
        long j6 = i6;
        long j7 = ((j3 * j4) + (j * j2)) >> 30;
        long j8 = ((j4 * j6) + (j2 * j5)) >> 30;
        int i7 = 1;
        while (i7 < i2) {
            long j9 = iArr[i7];
            long j10 = iArr2[i7];
            long m = Mod$$ExternalSyntheticOutline0.m(j3, j10, j * j9, j7);
            long m2 = Mod$$ExternalSyntheticOutline0.m(j6, j10, j5 * j9, j8);
            int i8 = i7 - 1;
            iArr[i8] = ((int) m) & 1073741823;
            iArr2[i8] = 1073741823 & ((int) m2);
            j8 = m2 >> 30;
            i7++;
            i2 = i;
            j7 = m >> 30;
            j3 = j3;
            z = true;
        }
        int i9 = i - 1;
        iArr[i9] = (int) j7;
        iArr2[i9] = (int) j8;
    }
}
