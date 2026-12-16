package com.bytedance.android.tools.a.a;

import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;

/* compiled from: FastProtoWriter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private byte[] a;
    private int b;

    public static int c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int e(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public a a(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
        return this;
    }

    public void a(byte[] bArr) {
        System.arraycopy(bArr, 0, this.a, this.b, bArr.length);
        this.b += bArr.length;
    }

    public void a(String str) {
        int i = 0;
        while (i < str.length()) {
            char charAt = str.charAt(i);
            if (charAt < 128) {
                byte[] bArr = this.a;
                int i2 = this.b;
                this.b = i2 + 1;
                bArr[i2] = (byte) charAt;
            } else if (charAt < 2048) {
                byte[] bArr2 = this.a;
                int i3 = this.b;
                int i4 = i3 + 1;
                this.b = i4;
                bArr2[i3] = (byte) ((charAt >> 6) | 192);
                this.b = i4 + 1;
                bArr2[i4] = (byte) ((charAt & '?') | RoomErrorKt.ERROR_CODE_TEEN_MODE);
            } else if (charAt < 55296 || charAt > 57343) {
                byte[] bArr3 = this.a;
                int i5 = this.b;
                int i6 = i5 + 1;
                this.b = i6;
                bArr3[i5] = (byte) ((charAt >> '\f') | 224);
                int i7 = i6 + 1;
                this.b = i7;
                bArr3[i6] = (byte) ((63 & (charAt >> 6)) | RoomErrorKt.ERROR_CODE_TEEN_MODE);
                this.b = i7 + 1;
                bArr3[i7] = (byte) ((charAt & '?') | RoomErrorKt.ERROR_CODE_TEEN_MODE);
            } else {
                int i8 = i + 1;
                char charAt2 = i8 < str.length() ? str.charAt(i8) : (char) 0;
                if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                    byte[] bArr4 = this.a;
                    int i9 = this.b;
                    this.b = i9 + 1;
                    bArr4[i9] = 63;
                    i = i8;
                } else {
                    int i10 = (((charAt & 10239) << 10) | (9215 & charAt2)) + 65536;
                    byte[] bArr5 = this.a;
                    int i11 = this.b;
                    int i12 = i11 + 1;
                    this.b = i12;
                    bArr5[i11] = (byte) ((i10 >> 18) | 240);
                    int i13 = i12 + 1;
                    this.b = i13;
                    bArr5[i12] = (byte) (((i10 >> 12) & 63) | RoomErrorKt.ERROR_CODE_TEEN_MODE);
                    int i14 = i13 + 1;
                    this.b = i14;
                    bArr5[i13] = (byte) (((i10 >> 6) & 63) | RoomErrorKt.ERROR_CODE_TEEN_MODE);
                    this.b = i14 + 1;
                    bArr5[i14] = (byte) ((i10 & 63) | RoomErrorKt.ERROR_CODE_TEEN_MODE);
                    i += 2;
                }
            }
            i++;
        }
    }

    public void a(int i) {
        if (i >= 0) {
            b(i);
        } else {
            a(i);
        }
    }

    public void b(int i) {
        while ((i & (-128)) != 0) {
            byte[] bArr = this.a;
            int i2 = this.b;
            this.b = i2 + 1;
            bArr[i2] = (byte) ((i & RoomErrorKt.ERROR_CODE_SECRET_USER) | RoomErrorKt.ERROR_CODE_TEEN_MODE);
            i >>>= 7;
        }
        byte[] bArr2 = this.a;
        int i3 = this.b;
        this.b = i3 + 1;
        bArr2[i3] = (byte) i;
    }

    public void a(long j) {
        while (((-128) & j) != 0) {
            byte[] bArr = this.a;
            int i = this.b;
            this.b = i + 1;
            bArr[i] = (byte) ((((int) j) & RoomErrorKt.ERROR_CODE_SECRET_USER) | RoomErrorKt.ERROR_CODE_TEEN_MODE);
            j >>>= 7;
        }
        byte[] bArr2 = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr2[i2] = (byte) j;
    }

    public void c(int i) {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        this.b = i4;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        this.b = i5;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        this.b = i5 + 1;
        bArr[i5] = (byte) (i & 255);
    }

    public void b(long j) {
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        this.b = i3;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        this.b = i4;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        this.b = i5;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        this.b = i6;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        this.b = i7;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        this.b = i8;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        this.b = i8 + 1;
        bArr[i8] = (byte) (j & 255);
    }

    public static int b(String str) {
        int i;
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt >= 128) {
                if (charAt < 2048) {
                    i3 += 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    i3 += 3;
                } else if (charAt <= 56319 && (i = i2 + 1) < length && str.charAt(i) >= 56320 && str.charAt(i) <= 57343) {
                    i3 += 4;
                    i2 = i;
                }
                i2++;
            }
            i3++;
            i2++;
        }
        return i3;
    }

    public static int d(int i) {
        if (i >= 0) {
            return e(i);
        }
        return 10;
    }
}
