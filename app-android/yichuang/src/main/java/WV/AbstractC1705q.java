package WV;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.q, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1705q implements RC {
    public int a;

    public final byte[] b() {
        int i;
        try {
            AbstractC1823rr abstractC1823rr = (AbstractC1823rr) this;
            if (abstractC1823rr.k()) {
                i = abstractC1823rr.g(null);
                if (i < 0) {
                    throw new IllegalStateException("serialized size must be non-negative, was " + i);
                }
            } else {
                int i2 = abstractC1823rr.b & Integer.MAX_VALUE;
                if (i2 == Integer.MAX_VALUE) {
                    i2 = abstractC1823rr.g(null);
                    if (i2 >= 0) {
                        abstractC1823rr.b = (abstractC1823rr.b & Integer.MIN_VALUE) | (i2 & Integer.MAX_VALUE);
                    } else {
                        throw new IllegalStateException("serialized size must be non-negative, was " + i2);
                    }
                }
                i = i2;
            }
            byte[] bArr = new byte[i];
            boolean z = AbstractC0575We.b;
            C0523Ue c0523Ue = new C0523Ue(bArr, i);
            ((AbstractC1823rr) this).n(c0523Ue);
            if (c0523Ue.F() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e) {
            throw new RuntimeException(AbstractC1915tH.a("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    public final void c(FileOutputStream fileOutputStream) {
        int i;
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) this;
        if (abstractC1823rr.k()) {
            i = abstractC1823rr.g(null);
            if (i < 0) {
                throw new IllegalStateException(AbstractC0657Zi.a(i, "serialized size must be non-negative, was "));
            }
        } else {
            i = abstractC1823rr.b & Integer.MAX_VALUE;
            if (i == Integer.MAX_VALUE) {
                i = abstractC1823rr.g(null);
                if (i >= 0) {
                    abstractC1823rr.b = (abstractC1823rr.b & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
                } else {
                    throw new IllegalStateException(AbstractC0657Zi.a(i, "serialized size must be non-negative, was "));
                }
            }
        }
        int g = AbstractC0575We.g(i) + i;
        if (g > 4096) {
            g = 4096;
        }
        C0549Ve c0549Ve = new C0549Ve(fileOutputStream, g);
        c0549Ve.C(i);
        abstractC1823rr.n(c0549Ve);
        if (c0549Ve.e > 0) {
            c0549Ve.K();
        }
    }

    public final void d(OutputStream outputStream) {
        int i;
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) this;
        if (abstractC1823rr.k()) {
            i = abstractC1823rr.g(null);
            if (i < 0) {
                throw new IllegalStateException(AbstractC0657Zi.a(i, "serialized size must be non-negative, was "));
            }
        } else {
            i = abstractC1823rr.b & Integer.MAX_VALUE;
            if (i == Integer.MAX_VALUE) {
                i = abstractC1823rr.g(null);
                if (i >= 0) {
                    abstractC1823rr.b = (abstractC1823rr.b & Integer.MIN_VALUE) | (i & Integer.MAX_VALUE);
                } else {
                    throw new IllegalStateException(AbstractC0657Zi.a(i, "serialized size must be non-negative, was "));
                }
            }
        }
        boolean z = AbstractC0575We.b;
        if (i > 4096) {
            i = 4096;
        }
        C0549Ve c0549Ve = new C0549Ve(outputStream, i);
        abstractC1823rr.n(c0549Ve);
        if (c0549Ve.e > 0) {
            c0549Ve.K();
        }
    }
}
