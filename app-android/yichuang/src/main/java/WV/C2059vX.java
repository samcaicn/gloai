package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2059vX {
    public static String b(ByteBuffer byteBuffer, int i, int i2) {
        if ((i | i2 | ((byteBuffer.limit() - i) - i2)) >= 0) {
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = byteBuffer.get(i);
                if (b < 0) {
                    break;
                }
                i++;
                cArr[i4] = (char) b;
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = byteBuffer.get(i);
                if (b2 >= 0) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) b2;
                    int i8 = i6;
                    while (i8 < i3) {
                        byte b3 = byteBuffer.get(i8);
                        if (b3 < 0) {
                            break;
                        }
                        i8++;
                        cArr[i7] = (char) b3;
                        i7++;
                    }
                    i5 = i7;
                    i = i8;
                } else if (b2 < -32) {
                    if (i6 < i3) {
                        i += 2;
                        AbstractC1995uX.c(b2, byteBuffer.get(i6), cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.c();
                    }
                } else if (b2 < -16) {
                    if (i6 < i3 - 1) {
                        int i9 = i + 2;
                        i += 3;
                        AbstractC1995uX.b(b2, byteBuffer.get(i6), byteBuffer.get(i9), cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.c();
                    }
                } else if (i6 < i3 - 2) {
                    byte b4 = byteBuffer.get(i6);
                    int i10 = i + 3;
                    byte b5 = byteBuffer.get(i + 2);
                    i += 4;
                    AbstractC1995uX.a(b2, b4, b5, byteBuffer.get(i10), cArr, i5);
                    i5 += 2;
                } else {
                    throw InvalidProtocolBufferException.c();
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public final String a(byte[] bArr, int i, int i2) {
        if ((i | i2 | ((bArr.length - i) - i2)) >= 0) {
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte b = bArr[i];
                if (b < 0) {
                    break;
                }
                i++;
                cArr[i4] = (char) b;
                i4++;
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                if (b2 >= 0) {
                    int i7 = i5 + 1;
                    cArr[i5] = (char) b2;
                    int i8 = i6;
                    while (i8 < i3) {
                        byte b3 = bArr[i8];
                        if (b3 < 0) {
                            break;
                        }
                        i8++;
                        cArr[i7] = (char) b3;
                        i7++;
                    }
                    i5 = i7;
                    i = i8;
                } else if (b2 < -32) {
                    if (i6 < i3) {
                        i += 2;
                        AbstractC1995uX.c(b2, bArr[i6], cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.c();
                    }
                } else if (b2 < -16) {
                    if (i6 < i3 - 1) {
                        int i9 = i + 2;
                        i += 3;
                        AbstractC1995uX.b(b2, bArr[i6], bArr[i9], cArr, i5);
                        i5++;
                    } else {
                        throw InvalidProtocolBufferException.c();
                    }
                } else if (i6 < i3 - 2) {
                    byte b4 = bArr[i6];
                    int i10 = i + 3;
                    byte b5 = bArr[i + 2];
                    i += 4;
                    AbstractC1995uX.a(b2, b4, b5, bArr[i10], cArr, i5);
                    i5 += 2;
                } else {
                    throw InvalidProtocolBufferException.c();
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
    }
}
