package com.android.org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class HexEncoder {
    public final byte[] encodingTable = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public final byte[] decodingTable = new byte[128];

    public HexEncoder() {
        byte[] bArr;
        int i = 0;
        int i2 = 0;
        while (true) {
            bArr = this.decodingTable;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = this.encodingTable;
            if (i < bArr2.length) {
                bArr[bArr2[i]] = (byte) i;
                i++;
            } else {
                bArr[65] = bArr[97];
                bArr[66] = bArr[98];
                bArr[67] = bArr[99];
                bArr[68] = bArr[100];
                bArr[69] = bArr[101];
                bArr[70] = bArr[102];
                return;
            }
        }
    }

    public static boolean ignore$1(char c) {
        if (c != '\n' && c != '\r' && c != '\t' && c != ' ') {
            return false;
        }
        return true;
    }

    public final int decode(String str, OutputStream outputStream) {
        byte[] bArr = new byte[36];
        int length = str.length();
        while (length > 0 && ignore$1(str.charAt(length - 1))) {
            length--;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            while (i < length && ignore$1(str.charAt(i))) {
                i++;
            }
            int i4 = i + 1;
            char charAt = str.charAt(i);
            byte[] bArr2 = this.decodingTable;
            byte b = bArr2[charAt];
            while (i4 < length && ignore$1(str.charAt(i4))) {
                i4++;
            }
            int i5 = i4 + 1;
            byte b2 = bArr2[str.charAt(i4)];
            if ((b | b2) >= 0) {
                int i6 = i2 + 1;
                bArr[i2] = (byte) ((b << 4) | b2);
                if (i6 == 36) {
                    outputStream.write(bArr);
                    i2 = 0;
                } else {
                    i2 = i6;
                }
                i3++;
                i = i5;
            } else {
                throw new IOException("invalid characters encountered in Hex string");
            }
        }
        if (i2 > 0) {
            outputStream.write(bArr, 0, i2);
        }
        return i3;
    }

    public final byte[] decodeStrict(String str, int i, int i2) {
        if (str != null) {
            if (i >= 0 && i2 >= 0 && i <= str.length() - i2) {
                if ((i2 & 1) == 0) {
                    int i3 = i2 >>> 1;
                    byte[] bArr = new byte[i3];
                    for (int i4 = 0; i4 < i3; i4++) {
                        char charAt = str.charAt(i);
                        byte[] bArr2 = this.decodingTable;
                        i += 2;
                        int i5 = bArr2[str.charAt(i + 1)] | (bArr2[charAt] << 4);
                        if (i5 >= 0) {
                            bArr[i4] = (byte) i5;
                        } else {
                            throw new IOException("invalid characters encountered in Hex string");
                        }
                    }
                    return bArr;
                }
                throw new IOException("a hexadecimal encoding must have an even number of characters");
            }
            throw new IndexOutOfBoundsException("invalid offset and/or length specified");
        }
        throw new NullPointerException("'str' cannot be null");
    }

    public final int encode(byte[] bArr, int i, int i2, OutputStream outputStream) {
        byte[] bArr2 = new byte[72];
        while (i2 > 0) {
            int min = Math.min(36, i2);
            int i3 = i + min;
            int i4 = 0;
            while (i < i3) {
                int i5 = i + 1;
                byte b = bArr[i];
                int i6 = i4 + 1;
                byte[] bArr3 = this.encodingTable;
                bArr2[i4] = bArr3[(b & 255) >>> 4];
                i4 += 2;
                bArr2[i6] = bArr3[b & 15];
                i = i5;
            }
            outputStream.write(bArr2, 0, i4);
            i2 -= min;
            i = i3;
        }
        return i2 * 2;
    }
}
