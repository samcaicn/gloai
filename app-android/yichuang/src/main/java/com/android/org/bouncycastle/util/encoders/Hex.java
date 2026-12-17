package com.android.org.bouncycastle.util.encoders;

import com.android.org.bouncycastle.util.Strings;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class Hex {
    public static final HexEncoder encoder = new HexEncoder();

    public static byte[] decode(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            HexEncoder hexEncoder = encoder;
            int length = bArr.length;
            hexEncoder.getClass();
            byte[] bArr2 = new byte[36];
            while (length > 0 && HexEncoder.ignore$1((char) bArr[length - 1])) {
                length--;
            }
            int i = 0;
            int i2 = 0;
            while (i < length) {
                while (i < length && HexEncoder.ignore$1((char) bArr[i])) {
                    i++;
                }
                int i3 = i + 1;
                byte b = bArr[i];
                byte[] bArr3 = hexEncoder.decodingTable;
                byte b2 = bArr3[b];
                while (i3 < length && HexEncoder.ignore$1((char) bArr[i3])) {
                    i3++;
                }
                int i4 = i3 + 1;
                byte b3 = bArr3[bArr[i3]];
                if ((b2 | b3) >= 0) {
                    int i5 = i2 + 1;
                    bArr2[i2] = (byte) ((b2 << 4) | b3);
                    if (i5 == 36) {
                        byteArrayOutputStream.write(bArr2);
                        i2 = 0;
                    } else {
                        i2 = i5;
                    }
                    i = i4;
                } else {
                    throw new IOException("invalid characters encountered in Hex data");
                }
            }
            if (i2 > 0) {
                byteArrayOutputStream.write(bArr2, 0, i2);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new DecoderException("exception decoding Hex data: " + e.getMessage(), e);
        }
    }

    public static byte[] decodeStrict(String str) {
        try {
            return encoder.decodeStrict(str, 0, str.length());
        } catch (Exception e) {
            throw new DecoderException("exception decoding Hex string: " + e.getMessage(), e);
        }
    }

    public static byte[] encode(byte[] bArr) {
        return encode(bArr, 0, bArr.length);
    }

    public static String toHexString(byte[] bArr) {
        return toHexString(bArr, 0, bArr.length);
    }

    public static byte[] encode(byte[] bArr, int i, int i2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.encode(bArr, i, i2, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new EncoderException("exception encoding Hex string: " + e.getMessage(), e);
        }
    }

    public static String toHexString(byte[] bArr, int i, int i2) {
        return Strings.fromByteArray(encode(bArr, i, i2));
    }

    public static byte[] decodeStrict(String str, int i, int i2) {
        try {
            return encoder.decodeStrict(str, i, i2);
        } catch (Exception e) {
            throw new DecoderException("exception decoding Hex string: " + e.getMessage(), e);
        }
    }

    public static int encode(byte[] bArr, OutputStream outputStream) throws IOException {
        return encoder.encode(bArr, 0, bArr.length, outputStream);
    }

    public static int encode(byte[] bArr, int i, int i2, OutputStream outputStream) throws IOException {
        return encoder.encode(bArr, i, i2, outputStream);
    }

    public static byte[] decode(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.decode(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new DecoderException("exception decoding Hex string: " + e.getMessage(), e);
        }
    }

    public static int decode(String str, OutputStream outputStream) throws IOException {
        return encoder.decode(str, outputStream);
    }
}
