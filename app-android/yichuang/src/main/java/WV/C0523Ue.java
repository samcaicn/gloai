package WV;

import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import com.google.protobuf.Utf8$UnpairedSurrogateException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ue, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0523Ue extends AbstractC0575We {
    public final byte[] c;
    public final int d;
    public int e;

    public C0523Ue(byte[] bArr, int i) {
        if (((bArr.length - i) | i) >= 0) {
            this.c = bArr;
            this.e = 0;
            this.d = i;
            return;
        }
        throw new IllegalArgumentException(S2.a(bArr.length, "Array range is invalid. Buffer.length=", i, ", offset=0, length="));
    }

    @Override // WV.AbstractC0575We
    public final void A(int i, int i2) {
        C((i << 3) | i2);
    }

    @Override // WV.AbstractC0575We
    public final void B(int i, int i2) {
        A(i, 0);
        C(i2);
    }

    @Override // WV.AbstractC0575We
    public final void C(int i) {
        int i2;
        int i3 = this.e;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.c;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.e = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new CodedOutputStream$OutOfSpaceException(i2, this.d, 1, e);
                }
            }
            throw new CodedOutputStream$OutOfSpaceException(i2, this.d, 1, e);
        }
    }

    @Override // WV.AbstractC0575We
    public final void D(int i, long j) {
        A(i, 0);
        E(j);
    }

    @Override // WV.AbstractC0575We
    public final void E(long j) {
        int i;
        int i2 = this.e;
        byte[] bArr = this.c;
        if (AbstractC0575We.b && F() >= 10) {
            while ((j & (-128)) != 0) {
                ZW.f(bArr, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            ZW.f(bArr, i2, (byte) j);
        } else {
            while ((j & (-128)) != 0) {
                i = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i2 = i;
                } catch (IndexOutOfBoundsException e) {
                    throw new CodedOutputStream$OutOfSpaceException(i, this.d, 1, e);
                }
            }
            i = i2 + 1;
            bArr[i2] = (byte) j;
        }
        this.e = i;
    }

    public final int F() {
        return this.d - this.e;
    }

    public final void G(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.c, this.e, i2);
            this.e += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(this.e, this.d, i2, e);
        }
    }

    @Override // WV.AbstractC0598Xb
    public final void a(byte[] bArr, int i, int i2) {
        G(bArr, i, i2);
    }

    @Override // WV.AbstractC0575We
    public final void j(byte b) {
        int i = this.e;
        try {
            int i2 = i + 1;
            try {
                this.c[i] = b;
                this.e = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new CodedOutputStream$OutOfSpaceException(i, this.d, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // WV.AbstractC0575We
    public final void k(int i, boolean z) {
        A(i, 0);
        j(z ? (byte) 1 : (byte) 0);
    }

    @Override // WV.AbstractC0575We
    public final void l(byte[] bArr, int i) {
        C(i);
        G(bArr, 0, i);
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
        A(i, 5);
        p(i2);
    }

    @Override // WV.AbstractC0575We
    public final void p(int i) {
        int i2 = this.e;
        try {
            byte[] bArr = this.c;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.e = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(i2, this.d, 4, e);
        }
    }

    @Override // WV.AbstractC0575We
    public final void q(int i, long j) {
        A(i, 1);
        r(j);
    }

    @Override // WV.AbstractC0575We
    public final void r(long j) {
        int i = this.e;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(i, this.d, 8, e);
        }
    }

    @Override // WV.AbstractC0575We
    public final void s(int i, int i2) {
        A(i, 0);
        t(i2);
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
        int i = this.e;
        try {
            int g = AbstractC0575We.g(str.length() * 3);
            int g2 = AbstractC0575We.g(str.length());
            byte[] bArr = this.c;
            if (g2 == g) {
                int i2 = i + g2;
                this.e = i2;
                int b = AbstractC2123wX.b(i2, bArr, str, F());
                this.e = i;
                C((b - i) - g2);
                this.e = b;
                return;
            }
            C(AbstractC2123wX.c(str));
            this.e = AbstractC2123wX.b(this.e, bArr, str, F());
        } catch (Utf8$UnpairedSurrogateException unused) {
            this.e = i;
            i(str);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(e);
        }
    }
}
