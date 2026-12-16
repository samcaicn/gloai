package WV;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ac, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0716ac implements Iterable, Serializable {
    public static final C0716ac c = new C0716ac(AbstractC0152Fw.b);
    public static final C0781bc d;
    public int a = 0;
    public final byte[] b;

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.bc, java.lang.Object] */
    static {
        Class cls = AbstractC1324k1.a;
        d = new Object();
    }

    public C0716ac(byte[] bArr) {
        bArr.getClass();
        this.b = bArr;
    }

    public static int c(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) < 0) {
            if (i >= 0) {
                if (i2 < i) {
                    throw new IndexOutOfBoundsException(S2.a(i, "Beginning index larger than ending index: ", i2, ", "));
                }
                throw new IndexOutOfBoundsException(S2.a(i2, "End index: ", i3, " >= "));
            }
            throw new IndexOutOfBoundsException(S2.b("Beginning index: ", i, " < 0"));
        }
        return i4;
    }

    public static C0716ac d(byte[] bArr, int i, int i2) {
        c(i, i + i2, bArr.length);
        d.getClass();
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C0716ac(bArr2);
    }

    public byte b(int i) {
        return this.b[i];
    }

    public void e(byte[] bArr, int i) {
        System.arraycopy(this.b, 0, bArr, 0, i);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof C0716ac) && size() == ((C0716ac) obj).size()) {
                if (size() != 0) {
                    if (obj instanceof C0716ac) {
                        C0716ac c0716ac = (C0716ac) obj;
                        int i = this.a;
                        int i2 = c0716ac.a;
                        if (i == 0 || i2 == 0 || i == i2) {
                            int size = size();
                            if (size <= c0716ac.size()) {
                                if (size <= c0716ac.size()) {
                                    int f = f() + size;
                                    int f2 = f();
                                    int f3 = c0716ac.f();
                                    while (f2 < f) {
                                        if (this.b[f2] != c0716ac.b[f3]) {
                                            return false;
                                        }
                                        f2++;
                                        f3++;
                                    }
                                    return true;
                                }
                                throw new IllegalArgumentException(S2.a(size, "Ran off end of other: 0, ", c0716ac.size(), ", "));
                            }
                            throw new IllegalArgumentException("Length too large: " + size + size());
                        }
                        return false;
                    }
                    return obj.equals(this);
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int f() {
        return 0;
    }

    public byte g(int i) {
        return this.b[i];
    }

    public final void h(AbstractC0575We abstractC0575We) {
        abstractC0575We.a(this.b, f(), size());
    }

    public final int hashCode() {
        int i = 1;
        int i2 = this.a;
        if (i2 == 0) {
            int size = size();
            int f = f();
            Charset charset = AbstractC0152Fw.a;
            int i3 = size;
            for (int i4 = f; i4 < f + size; i4++) {
                i3 = (i3 * 31) + this.b[i4];
            }
            if (i3 != 0) {
                i = i3;
            }
            this.a = i;
            return i;
        }
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0624Yb(this);
    }

    public int size() {
        return this.b.length;
    }

    public final String toString() {
        C0716ac c0650Zb;
        String a;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            a = AbstractC1673pU.a(this);
        } else {
            int c2 = c(0, 47, size());
            if (c2 == 0) {
                c0650Zb = c;
            } else {
                c0650Zb = new C0650Zb(this.b, f(), c2);
            }
            a = AbstractC1960u.a(AbstractC1673pU.a(c0650Zb), "...");
        }
        return "<ByteString@" + hexString + " size=" + size + " contents=\"" + a + "\">";
    }
}
