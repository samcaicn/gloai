package glide.g_.a.i;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import glide.g_.a.i.a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: StandardGifDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements a {
    public static final String u = "e";

    @ColorInt
    public int[] a;

    @ColorInt
    public final int[] b;

    /* renamed from: c, reason: collision with root package name */
    public final a.InterfaceC0044a f1074c;

    /* renamed from: d, reason: collision with root package name */
    public ByteBuffer f1075d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f1076e;

    /* renamed from: f, reason: collision with root package name */
    public short[] f1077f;
    public byte[] g;
    public byte[] h;
    public byte[] i;

    @ColorInt
    public int[] j;
    public int k;
    public c l;
    public Bitmap m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public int r;

    @Nullable
    public Boolean s;

    @NonNull
    public Bitmap.Config t;

    public e(@NonNull a.InterfaceC0044a interfaceC0044a, c cVar, ByteBuffer byteBuffer, int i) {
        this(interfaceC0044a);
        q(cVar, byteBuffer, i);
    }

    @Override // glide.g_.a.i.a
    @Nullable
    public synchronized Bitmap a() {
        if (this.l.f1068c <= 0 || this.k < 0) {
            String str = u;
            if (Log.isLoggable(str, 3)) {
                Log.d(str, "Unable to decode frame, frameCount=" + this.l.f1068c + ", framePointer=" + this.k);
            }
            this.o = 1;
        }
        int i = this.o;
        if (i != 1 && i != 2) {
            this.o = 0;
            if (this.f1076e == null) {
                this.f1076e = this.f1074c.e(255);
            }
            b bVar = this.l.f1070e.get(this.k);
            int i2 = this.k - 1;
            b bVar2 = i2 >= 0 ? this.l.f1070e.get(i2) : null;
            int[] iArr = bVar.k;
            if (iArr == null) {
                iArr = this.l.a;
            }
            this.a = iArr;
            if (iArr == null) {
                String str2 = u;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.k);
                }
                this.o = 1;
                return null;
            }
            if (bVar.f1067f) {
                System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                int[] iArr2 = this.b;
                this.a = iArr2;
                iArr2[bVar.h] = 0;
                if (bVar.g == 2 && this.k == 0) {
                    this.s = Boolean.TRUE;
                }
            }
            return r(bVar, bVar2);
        }
        String str3 = u;
        if (Log.isLoggable(str3, 3)) {
            Log.d(str3, "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // glide.g_.a.i.a
    public void b() {
        this.k = (this.k + 1) % this.l.f1068c;
    }

    @Override // glide.g_.a.i.a
    public int c() {
        return this.l.f1068c;
    }

    @Override // glide.g_.a.i.a
    public void clear() {
        this.l = null;
        byte[] bArr = this.i;
        if (bArr != null) {
            this.f1074c.d(bArr);
        }
        int[] iArr = this.j;
        if (iArr != null) {
            this.f1074c.f(iArr);
        }
        Bitmap bitmap = this.m;
        if (bitmap != null) {
            this.f1074c.c(bitmap);
        }
        this.m = null;
        this.f1075d = null;
        this.s = null;
        byte[] bArr2 = this.f1076e;
        if (bArr2 != null) {
            this.f1074c.d(bArr2);
        }
    }

    @Override // glide.g_.a.i.a
    public int d() {
        int i;
        if (this.l.f1068c <= 0 || (i = this.k) < 0) {
            return 0;
        }
        return m(i);
    }

    @Override // glide.g_.a.i.a
    public void e(@NonNull Bitmap.Config config) {
        if (config != Bitmap.Config.ARGB_8888 && config != Bitmap.Config.RGB_565) {
            throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
        }
        this.t = config;
    }

    @Override // glide.g_.a.i.a
    public void f() {
        this.k = -1;
    }

    @Override // glide.g_.a.i.a
    public int g() {
        return this.k;
    }

    @Override // glide.g_.a.i.a
    @NonNull
    public ByteBuffer getData() {
        return this.f1075d;
    }

    @Override // glide.g_.a.i.a
    public int h() {
        return this.f1075d.limit() + this.i.length + (this.j.length * 4);
    }

    @ColorInt
    public final int i(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.p + i; i9++) {
            byte[] bArr = this.i;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.a[bArr[i9] & 255];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.p + i11; i12++) {
            byte[] bArr2 = this.i;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.a[bArr2[i12] & 255];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    public final void j(b bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        Boolean bool = Boolean.TRUE;
        int[] iArr = this.j;
        int i5 = bVar.f1065d;
        int i6 = this.p;
        int i7 = i5 / i6;
        int i8 = bVar.b / i6;
        int i9 = bVar.f1064c / i6;
        int i10 = bVar.a / i6;
        boolean z = this.k == 0;
        int i11 = this.r;
        int i12 = this.q;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        Boolean bool2 = this.s;
        int i13 = 8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1;
        while (i15 < i7) {
            Boolean bool3 = bool2;
            if (bVar.f1066e) {
                if (i14 >= i7) {
                    int i17 = i14;
                    int i18 = i16 + 1;
                    if (i18 == 2) {
                        i16 = i18;
                        i14 = 4;
                    } else if (i18 == 3) {
                        i16 = i18;
                        i14 = 2;
                        i13 = 4;
                    } else if (i18 != 4) {
                        i16 = i18;
                        i14 = i17;
                    } else {
                        i16 = i18;
                        i14 = 1;
                        i13 = 2;
                    }
                }
                i = i14 + i13;
            } else {
                i = i14;
                i14 = i15;
            }
            int i19 = i14 + i8;
            boolean z2 = i6 == 1;
            if (i19 < i12) {
                int i20 = i19 * i11;
                int i21 = i20 + i10;
                int i22 = i21 + i9;
                int i23 = i20 + i11;
                if (i23 < i22) {
                    i22 = i23;
                }
                i2 = i7;
                int i24 = i15 * i6 * bVar.f1064c;
                if (z2) {
                    int i25 = i21;
                    while (i25 < i22) {
                        int i26 = i8;
                        int i27 = iArr2[bArr[i24] & 255];
                        if (i27 != 0) {
                            iArr[i25] = i27;
                        } else if (z && bool3 == null) {
                            bool3 = bool;
                        }
                        i24 += i6;
                        i25++;
                        i8 = i26;
                    }
                } else {
                    i4 = i8;
                    int i28 = ((i22 - i21) * i6) + i24;
                    int i29 = i21;
                    while (true) {
                        i3 = i9;
                        if (i29 < i22) {
                            int i30 = i(i24, i28, bVar.f1064c);
                            if (i30 != 0) {
                                iArr[i29] = i30;
                            } else if (z && bool3 == null) {
                                bool3 = bool;
                            }
                            i24 += i6;
                            i29++;
                            i9 = i3;
                        }
                    }
                    bool2 = bool3;
                    i15++;
                    i8 = i4;
                    i9 = i3;
                    i14 = i;
                    i7 = i2;
                }
            } else {
                i2 = i7;
            }
            i4 = i8;
            i3 = i9;
            bool2 = bool3;
            i15++;
            i8 = i4;
            i9 = i3;
            i14 = i;
            i7 = i2;
        }
        Boolean bool4 = bool2;
        if (this.s == null) {
            this.s = Boolean.valueOf(bool4 == null ? false : bool4.booleanValue());
        }
    }

    public final void k(b bVar) {
        b bVar2 = bVar;
        int[] iArr = this.j;
        int i = bVar2.f1065d;
        int i2 = bVar2.b;
        int i3 = bVar2.f1064c;
        int i4 = bVar2.a;
        boolean z = this.k == 0;
        int i5 = this.r;
        byte[] bArr = this.i;
        int[] iArr2 = this.a;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = bVar2.f1064c * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int i13 = i;
                int i14 = b2 & 255;
                if (i14 != b) {
                    int i15 = iArr2[i14];
                    if (i15 != 0) {
                        iArr[i12] = i15;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                i = i13;
            }
            i6++;
            bVar2 = bVar;
        }
        Boolean bool = this.s;
        this.s = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.s == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [short] */
    /* JADX WARN: Type inference failed for: r7v17 */
    public final void l(b bVar) {
        int i;
        int i2;
        short s;
        e eVar = this;
        if (bVar != null) {
            eVar.f1075d.position(bVar.j);
        }
        if (bVar == null) {
            c cVar = eVar.l;
            i = cVar.f1071f;
            i2 = cVar.g;
        } else {
            i = bVar.f1064c;
            i2 = bVar.f1065d;
        }
        int i3 = i * i2;
        byte[] bArr = eVar.i;
        if (bArr == null || bArr.length < i3) {
            eVar.i = eVar.f1074c.e(i3);
        }
        byte[] bArr2 = eVar.i;
        if (eVar.f1077f == null) {
            eVar.f1077f = new short[4096];
        }
        short[] sArr = eVar.f1077f;
        if (eVar.g == null) {
            eVar.g = new byte[4096];
        }
        byte[] bArr3 = eVar.g;
        if (eVar.h == null) {
            eVar.h = new byte[4097];
        }
        byte[] bArr4 = eVar.h;
        int p = p();
        int i4 = 1 << p;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = p + 1;
        int i8 = (1 << i7) - 1;
        int i9 = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            sArr[i10] = 0;
            bArr3[i10] = (byte) i10;
        }
        byte[] bArr5 = eVar.f1076e;
        int i11 = i7;
        int i12 = i6;
        int i13 = i8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        int i20 = 0;
        int i21 = 0;
        while (true) {
            if (i9 >= i3) {
                break;
            }
            if (i14 == 0) {
                i14 = o();
                if (i14 <= 0) {
                    eVar.o = 3;
                    break;
                }
                i15 = 0;
            }
            i17 += (bArr5[i15] & 255) << i16;
            i15++;
            i14--;
            int i22 = i16 + 8;
            int i23 = i12;
            int i24 = i11;
            int i25 = i19;
            int i26 = i7;
            int i27 = i20;
            while (true) {
                if (i22 < i24) {
                    i19 = i25;
                    i12 = i23;
                    i16 = i22;
                    eVar = this;
                    i20 = i27;
                    i7 = i26;
                    i11 = i24;
                    break;
                }
                int i28 = i6;
                int i29 = i17 & i13;
                i17 >>= i24;
                i22 -= i24;
                if (i29 == i4) {
                    i13 = i8;
                    i24 = i26;
                    i23 = i28;
                    i6 = i23;
                    i25 = -1;
                } else {
                    if (i29 == i5) {
                        i16 = i22;
                        i20 = i27;
                        i12 = i23;
                        i7 = i26;
                        i6 = i28;
                        i19 = i25;
                        i11 = i24;
                        eVar = this;
                        break;
                    }
                    if (i25 == -1) {
                        bArr2[i18] = bArr3[i29];
                        i18++;
                        i9++;
                        i25 = i29;
                        i27 = i25;
                        i6 = i28;
                        i22 = i22;
                    } else {
                        if (i29 >= i23) {
                            bArr4[i21] = (byte) i27;
                            i21++;
                            s = i25;
                        } else {
                            s = i29;
                        }
                        while (s >= i4) {
                            bArr4[i21] = bArr3[s];
                            i21++;
                            s = sArr[s];
                        }
                        i27 = bArr3[s] & 255;
                        byte b = (byte) i27;
                        bArr2[i18] = b;
                        while (true) {
                            i18++;
                            i9++;
                            if (i21 <= 0) {
                                break;
                            }
                            i21--;
                            bArr2[i18] = bArr4[i21];
                        }
                        byte[] bArr6 = bArr4;
                        if (i23 < 4096) {
                            sArr[i23] = (short) i25;
                            bArr3[i23] = b;
                            i23++;
                            if ((i23 & i13) == 0 && i23 < 4096) {
                                i24++;
                                i13 += i23;
                            }
                        }
                        i25 = i29;
                        i6 = i28;
                        i22 = i22;
                        bArr4 = bArr6;
                    }
                }
            }
        }
        Arrays.fill(bArr2, i18, i3, (byte) 0);
    }

    public int m(int i) {
        if (i >= 0) {
            c cVar = this.l;
            if (i < cVar.f1068c) {
                return cVar.f1070e.get(i).i;
            }
        }
        return -1;
    }

    public final Bitmap n() {
        Boolean bool = this.s;
        Bitmap a = this.f1074c.a(this.r, this.q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t);
        a.setHasAlpha(true);
        return a;
    }

    public final int o() {
        int p = p();
        if (p <= 0) {
            return p;
        }
        ByteBuffer byteBuffer = this.f1075d;
        byteBuffer.get(this.f1076e, 0, Math.min(p, byteBuffer.remaining()));
        return p;
    }

    public final int p() {
        return this.f1075d.get() & 255;
    }

    public synchronized void q(@NonNull c cVar, @NonNull ByteBuffer byteBuffer, int i) {
        if (i > 0) {
            int highestOneBit = Integer.highestOneBit(i);
            this.o = 0;
            this.l = cVar;
            this.k = -1;
            ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f1075d = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            this.f1075d.order(ByteOrder.LITTLE_ENDIAN);
            this.n = false;
            Iterator<b> it = cVar.f1070e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().g == 3) {
                    this.n = true;
                    break;
                }
            }
            this.p = highestOneBit;
            int i2 = cVar.f1071f;
            this.r = i2 / highestOneBit;
            int i3 = cVar.g;
            this.q = i3 / highestOneBit;
            this.i = this.f1074c.e(i2 * i3);
            this.j = this.f1074c.b(this.r * this.q);
        } else {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
        }
    }

    public final Bitmap r(b bVar, b bVar2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.j;
        int i3 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.m;
            if (bitmap2 != null) {
                this.f1074c.c(bitmap2);
            }
            this.m = null;
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && bVar2.g == 3 && this.m == null) {
            Arrays.fill(iArr, 0);
        }
        if (bVar2 != null && (i2 = bVar2.g) > 0) {
            if (i2 == 2) {
                if (!bVar.f1067f) {
                    c cVar = this.l;
                    int i4 = cVar.l;
                    if (bVar.k == null || cVar.j != bVar.h) {
                        i3 = i4;
                    }
                }
                int i5 = bVar2.f1065d;
                int i6 = this.p;
                int i7 = i5 / i6;
                int i8 = bVar2.b / i6;
                int i9 = bVar2.f1064c / i6;
                int i10 = bVar2.a / i6;
                int i11 = this.r;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.r;
                }
            } else if (i2 == 3 && (bitmap = this.m) != null) {
                int i16 = this.r;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.q);
            }
        }
        l(bVar);
        if (!bVar.f1066e && this.p == 1) {
            k(bVar);
        } else {
            j(bVar);
        }
        if (this.n && ((i = bVar.g) == 0 || i == 1)) {
            if (this.m == null) {
                this.m = n();
            }
            Bitmap bitmap3 = this.m;
            int i17 = this.r;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.q);
        }
        Bitmap n = n();
        int i18 = this.r;
        n.setPixels(iArr, 0, i18, 0, 0, i18, this.q);
        return n;
    }

    public e(@NonNull a.InterfaceC0044a interfaceC0044a) {
        this.b = new int[256];
        this.t = Bitmap.Config.ARGB_8888;
        this.f1074c = interfaceC0044a;
        this.l = new c();
    }
}
