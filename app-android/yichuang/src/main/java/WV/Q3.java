package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class Q3 {
    public static int a(byte[] bArr, int i, P3 p3) {
        int h = h(bArr, i, p3);
        int i2 = p3.a;
        if (i2 >= 0) {
            if (i2 <= bArr.length - h) {
                if (i2 == 0) {
                    p3.c = C0716ac.c;
                    return h;
                }
                p3.c = C0716ac.d(bArr, h, i2);
                return h + i2;
            }
            throw InvalidProtocolBufferException.h();
        }
        throw InvalidProtocolBufferException.f();
    }

    public static int b(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static long c(byte[] bArr, int i) {
        return ((bArr[i + 7] & 255) << 56) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public static int d(InterfaceC1154hN interfaceC1154hN, byte[] bArr, int i, int i2, P3 p3) {
        Object h = interfaceC1154hN.h();
        int l = l(h, interfaceC1154hN, bArr, i, i2, p3);
        interfaceC1154hN.i(h);
        p3.c = h;
        return l;
    }

    public static int e(InterfaceC1154hN interfaceC1154hN, int i, byte[] bArr, int i2, int i3, InterfaceC0126Ew interfaceC0126Ew, P3 p3) {
        int d = d(interfaceC1154hN, bArr, i2, i3, p3);
        interfaceC0126Ew.add(p3.c);
        while (d < i3) {
            int h = h(bArr, d, p3);
            if (i != p3.a) {
                break;
            }
            d = d(interfaceC1154hN, bArr, h, i3, p3);
            interfaceC0126Ew.add(p3.c);
        }
        return d;
    }

    public static int f(int i, byte[] bArr, int i2, int i3, NW nw, P3 p3) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                nw.d(i, Integer.valueOf(b(bArr, i2)));
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.b();
                        }
                        NW c = NW.c();
                        int i5 = (i & (-8)) | 4;
                        int i6 = p3.d + 1;
                        p3.d = i6;
                        if (i6 < 100) {
                            int i7 = 0;
                            while (true) {
                                if (i2 >= i3) {
                                    break;
                                }
                                int h = h(bArr, i2, p3);
                                i7 = p3.a;
                                if (i7 == i5) {
                                    i2 = h;
                                    break;
                                }
                                i2 = f(i7, bArr, h, i3, c, p3);
                            }
                            p3.d--;
                            if (i2 <= i3 && i7 == i5) {
                                nw.d(i, c);
                                return i2;
                            }
                            throw InvalidProtocolBufferException.g();
                        }
                        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    int h2 = h(bArr, i2, p3);
                    int i8 = p3.a;
                    if (i8 >= 0) {
                        if (i8 <= bArr.length - h2) {
                            if (i8 == 0) {
                                nw.d(i, C0716ac.c);
                            } else {
                                nw.d(i, C0716ac.d(bArr, h2, i8));
                            }
                            return h2 + i8;
                        }
                        throw InvalidProtocolBufferException.h();
                    }
                    throw InvalidProtocolBufferException.f();
                }
                nw.d(i, Long.valueOf(c(bArr, i2)));
                return i2 + 8;
            }
            int j = j(bArr, i2, p3);
            nw.d(i, Long.valueOf(p3.b));
            return j;
        }
        throw InvalidProtocolBufferException.b();
    }

    public static int g(int i, byte[] bArr, int i2, P3 p3) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            p3.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & Byte.MAX_VALUE) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            p3.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            p3.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & Byte.MAX_VALUE) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            p3.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] < 0) {
                i10 = i12;
            } else {
                p3.a = i11;
                return i12;
            }
        }
    }

    public static int h(byte[] bArr, int i, P3 p3) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b >= 0) {
            p3.a = b;
            return i2;
        }
        return g(b, bArr, i2, p3);
    }

    public static int i(int i, byte[] bArr, int i2, int i3, InterfaceC0126Ew interfaceC0126Ew, P3 p3) {
        C1124gw c1124gw = (C1124gw) interfaceC0126Ew;
        int h = h(bArr, i2, p3);
        c1124gw.c(p3.a);
        while (h < i3) {
            int h2 = h(bArr, h, p3);
            if (i != p3.a) {
                break;
            }
            h = h(bArr, h2, p3);
            c1124gw.c(p3.a);
        }
        return h;
    }

    public static int j(byte[] bArr, int i, P3 p3) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            p3.b = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & Byte.MAX_VALUE) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & Byte.MAX_VALUE) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        p3.b = j2;
        return i3;
    }

    public static int k(Object obj, InterfaceC1154hN interfaceC1154hN, byte[] bArr, int i, int i2, int i3, P3 p3) {
        C0949eD c0949eD = (C0949eD) interfaceC1154hN;
        int i4 = p3.d + 1;
        p3.d = i4;
        if (i4 < 100) {
            int H = c0949eD.H(obj, bArr, i, i2, i3, p3);
            p3.d--;
            p3.c = obj;
            return H;
        }
        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public static int l(Object obj, InterfaceC1154hN interfaceC1154hN, byte[] bArr, int i, int i2, P3 p3) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = g(i4, bArr, i3, p3);
            i4 = p3.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            int i6 = p3.d + 1;
            p3.d = i6;
            if (i6 < 100) {
                int i7 = i5 + i4;
                interfaceC1154hN.j(obj, bArr, i5, i7, p3);
                p3.d--;
                p3.c = obj;
                return i7;
            }
            throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        throw InvalidProtocolBufferException.h();
    }

    public static int m(int i, byte[] bArr, int i2, int i3, P3 p3) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 != 0) {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 == 5) {
                                return i2 + 4;
                            }
                            throw InvalidProtocolBufferException.b();
                        }
                        int i5 = (i & (-8)) | 4;
                        int i6 = 0;
                        while (i2 < i3) {
                            i2 = h(bArr, i2, p3);
                            i6 = p3.a;
                            if (i6 == i5) {
                                break;
                            }
                            i2 = m(i6, bArr, i2, i3, p3);
                        }
                        if (i2 <= i3 && i6 == i5) {
                            return i2;
                        }
                        throw InvalidProtocolBufferException.g();
                    }
                    return h(bArr, i2, p3) + p3.a;
                }
                return i2 + 8;
            }
            return j(bArr, i2, p3);
        }
        throw InvalidProtocolBufferException.b();
    }
}
