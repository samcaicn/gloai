package com.android.org.bouncycastle.util.encoders;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class Base64Encoder {
    public final byte[] encodingTable = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public final byte[] decodingTable = new byte[128];

    public Base64Encoder() {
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
                return;
            }
        }
    }

    public static boolean ignore(char c) {
        if (c != '\n' && c != '\r' && c != '\t' && c != ' ') {
            return false;
        }
        return true;
    }

    public static int nextI(byte[] bArr, int i, int i2) {
        while (i < i2 && ignore((char) bArr[i])) {
            i++;
        }
        return i;
    }

    public final int decode(byte[] bArr, int i, int i2, OutputStream outputStream) {
        byte[] bArr2 = new byte[54];
        int i3 = i + i2;
        while (i3 > i && ignore((char) bArr[i3 - 1])) {
            i3--;
        }
        if (i3 == 0) {
            return 0;
        }
        int i4 = i3;
        int i5 = 0;
        while (i4 > i && i5 != 4) {
            if (!ignore((char) bArr[i4 - 1])) {
                i5++;
            }
            i4--;
        }
        int nextI = nextI(bArr, i, i4);
        int i6 = 0;
        int i7 = 0;
        while (nextI < i4) {
            int i8 = nextI + 1;
            byte b = bArr[nextI];
            byte[] bArr3 = this.decodingTable;
            byte b2 = bArr3[b];
            int nextI2 = nextI(bArr, i8, i4);
            int i9 = nextI2 + 1;
            byte b3 = bArr3[bArr[nextI2]];
            int nextI3 = nextI(bArr, i9, i4);
            int i10 = nextI3 + 1;
            byte b4 = bArr3[bArr[nextI3]];
            int nextI4 = nextI(bArr, i10, i4);
            int i11 = nextI4 + 1;
            byte b5 = bArr3[bArr[nextI4]];
            if ((b2 | b3 | b4 | b5) >= 0) {
                bArr2[i6] = (byte) ((b2 << 2) | (b3 >> 4));
                int i12 = i6 + 2;
                bArr2[i6 + 1] = (byte) ((b3 << 4) | (b4 >> 2));
                i6 += 3;
                bArr2[i12] = (byte) ((b4 << 6) | b5);
                if (i6 == 54) {
                    outputStream.write(bArr2);
                    i6 = 0;
                }
                i7 += 3;
                nextI = nextI(bArr, i11, i4);
            } else {
                throw new IOException("invalid characters encountered in base64 data");
            }
        }
        if (i6 > 0) {
            outputStream.write(bArr2, 0, i6);
        }
        int nextI5 = nextI(bArr, nextI, i3);
        int nextI6 = nextI(bArr, nextI5 + 1, i3);
        int nextI7 = nextI(bArr, nextI6 + 1, i3);
        return i7 + decodeLastBlock(outputStream, (char) bArr[nextI5], (char) bArr[nextI6], (char) bArr[nextI7], (char) bArr[nextI(bArr, nextI7 + 1, i3)]);
    }

    public final int decodeLastBlock(OutputStream outputStream, char c, char c2, char c3, char c4) {
        byte[] bArr = this.decodingTable;
        if (c3 == '=') {
            if (c4 == '=') {
                byte b = bArr[c];
                byte b2 = bArr[c2];
                if ((b | b2) >= 0) {
                    outputStream.write((b2 >> 4) | (b << 2));
                    return 1;
                }
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        }
        if (c4 == '=') {
            byte b3 = bArr[c];
            byte b4 = bArr[c2];
            byte b5 = bArr[c3];
            if ((b3 | b4 | b5) >= 0) {
                outputStream.write((b3 << 2) | (b4 >> 4));
                outputStream.write((b5 >> 2) | (b4 << 4));
                return 2;
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        }
        byte b6 = bArr[c];
        byte b7 = bArr[c2];
        byte b8 = bArr[c3];
        byte b9 = bArr[c4];
        if ((b6 | b7 | b8 | b9) >= 0) {
            outputStream.write((b6 << 2) | (b7 >> 4));
            outputStream.write((b7 << 4) | (b8 >> 2));
            outputStream.write(b9 | (b8 << 6));
            return 3;
        }
        throw new IOException("invalid characters encountered at end of base64 data");
    }

    public final int encode(byte[] bArr, int i, int i2, OutputStream outputStream) {
        byte[] bArr2;
        byte[] bArr3 = new byte[72];
        int i3 = i;
        int i4 = i2;
        while (i4 > 0) {
            int min = Math.min(54, i4);
            int i5 = i3 + min;
            int i6 = i5 - 2;
            int i7 = i3;
            int i8 = 0;
            while (true) {
                bArr2 = this.encodingTable;
                if (i7 >= i6) {
                    break;
                }
                byte b = bArr[i7];
                int i9 = i7 + 2;
                int i10 = bArr[i7 + 1] & 255;
                i7 += 3;
                byte b2 = bArr[i9];
                bArr3[i8] = bArr2[(b >>> 2) & 63];
                bArr3[i8 + 1] = bArr2[((b << 4) | (i10 >>> 4)) & 63];
                int i11 = i8 + 3;
                bArr3[i8 + 2] = bArr2[((i10 << 2) | ((b2 & 255) >>> 6)) & 63];
                i8 += 4;
                bArr3[i11] = bArr2[b2 & 63];
            }
            int i12 = min - (i7 - i3);
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bArr[i7] & 255;
                    int i14 = bArr[i7 + 1] & 255;
                    bArr3[i8] = bArr2[(i13 >>> 2) & 63];
                    bArr3[i8 + 1] = bArr2[((i13 << 4) | (i14 >>> 4)) & 63];
                    int i15 = i8 + 3;
                    bArr3[i8 + 2] = bArr2[(i14 << 2) & 63];
                    i8 += 4;
                    bArr3[i15] = 61;
                }
            } else {
                int i16 = bArr[i7] & 255;
                bArr3[i8] = bArr2[(i16 >>> 2) & 63];
                bArr3[i8 + 1] = bArr2[(i16 << 4) & 63];
                int i17 = i8 + 3;
                bArr3[i8 + 2] = 61;
                i8 += 4;
                bArr3[i17] = 61;
            }
            outputStream.write(bArr3, 0, i8);
            i4 -= min;
            i3 = i5;
        }
        return ((i4 + 2) / 3) * 4;
    }

    public static int nextI(String str, int i, int i2) {
        while (i < i2 && ignore(str.charAt(i))) {
            i++;
        }
        return i;
    }

    public final int decode(String str, OutputStream outputStream) {
        byte[] bArr = new byte[54];
        int length = str.length();
        while (length > 0 && ignore(str.charAt(length - 1))) {
            length--;
        }
        if (length == 0) {
            return 0;
        }
        int i = length;
        int i2 = 0;
        while (i > 0 && i2 != 4) {
            if (!ignore(str.charAt(i - 1))) {
                i2++;
            }
            i--;
        }
        int nextI = nextI(str, 0, i);
        int i3 = 0;
        int i4 = 0;
        while (nextI < i) {
            int i5 = nextI + 1;
            char charAt = str.charAt(nextI);
            byte[] bArr2 = this.decodingTable;
            byte b = bArr2[charAt];
            int nextI2 = nextI(str, i5, i);
            int i6 = nextI2 + 1;
            byte b2 = bArr2[str.charAt(nextI2)];
            int nextI3 = nextI(str, i6, i);
            int i7 = nextI3 + 1;
            byte b3 = bArr2[str.charAt(nextI3)];
            int nextI4 = nextI(str, i7, i);
            int i8 = nextI4 + 1;
            byte b4 = bArr2[str.charAt(nextI4)];
            if ((b | b2 | b3 | b4) >= 0) {
                bArr[i3] = (byte) ((b << 2) | (b2 >> 4));
                int i9 = i3 + 2;
                bArr[i3 + 1] = (byte) ((b2 << 4) | (b3 >> 2));
                i3 += 3;
                bArr[i9] = (byte) ((b3 << 6) | b4);
                i4 += 3;
                if (i3 == 54) {
                    outputStream.write(bArr);
                    i3 = 0;
                }
                nextI = nextI(str, i8, i);
            } else {
                throw new IOException("invalid characters encountered in base64 data");
            }
        }
        if (i3 > 0) {
            outputStream.write(bArr, 0, i3);
        }
        int nextI5 = nextI(str, nextI, length);
        int nextI6 = nextI(str, nextI5 + 1, length);
        int nextI7 = nextI(str, nextI6 + 1, length);
        return i4 + decodeLastBlock(outputStream, str.charAt(nextI5), str.charAt(nextI6), str.charAt(nextI7), str.charAt(nextI(str, nextI7 + 1, length)));
    }
}
