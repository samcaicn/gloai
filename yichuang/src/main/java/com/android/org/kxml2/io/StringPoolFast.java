package com.android.org.kxml2.io;

import dalvik.bytecode.Opcodes;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public final class StringPoolFast {
    private static final int POOL_LENGTH = 512;
    private static final int SHORTPOOL_LENGTH = 256;
    private static final int VALUE_SHIFT = 16;
    private final String[] pool = new String[512];
    private final int[] poolHash = new int[512];
    private final String[] shortPool = new String[256];
    private final long[] shortValue = new long[256];
    private final long[] shortValue_2 = new long[256];

    private static boolean contentEquals(String s, char[] chars, int start, int length) {
        if (s.length() != length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (chars[start + i] != s.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public String get(char[] cArr, int i, int i2) {
        if (i2 < 9) {
            long j = cArr[i];
            long j2 = 0;
            char c = cArr[i];
            int i3 = c;
            if (i2 > 1) {
                char c2 = cArr[i + 1];
                int i4 = (c * 31) + c2;
                j = (j << 16) + c2;
                i3 = i4;
                if (i2 > 2) {
                    char c3 = cArr[i + 2];
                    int i5 = (i4 * 31) + c3;
                    j = (j << 16) + c3;
                    i3 = i5;
                    if (i2 > 3) {
                        char c4 = cArr[i + 3];
                        int i6 = (i5 * 31) + c4;
                        j = (j << 16) + c4;
                        i3 = i6;
                        if (i2 > 4) {
                            char c5 = cArr[i + 4];
                            int i7 = (i6 * 31) + c5;
                            j2 = c5;
                            i3 = i7;
                            if (i2 > 5) {
                                char c6 = cArr[i + 5];
                                int i8 = (i7 * 31) + c6;
                                j2 = (j2 << 16) + c6;
                                i3 = i8;
                                if (i2 > 6) {
                                    char c7 = cArr[i + 6];
                                    int i9 = (i8 * 31) + c7;
                                    j2 = (j2 << 16) + c7;
                                    i3 = i9;
                                    if (i2 > 7) {
                                        char c8 = cArr[i + 7];
                                        j2 = (j2 << 16) + c8;
                                        i3 = (i9 * 31) + c8;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i10 = i3 ^ ((i3 >>> 20) ^ (i3 >>> 12));
            int i11 = (i10 ^ ((i10 >>> 7) ^ (i10 >>> 4))) & 255;
            if (this.shortValue[i11] == j && this.shortValue_2[i11] == j2) {
                return this.shortPool[i11];
            }
            String str = new String(cArr, i, i2);
            this.shortValue[i11] = j;
            this.shortValue_2[i11] = j2;
            this.shortPool[i11] = str;
            return str;
        }
        int i12 = (((((((((((((((0 * 31) + cArr[i]) * 31) + cArr[i + 1]) * 31) + cArr[i + 2]) * 31) + cArr[i + 3]) * 31) + cArr[i + 4]) * 31) + cArr[i + 5]) * 31) + cArr[i + 6]) * 31) + cArr[i + 7];
        for (int i13 = i + 8; i13 < i + i2; i13++) {
            i12 = (i12 * 31) + cArr[i13];
        }
        int i14 = i12 ^ ((i12 >>> 20) ^ (i12 >>> 12));
        int i15 = i14 ^ ((i14 >>> 7) ^ (i14 >>> 4));
        int i16 = i15 & Opcodes.OP_CHECK_CAST_JUMBO;
        String str2 = this.pool[i16];
        if (str2 != null && i15 == this.poolHash[i16] && contentEquals(str2, cArr, i, i2)) {
            return str2;
        }
        String str3 = new String(cArr, i, i2);
        this.pool[i16] = str3;
        this.poolHash[i16] = i15;
        return str3;
    }
}
