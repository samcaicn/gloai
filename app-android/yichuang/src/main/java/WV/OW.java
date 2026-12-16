package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OW {
    public static NW a(Object obj) {
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) obj;
        NW nw = abstractC1823rr.c;
        if (nw == NW.f) {
            NW c = NW.c();
            abstractC1823rr.c = c;
            return c;
        }
        return nw;
    }

    public static boolean b(int i, C0497Te c0497Te, Object obj) {
        int i2 = c0497Te.b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        AbstractC0471Se abstractC0471Se = c0497Te.a;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 == 5) {
                                c0497Te.w(5);
                                ((NW) obj).d(5 | (i3 << 3), Integer.valueOf(abstractC0471Se.o()));
                                return true;
                            }
                            throw InvalidProtocolBufferException.d();
                        }
                        if (i != 0) {
                            return false;
                        }
                        throw InvalidProtocolBufferException.a();
                    }
                    NW c = NW.c();
                    int i5 = i3 << 3;
                    int i6 = i5 | 4;
                    int i7 = i + 1;
                    if (i7 >= 100) {
                        throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                    }
                    while (c0497Te.a() != Integer.MAX_VALUE && b(i7, c0497Te, c)) {
                    }
                    if (i6 == c0497Te.b) {
                        if (c.e) {
                            c.e = false;
                        }
                        ((NW) obj).d(i5 | 3, c);
                        return true;
                    }
                    throw InvalidProtocolBufferException.a();
                }
                ((NW) obj).d((i3 << 3) | 2, c0497Te.e());
                return true;
            }
            c0497Te.w(1);
            ((NW) obj).d((i3 << 3) | 1, Long.valueOf(abstractC0471Se.p()));
            return true;
        }
        c0497Te.w(0);
        ((NW) obj).d(i3 << 3, Long.valueOf(abstractC0471Se.s()));
        return true;
    }

    public static void c(Object obj, Object obj2) {
        ((AbstractC1823rr) obj).c = (NW) obj2;
    }
}
