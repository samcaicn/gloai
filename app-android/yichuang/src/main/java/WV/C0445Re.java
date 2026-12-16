package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.nio.ByteBuffer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Re, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0445Re extends AbstractC0471Se {
    public final ByteBuffer d;
    public final long e;
    public long f;
    public long g;
    public final long h;
    public int i;
    public int j;
    public int k = Integer.MAX_VALUE;

    public C0445Re(ByteBuffer byteBuffer, boolean z) {
        this.d = byteBuffer.duplicate();
        long i = ZW.c.i(ZW.g, byteBuffer);
        this.e = i;
        this.f = byteBuffer.limit() + i;
        long position = i + byteBuffer.position();
        this.g = position;
        this.h = position;
    }

    @Override // WV.AbstractC0471Se
    public final String A() {
        String b;
        int I = I();
        if (I > 0 && I <= M()) {
            int i = (int) (this.g - this.e);
            C2059vX c2059vX = AbstractC2123wX.a;
            c2059vX.getClass();
            ByteBuffer byteBuffer = this.d;
            if (byteBuffer.hasArray()) {
                b = c2059vX.a(byteBuffer.array(), byteBuffer.arrayOffset() + i, I);
            } else if (byteBuffer.isDirect()) {
                b = C2059vX.b(byteBuffer, i, I);
            } else {
                b = C2059vX.b(byteBuffer, i, I);
            }
            this.g += I;
            return b;
        }
        if (I == 0) {
            return "";
        }
        if (I <= 0) {
            throw InvalidProtocolBufferException.f();
        }
        throw InvalidProtocolBufferException.h();
    }

    @Override // WV.AbstractC0471Se
    public final int B() {
        if (e()) {
            this.j = 0;
            return 0;
        }
        int I = I();
        this.j = I;
        if ((I >>> 3) != 0) {
            return I;
        }
        throw InvalidProtocolBufferException.b();
    }

    @Override // WV.AbstractC0471Se
    public final int C() {
        return I();
    }

    @Override // WV.AbstractC0471Se
    public final long D() {
        return J();
    }

    @Override // WV.AbstractC0471Se
    public final boolean E(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                N(4);
                                return true;
                            }
                            throw InvalidProtocolBufferException.d();
                        }
                        if (this.b == 0) {
                            a(0);
                        }
                        return false;
                    }
                    F();
                    a(((i >>> 3) << 3) | 4);
                    return true;
                }
                N(I());
                return true;
            }
            N(8);
            return true;
        }
        if (M() >= 10) {
            while (i3 < 10) {
                long j = this.g;
                this.g = j + 1;
                if (ZW.c.e(j) < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.e();
        }
        while (i3 < 10) {
            long j2 = this.g;
            if (j2 != this.f) {
                this.g = j2 + 1;
                if (ZW.c.e(j2) < 0) {
                    i3++;
                }
            } else {
                throw InvalidProtocolBufferException.h();
            }
        }
        throw InvalidProtocolBufferException.e();
        return true;
    }

    public final int G() {
        long j = this.g;
        if (this.f - j >= 4) {
            this.g = 4 + j;
            YW yw = ZW.c;
            return ((yw.e(j + 3) & 255) << 24) | (yw.e(j) & 255) | ((yw.e(1 + j) & 255) << 8) | ((yw.e(2 + j) & 255) << 16);
        }
        throw InvalidProtocolBufferException.h();
    }

    public final long H() {
        long j = this.g;
        if (this.f - j >= 8) {
            this.g = 8 + j;
            YW yw = ZW.c;
            return ((yw.e(j + 7) & 255) << 56) | (yw.e(j) & 255) | ((yw.e(1 + j) & 255) << 8) | ((yw.e(2 + j) & 255) << 16) | ((yw.e(3 + j) & 255) << 24) | ((yw.e(4 + j) & 255) << 32) | ((yw.e(5 + j) & 255) << 40) | ((yw.e(6 + j) & 255) << 48);
        }
        throw InvalidProtocolBufferException.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.e(r8) < 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int I() {
        /*
            r12 = this;
            long r0 = r12.g
            long r2 = r12.f
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L93
        La:
            r2 = 1
            long r2 = r2 + r0
            WV.YW r4 = WV.ZW.c
            byte r5 = r4.e(r0)
            if (r5 < 0) goto L18
            r12.g = r2
            return r5
        L18:
            long r6 = r12.f
            long r6 = r6 - r2
            r8 = 9
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            goto L93
        L23:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.e(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L33
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La0
        L33:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L43
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L41:
            r6 = r10
            goto La0
        L43:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L55
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto La0
        L55:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L9e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            long r8 = r8 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.e(r8)
            if (r0 >= 0) goto L99
        L93:
            long r0 = r12.K()
            int r12 = (int) r0
            return r12
        L99:
            r0 = r2
            goto La0
        L9b:
            r0 = r2
            r6 = r8
            goto La0
        L9e:
            r0 = r2
            goto L41
        La0:
            r12.g = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0445Re.I():int");
    }

    public final long J() {
        long j;
        long j2;
        long j3;
        int i;
        long j4 = this.g;
        if (this.f != j4) {
            long j5 = 1 + j4;
            YW yw = ZW.c;
            byte e = yw.e(j4);
            if (e >= 0) {
                this.g = j5;
                return e;
            }
            if (this.f - j5 >= 9) {
                long j6 = 2 + j4;
                int e2 = (yw.e(j5) << 7) ^ e;
                if (e2 < 0) {
                    i = e2 ^ (-128);
                } else {
                    long j7 = 3 + j4;
                    int e3 = e2 ^ (yw.e(j6) << 14);
                    if (e3 >= 0) {
                        j = e3 ^ 16256;
                    } else {
                        j6 = j4 + 4;
                        int e4 = e3 ^ (yw.e(j7) << 21);
                        if (e4 < 0) {
                            i = (-2080896) ^ e4;
                        } else {
                            j7 = 5 + j4;
                            long e5 = e4 ^ (yw.e(j6) << 28);
                            if (e5 >= 0) {
                                j3 = 266354560;
                            } else {
                                long j8 = 6 + j4;
                                long e6 = e5 ^ (yw.e(j7) << 35);
                                if (e6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j7 = 7 + j4;
                                    e5 = e6 ^ (yw.e(j8) << 42);
                                    if (e5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j8 = 8 + j4;
                                        e6 = e5 ^ (yw.e(j7) << 49);
                                        if (e6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            long j9 = j4 + 9;
                                            long e7 = (e6 ^ (yw.e(j8) << 56)) ^ 71499008037633920L;
                                            if (e7 < 0) {
                                                long j10 = j4 + 10;
                                                if (yw.e(j9) >= 0) {
                                                    j6 = j10;
                                                    j = e7;
                                                }
                                            } else {
                                                j = e7;
                                                j6 = j9;
                                            }
                                            this.g = j6;
                                            return j;
                                        }
                                    }
                                }
                                j = j2 ^ e6;
                                j6 = j8;
                                this.g = j6;
                                return j;
                            }
                            j = j3 ^ e5;
                        }
                    }
                    j6 = j7;
                    this.g = j6;
                    return j;
                }
                j = i;
                this.g = j6;
                return j;
            }
        }
        return K();
    }

    public final long K() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            long j2 = this.g;
            if (j2 != this.f) {
                this.g = 1 + j2;
                j |= (r3 & Byte.MAX_VALUE) << i;
                if ((ZW.c.e(j2) & 128) == 0) {
                    return j;
                }
            } else {
                throw InvalidProtocolBufferException.h();
            }
        }
        throw InvalidProtocolBufferException.e();
    }

    public final void L() {
        long j = this.f + this.i;
        this.f = j;
        int i = (int) (j - this.h);
        int i2 = this.k;
        if (i > i2) {
            int i3 = i - i2;
            this.i = i3;
            this.f = j - i3;
            return;
        }
        this.i = 0;
    }

    public final int M() {
        return (int) (this.f - this.g);
    }

    public final void N(int i) {
        if (i >= 0 && i <= M()) {
            this.g += i;
        } else {
            if (i < 0) {
                throw InvalidProtocolBufferException.f();
            }
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // WV.AbstractC0471Se
    public final void a(int i) {
        if (this.j == i) {
        } else {
            throw InvalidProtocolBufferException.a();
        }
    }

    @Override // WV.AbstractC0471Se
    public final int d() {
        return (int) (this.g - this.h);
    }

    @Override // WV.AbstractC0471Se
    public final boolean e() {
        if (this.g == this.f) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC0471Se
    public final void i(int i) {
        this.k = i;
        L();
    }

    @Override // WV.AbstractC0471Se
    public final int j(int i) {
        if (i >= 0) {
            int d = d() + i;
            int i2 = this.k;
            if (d <= i2) {
                this.k = d;
                L();
                return i2;
            }
            throw InvalidProtocolBufferException.h();
        }
        throw InvalidProtocolBufferException.f();
    }

    @Override // WV.AbstractC0471Se
    public final boolean k() {
        if (J() != 0) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC0471Se
    public final C0716ac l() {
        int I = I();
        if (I > 0 && I <= M()) {
            byte[] bArr = new byte[I];
            long j = I;
            ZW.c.c(this.g, bArr, 0L, j);
            this.g += j;
            C0716ac c0716ac = C0716ac.c;
            return new C0716ac(bArr);
        }
        if (I == 0) {
            return C0716ac.c;
        }
        if (I < 0) {
            throw InvalidProtocolBufferException.f();
        }
        throw InvalidProtocolBufferException.h();
    }

    @Override // WV.AbstractC0471Se
    public final double m() {
        return Double.longBitsToDouble(H());
    }

    @Override // WV.AbstractC0471Se
    public final int n() {
        return I();
    }

    @Override // WV.AbstractC0471Se
    public final int o() {
        return G();
    }

    @Override // WV.AbstractC0471Se
    public final long p() {
        return H();
    }

    @Override // WV.AbstractC0471Se
    public final float q() {
        return Float.intBitsToFloat(G());
    }

    @Override // WV.AbstractC0471Se
    public final int r() {
        return I();
    }

    @Override // WV.AbstractC0471Se
    public final long s() {
        return J();
    }

    @Override // WV.AbstractC0471Se
    public final byte[] t(int i) {
        if (i >= 0 && i <= M()) {
            byte[] bArr = new byte[i];
            long j = this.g;
            long j2 = i;
            long j3 = j + j2;
            ByteBuffer byteBuffer = this.d;
            int position = byteBuffer.position();
            int limit = byteBuffer.limit();
            long j4 = this.e;
            try {
                try {
                    byteBuffer.position((int) (j - j4));
                    byteBuffer.limit((int) (j3 - j4));
                    ByteBuffer slice = byteBuffer.slice();
                    byteBuffer.position(position);
                    byteBuffer.limit(limit);
                    slice.get(bArr);
                    this.g += j2;
                    return bArr;
                } catch (IllegalArgumentException e) {
                    InvalidProtocolBufferException h = InvalidProtocolBufferException.h();
                    h.initCause(e);
                    throw h;
                }
            } catch (Throwable th) {
                byteBuffer.position(position);
                byteBuffer.limit(limit);
                throw th;
            }
        }
        if (i <= 0) {
            if (i == 0) {
                return AbstractC0152Fw.b;
            }
            throw InvalidProtocolBufferException.f();
        }
        throw InvalidProtocolBufferException.h();
    }

    @Override // WV.AbstractC0471Se
    public final int v() {
        return G();
    }

    @Override // WV.AbstractC0471Se
    public final long w() {
        return H();
    }

    @Override // WV.AbstractC0471Se
    public final int x() {
        return AbstractC0471Se.b(I());
    }

    @Override // WV.AbstractC0471Se
    public final long y() {
        return AbstractC0471Se.c(J());
    }

    @Override // WV.AbstractC0471Se
    public final String z() {
        int I = I();
        if (I > 0 && I <= M()) {
            byte[] bArr = new byte[I];
            long j = I;
            ZW.c.c(this.g, bArr, 0L, j);
            String str = new String(bArr, AbstractC0152Fw.a);
            this.g += j;
            return str;
        }
        if (I == 0) {
            return "";
        }
        if (I < 0) {
            throw InvalidProtocolBufferException.f();
        }
        throw InvalidProtocolBufferException.h();
    }
}
