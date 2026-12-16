package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Pe, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0393Pe extends AbstractC0471Se {
    public final byte[] d;
    public int e;
    public int f;
    public int g;
    public final int h;
    public int i;
    public int j = Integer.MAX_VALUE;

    public C0393Pe(byte[] bArr, int i, int i2, boolean z) {
        this.d = bArr;
        this.e = i2 + i;
        this.g = i;
        this.h = i;
    }

    @Override // WV.AbstractC0471Se
    public final String A() {
        int I = I();
        if (I > 0) {
            int i = this.e;
            int i2 = this.g;
            if (I <= i - i2) {
                String a = AbstractC2123wX.a.a(this.d, i2, I);
                this.g += I;
                return a;
            }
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
            this.i = 0;
            return 0;
        }
        int I = I();
        this.i = I;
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
                                M(4);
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
                M(I());
                return true;
            }
            M(8);
            return true;
        }
        int i4 = this.e - this.g;
        byte[] bArr = this.d;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.g;
                this.g = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.e();
        }
        while (i3 < 10) {
            int i6 = this.g;
            if (i6 != this.e) {
                this.g = i6 + 1;
                if (bArr[i6] < 0) {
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
        int i = this.g;
        if (this.e - i >= 4) {
            this.g = i + 4;
            byte[] bArr = this.d;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }
        throw InvalidProtocolBufferException.h();
    }

    public final long H() {
        int i = this.g;
        if (this.e - i >= 8) {
            this.g = i + 8;
            byte[] bArr = this.d;
            return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
        }
        throw InvalidProtocolBufferException.h();
    }

    public final int I() {
        int i;
        int i2 = this.g;
        int i3 = this.e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.g = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.g = i5;
                return i;
            }
        }
        return (int) K();
    }

    public final long J() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.g;
        int i2 = this.e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.d;
            byte b = bArr[i];
            if (b >= 0) {
                this.g = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (bArr[i8] << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (bArr[i4] << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (bArr[i8] << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (bArr[i4] << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (bArr[i8] << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.g = i4;
                return j;
            }
        }
        return K();
    }

    public final long K() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.g;
            if (i2 != this.e) {
                this.g = i2 + 1;
                j |= (r3 & Byte.MAX_VALUE) << i;
                if ((this.d[i2] & 128) == 0) {
                    return j;
                }
            } else {
                throw InvalidProtocolBufferException.h();
            }
        }
        throw InvalidProtocolBufferException.e();
    }

    public final void L() {
        int i = this.e + this.f;
        this.e = i;
        int i2 = i - this.h;
        int i3 = this.j;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.f = i4;
            this.e = i - i4;
            return;
        }
        this.f = 0;
    }

    public final void M(int i) {
        if (i >= 0) {
            int i2 = this.e;
            int i3 = this.g;
            if (i <= i2 - i3) {
                this.g = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.f();
        }
        throw InvalidProtocolBufferException.h();
    }

    @Override // WV.AbstractC0471Se
    public final void a(int i) {
        if (this.i == i) {
        } else {
            throw InvalidProtocolBufferException.a();
        }
    }

    @Override // WV.AbstractC0471Se
    public final int d() {
        return this.g - this.h;
    }

    @Override // WV.AbstractC0471Se
    public final boolean e() {
        if (this.g == this.e) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC0471Se
    public final void i(int i) {
        this.j = i;
        L();
    }

    @Override // WV.AbstractC0471Se
    public final int j(int i) {
        if (i >= 0) {
            int d = d() + i;
            if (d >= 0) {
                int i2 = this.j;
                if (d <= i2) {
                    this.j = d;
                    L();
                    return i2;
                }
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.g();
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
        if (I > 0) {
            int i = this.e;
            int i2 = this.g;
            if (I <= i - i2) {
                C0716ac d = C0716ac.d(this.d, i2, I);
                this.g += I;
                return d;
            }
        }
        if (I == 0) {
            return C0716ac.c;
        }
        byte[] t = t(I);
        C0716ac c0716ac = C0716ac.c;
        return new C0716ac(t);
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
        if (i > 0) {
            int i2 = this.e;
            int i3 = this.g;
            if (i <= i2 - i3) {
                int i4 = i + i3;
                this.g = i4;
                return Arrays.copyOfRange(this.d, i3, i4);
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
        if (I > 0) {
            int i = this.e;
            int i2 = this.g;
            if (I <= i - i2) {
                String str = new String(this.d, i2, I, AbstractC0152Fw.a);
                this.g += I;
                return str;
            }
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
