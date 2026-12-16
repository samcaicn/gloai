package WV;

import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import com.google.protobuf.Utf8$UnpairedSurrogateException;
import java.io.OutputStream;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ve, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0549Ve extends AbstractC0575We {
    public final byte[] c;
    public final int d;
    public int e;
    public final OutputStream f;

    public C0549Ve(OutputStream outputStream, int i) {
        if (i >= 0) {
            int max = Math.max(i, 20);
            this.c = new byte[max];
            this.d = max;
            if (outputStream != null) {
                this.f = outputStream;
                return;
            }
            throw new NullPointerException("out");
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    @Override // WV.AbstractC0575We
    public final void A(int i, int i2) {
        C((i << 3) | i2);
    }

    @Override // WV.AbstractC0575We
    public final void B(int i, int i2) {
        L(20);
        H(i, 0);
        I(i2);
    }

    @Override // WV.AbstractC0575We
    public final void C(int i) {
        L(5);
        I(i);
    }

    @Override // WV.AbstractC0575We
    public final void D(int i, long j) {
        L(20);
        H(i, 0);
        J(j);
    }

    @Override // WV.AbstractC0575We
    public final void E(long j) {
        L(10);
        J(j);
    }

    public final void F(int i) {
        int i2 = this.e;
        byte[] bArr = this.c;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.e = i2 + 4;
    }

    public final void G(long j) {
        int i = this.e;
        byte[] bArr = this.c;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.e = i + 8;
    }

    public final void H(int i, int i2) {
        I((i << 3) | i2);
    }

    public final void I(int i) {
        boolean z = AbstractC0575We.b;
        byte[] bArr = this.c;
        if (z) {
            while ((i & (-128)) != 0) {
                int i2 = this.e;
                this.e = i2 + 1;
                ZW.f(bArr, i2, (byte) (i | 128));
                i >>>= 7;
            }
            int i3 = this.e;
            this.e = i3 + 1;
            ZW.f(bArr, i3, (byte) i);
            return;
        }
        while ((i & (-128)) != 0) {
            int i4 = this.e;
            this.e = i4 + 1;
            bArr[i4] = (byte) (i | 128);
            i >>>= 7;
        }
        int i5 = this.e;
        this.e = i5 + 1;
        bArr[i5] = (byte) i;
    }

    public final void J(long j) {
        boolean z = AbstractC0575We.b;
        byte[] bArr = this.c;
        if (z) {
            while ((j & (-128)) != 0) {
                int i = this.e;
                this.e = i + 1;
                ZW.f(bArr, i, (byte) (((int) j) | 128));
                j >>>= 7;
            }
            int i2 = this.e;
            this.e = i2 + 1;
            ZW.f(bArr, i2, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i3 = this.e;
            this.e = i3 + 1;
            bArr[i3] = (byte) (((int) j) | 128);
            j >>>= 7;
        }
        int i4 = this.e;
        this.e = i4 + 1;
        bArr[i4] = (byte) j;
    }

    public final void K() {
        this.f.write(this.c, 0, this.e);
        this.e = 0;
    }

    public final void L(int i) {
        if (this.d - this.e < i) {
            K();
        }
    }

    public final void M(byte[] bArr, int i, int i2) {
        int i3 = this.e;
        int i4 = this.d;
        int i5 = i4 - i3;
        byte[] bArr2 = this.c;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.e += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.e = i4;
        K();
        if (i7 <= i4) {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.e = i7;
        } else {
            this.f.write(bArr, i6, i7);
        }
    }

    @Override // WV.AbstractC0598Xb
    public final void a(byte[] bArr, int i, int i2) {
        M(bArr, i, i2);
    }

    @Override // WV.AbstractC0575We
    public final void j(byte b) {
        if (this.e == this.d) {
            K();
        }
        int i = this.e;
        this.c[i] = b;
        this.e = i + 1;
    }

    @Override // WV.AbstractC0575We
    public final void k(int i, boolean z) {
        L(11);
        H(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.e;
        this.c[i2] = b;
        this.e = i2 + 1;
    }

    @Override // WV.AbstractC0575We
    public final void l(byte[] bArr, int i) {
        C(i);
        M(bArr, 0, i);
    }

    @Override // WV.AbstractC0575We
    public final void m(int i, C0716ac c0716ac) {
        A(i, 2);
        n(c0716ac);
    }

    @Override // WV.AbstractC0575We
    public final void n(C0716ac c0716ac) {
        C(c0716ac.size());
        c0716ac.h(this);
    }

    @Override // WV.AbstractC0575We
    public final void o(int i, int i2) {
        L(14);
        H(i, 5);
        F(i2);
    }

    @Override // WV.AbstractC0575We
    public final void p(int i) {
        L(4);
        F(i);
    }

    @Override // WV.AbstractC0575We
    public final void q(int i, long j) {
        L(18);
        H(i, 1);
        G(j);
    }

    @Override // WV.AbstractC0575We
    public final void r(long j) {
        L(8);
        G(j);
    }

    @Override // WV.AbstractC0575We
    public final void s(int i, int i2) {
        L(20);
        H(i, 0);
        if (i2 >= 0) {
            I(i2);
        } else {
            J(i2);
        }
    }

    @Override // WV.AbstractC0575We
    public final void t(int i) {
        if (i >= 0) {
            C(i);
        } else {
            E(i);
        }
    }

    @Override // WV.AbstractC0575We
    public final void u(int i, RC rc, InterfaceC1154hN interfaceC1154hN) {
        int i2;
        A(i, 2);
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) ((AbstractC1705q) rc);
        if (abstractC1823rr.k()) {
            i2 = interfaceC1154hN.e(abstractC1823rr);
            if (i2 < 0) {
                throw new IllegalStateException(AbstractC0657Zi.a(i2, "serialized size must be non-negative, was "));
            }
        } else {
            int i3 = abstractC1823rr.b & Integer.MAX_VALUE;
            if (i3 == Integer.MAX_VALUE) {
                i3 = interfaceC1154hN.e(abstractC1823rr);
                if (i3 >= 0) {
                    abstractC1823rr.b = (abstractC1823rr.b & Integer.MIN_VALUE) | (Integer.MAX_VALUE & i3);
                } else {
                    throw new IllegalStateException(AbstractC0657Zi.a(i3, "serialized size must be non-negative, was "));
                }
            }
            i2 = i3;
        }
        C(i2);
        interfaceC1154hN.f(rc, this.a);
    }

    @Override // WV.AbstractC0575We
    public final void v(RC rc) {
        int i;
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) rc;
        if (abstractC1823rr.k()) {
            i = abstractC1823rr.g(null);
            if (i < 0) {
                throw new IllegalStateException(AbstractC0657Zi.a(i, "serialized size must be non-negative, was "));
            }
        } else {
            int i2 = abstractC1823rr.b & Integer.MAX_VALUE;
            if (i2 == Integer.MAX_VALUE) {
                i2 = abstractC1823rr.g(null);
                if (i2 >= 0) {
                    abstractC1823rr.b = (abstractC1823rr.b & Integer.MIN_VALUE) | (i2 & Integer.MAX_VALUE);
                } else {
                    throw new IllegalStateException(AbstractC0657Zi.a(i2, "serialized size must be non-negative, was "));
                }
            }
            i = i2;
        }
        C(i);
        ((AbstractC1823rr) rc).n(this);
    }

    @Override // WV.AbstractC0575We
    public final void w(RC rc, int i) {
        A(1, 3);
        B(2, i);
        A(3, 2);
        v(rc);
        A(1, 4);
    }

    @Override // WV.AbstractC0575We
    public final void x(int i, C0716ac c0716ac) {
        A(1, 3);
        B(2, i);
        m(3, c0716ac);
        A(1, 4);
    }

    @Override // WV.AbstractC0575We
    public final void y(int i, String str) {
        A(i, 2);
        z(str);
    }

    @Override // WV.AbstractC0575We
    public final void z(String str) {
        try {
            int length = str.length() * 3;
            int g = AbstractC0575We.g(length);
            int i = g + length;
            int i2 = this.d;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int b = AbstractC2123wX.b(0, bArr, str, length);
                C(b);
                M(bArr, 0, b);
                return;
            }
            if (i > i2 - this.e) {
                K();
            }
            int g2 = AbstractC0575We.g(str.length());
            int i3 = this.e;
            byte[] bArr2 = this.c;
            try {
                try {
                    if (g2 == g) {
                        int i4 = i3 + g2;
                        this.e = i4;
                        int b2 = AbstractC2123wX.b(i4, bArr2, str, i2 - i4);
                        this.e = i3;
                        I((b2 - i3) - g2);
                        this.e = b2;
                    } else {
                        int c = AbstractC2123wX.c(str);
                        I(c);
                        this.e = AbstractC2123wX.b(this.e, bArr2, str, c);
                    }
                } catch (Utf8$UnpairedSurrogateException e) {
                    this.e = i3;
                    throw e;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (Utf8$UnpairedSurrogateException unused) {
            i(str);
        }
    }
}
