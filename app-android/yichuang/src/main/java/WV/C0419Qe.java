package WV;

import com.google.protobuf.InvalidProtocolBufferException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qe, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0419Qe extends AbstractC0471Se {
    public final InputStream d;
    public final byte[] e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k = Integer.MAX_VALUE;

    public C0419Qe(InputStream inputStream) {
        AbstractC0152Fw.a(inputStream, "input");
        this.d = inputStream;
        this.e = new byte[4096];
        this.f = 0;
        this.h = 0;
        this.j = 0;
    }

    @Override // WV.AbstractC0471Se
    public final String A() {
        int L = L();
        int i = this.h;
        int i2 = this.f;
        int i3 = i2 - i;
        byte[] bArr = this.e;
        if (L <= i3 && L > 0) {
            this.h = i + L;
        } else {
            if (L == 0) {
                return "";
            }
            if (L >= 0) {
                i = 0;
                if (L <= i2) {
                    P(L);
                    this.h = L;
                } else {
                    bArr = G(L);
                }
            } else {
                throw InvalidProtocolBufferException.f();
            }
        }
        return AbstractC2123wX.a.a(bArr, i, L);
    }

    @Override // WV.AbstractC0471Se
    public final int B() {
        if (e()) {
            this.i = 0;
            return 0;
        }
        int L = L();
        this.i = L;
        if ((L >>> 3) != 0) {
            return L;
        }
        throw InvalidProtocolBufferException.b();
    }

    @Override // WV.AbstractC0471Se
    public final int C() {
        return L();
    }

    @Override // WV.AbstractC0471Se
    public final long D() {
        return M();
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
                                Q(4);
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
                Q(L());
                return true;
            }
            Q(8);
            return true;
        }
        int i4 = this.f - this.h;
        byte[] bArr = this.e;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.h;
                this.h = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.e();
        }
        while (i3 < 10) {
            if (this.h == this.f) {
                P(1);
            }
            int i6 = this.h;
            this.h = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.e();
        return true;
    }

    public final byte[] G(int i) {
        byte[] H = H(i);
        if (H != null) {
            return H;
        }
        int i2 = this.h;
        int i3 = this.f;
        int i4 = i3 - i2;
        this.j += i3;
        this.h = 0;
        this.f = 0;
        ArrayList I = I(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, i4);
        int size = I.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = I.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] H(int i) {
        if (i == 0) {
            return AbstractC0152Fw.b;
        }
        if (i >= 0) {
            int i2 = this.j;
            int i3 = this.h;
            int i4 = i2 + i3 + i;
            if (i4 - Integer.MAX_VALUE <= 0) {
                int i5 = this.k;
                if (i4 <= i5) {
                    int i6 = this.f - i3;
                    int i7 = i - i6;
                    InputStream inputStream = this.d;
                    if (i7 >= 4096) {
                        try {
                            if (i7 > inputStream.available()) {
                                return null;
                            }
                        } catch (InvalidProtocolBufferException e) {
                            e.a = true;
                            throw e;
                        }
                    }
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.e, this.h, bArr, 0, i6);
                    this.j += this.f;
                    this.h = 0;
                    this.f = 0;
                    while (i6 < i) {
                        try {
                            int read = inputStream.read(bArr, i6, i - i6);
                            if (read != -1) {
                                this.j += read;
                                i6 += read;
                            } else {
                                throw InvalidProtocolBufferException.h();
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            e2.a = true;
                            throw e2;
                        }
                    }
                    return bArr;
                }
                Q((i5 - i2) - i3);
                throw InvalidProtocolBufferException.h();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw InvalidProtocolBufferException.f();
    }

    public final ArrayList I(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.d.read(bArr, i2, min - i2);
                if (read != -1) {
                    this.j += read;
                    i2 += read;
                } else {
                    throw InvalidProtocolBufferException.h();
                }
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int J() {
        int i = this.h;
        if (this.f - i < 4) {
            P(4);
            i = this.h;
        }
        this.h = i + 4;
        byte[] bArr = this.e;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long K() {
        int i = this.h;
        if (this.f - i < 8) {
            P(8);
            i = this.h;
        }
        this.h = i + 8;
        byte[] bArr = this.e;
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public final int L() {
        int i;
        int i2 = this.h;
        int i3 = this.f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.h = i4;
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
                this.h = i5;
                return i;
            }
        }
        return (int) N();
    }

    public final long M() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.h;
        int i2 = this.f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.e;
            byte b = bArr[i];
            if (b >= 0) {
                this.h = i3;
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
                this.h = i4;
                return j;
            }
        }
        return N();
    }

    public final long N() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.h == this.f) {
                P(1);
            }
            int i2 = this.h;
            this.h = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.e[i2] & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.e();
    }

    public final void O() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = this.j + i;
        int i3 = this.k;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.g = i4;
            this.f = i - i4;
            return;
        }
        this.g = 0;
    }

    public final void P(int i) {
        if (!R(i)) {
            if (i > (Integer.MAX_VALUE - this.j) - this.h) {
                throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw InvalidProtocolBufferException.h();
        }
    }

    public final void Q(int i) {
        int i2 = this.f;
        int i3 = this.h;
        if (i <= i2 - i3 && i >= 0) {
            this.h = i3 + i;
            return;
        }
        InputStream inputStream = this.d;
        if (i >= 0) {
            int i4 = this.j;
            int i5 = i4 + i3;
            int i6 = i5 + i;
            int i7 = this.k;
            if (i6 <= i7) {
                this.j = i5;
                int i8 = i2 - i3;
                this.f = 0;
                this.h = 0;
                while (i8 < i) {
                    long j = i - i8;
                    try {
                        try {
                            long skip = inputStream.skip(j);
                            if (skip >= 0 && skip <= j) {
                                if (skip == 0) {
                                    break;
                                } else {
                                    i8 += (int) skip;
                                }
                            } else {
                                throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            }
                        } catch (InvalidProtocolBufferException e) {
                            e.a = true;
                            throw e;
                        }
                    } catch (Throwable th) {
                        this.j += i8;
                        O();
                        throw th;
                    }
                }
                this.j += i8;
                O();
                if (i8 < i) {
                    int i9 = this.f;
                    int i10 = i9 - this.h;
                    this.h = i9;
                    P(1);
                    while (true) {
                        int i11 = i - i10;
                        int i12 = this.f;
                        if (i11 > i12) {
                            i10 += i12;
                            this.h = i12;
                            P(1);
                        } else {
                            this.h = i11;
                            return;
                        }
                    }
                }
            } else {
                Q((i7 - i4) - i3);
                throw InvalidProtocolBufferException.h();
            }
        } else {
            throw InvalidProtocolBufferException.f();
        }
    }

    public final boolean R(int i) {
        int i2 = this.h;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 > i4) {
            int i5 = this.j;
            if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.k) {
                byte[] bArr = this.e;
                if (i2 > 0) {
                    if (i4 > i2) {
                        System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                    }
                    this.j += i2;
                    this.f -= i2;
                    this.h = 0;
                }
                int i6 = this.f;
                int min = Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.j) - i6);
                InputStream inputStream = this.d;
                try {
                    int read = inputStream.read(bArr, i6, min);
                    if (read != 0 && read >= -1 && read <= bArr.length) {
                        if (read > 0) {
                            this.f += read;
                            O();
                            if (this.f >= i) {
                                return true;
                            }
                            return R(i);
                        }
                    } else {
                        throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.a = true;
                    throw e;
                }
            }
            return false;
        }
        throw new IllegalStateException(S2.b("refillBuffer() called when ", i, " bytes were already available in buffer"));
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
        return this.j + this.h;
    }

    @Override // WV.AbstractC0471Se
    public final boolean e() {
        if (this.h == this.f && !R(1)) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC0471Se
    public final void i(int i) {
        this.k = i;
        O();
    }

    @Override // WV.AbstractC0471Se
    public final int j(int i) {
        if (i >= 0) {
            int i2 = this.j + this.h + i;
            if (i2 >= 0) {
                int i3 = this.k;
                if (i2 <= i3) {
                    this.k = i2;
                    O();
                    return i3;
                }
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.g();
        }
        throw InvalidProtocolBufferException.f();
    }

    @Override // WV.AbstractC0471Se
    public final boolean k() {
        if (M() != 0) {
            return true;
        }
        return false;
    }

    @Override // WV.AbstractC0471Se
    public final C0716ac l() {
        int L = L();
        int i = this.f;
        int i2 = this.h;
        int i3 = i - i2;
        byte[] bArr = this.e;
        if (L <= i3 && L > 0) {
            C0716ac d = C0716ac.d(bArr, i2, L);
            this.h += L;
            return d;
        }
        if (L == 0) {
            return C0716ac.c;
        }
        if (L >= 0) {
            byte[] H = H(L);
            if (H != null) {
                return C0716ac.d(H, 0, H.length);
            }
            int i4 = this.h;
            int i5 = this.f;
            int i6 = i5 - i4;
            this.j += i5;
            this.h = 0;
            this.f = 0;
            ArrayList I = I(L - i6);
            byte[] bArr2 = new byte[L];
            System.arraycopy(bArr, i4, bArr2, 0, i6);
            int size = I.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = I.get(i7);
                i7++;
                byte[] bArr3 = (byte[]) obj;
                System.arraycopy(bArr3, 0, bArr2, i6, bArr3.length);
                i6 += bArr3.length;
            }
            C0716ac c0716ac = C0716ac.c;
            return new C0716ac(bArr2);
        }
        throw InvalidProtocolBufferException.f();
    }

    @Override // WV.AbstractC0471Se
    public final double m() {
        return Double.longBitsToDouble(K());
    }

    @Override // WV.AbstractC0471Se
    public final int n() {
        return L();
    }

    @Override // WV.AbstractC0471Se
    public final int o() {
        return J();
    }

    @Override // WV.AbstractC0471Se
    public final long p() {
        return K();
    }

    @Override // WV.AbstractC0471Se
    public final float q() {
        return Float.intBitsToFloat(J());
    }

    @Override // WV.AbstractC0471Se
    public final int r() {
        return L();
    }

    @Override // WV.AbstractC0471Se
    public final long s() {
        return M();
    }

    @Override // WV.AbstractC0471Se
    public final byte[] t(int i) {
        int i2 = this.h;
        if (i <= this.f - i2 && i > 0) {
            int i3 = i + i2;
            this.h = i3;
            return Arrays.copyOfRange(this.e, i2, i3);
        }
        return G(i);
    }

    @Override // WV.AbstractC0471Se
    public final int v() {
        return J();
    }

    @Override // WV.AbstractC0471Se
    public final long w() {
        return K();
    }

    @Override // WV.AbstractC0471Se
    public final int x() {
        return AbstractC0471Se.b(L());
    }

    @Override // WV.AbstractC0471Se
    public final long y() {
        return AbstractC0471Se.c(M());
    }

    @Override // WV.AbstractC0471Se
    public final String z() {
        int L = L();
        byte[] bArr = this.e;
        if (L > 0) {
            int i = this.f;
            int i2 = this.h;
            if (L <= i - i2) {
                String str = new String(bArr, i2, L, AbstractC0152Fw.a);
                this.h += L;
                return str;
            }
        }
        if (L == 0) {
            return "";
        }
        if (L >= 0) {
            if (L <= this.f) {
                P(L);
                String str2 = new String(bArr, this.h, L, AbstractC0152Fw.a);
                this.h += L;
                return str2;
            }
            return new String(G(L), AbstractC0152Fw.a);
        }
        throw InvalidProtocolBufferException.f();
    }
}
