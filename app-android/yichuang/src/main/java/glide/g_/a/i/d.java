package glide.g_.a.i;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: GifHeaderParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public ByteBuffer b;

    /* renamed from: c, reason: collision with root package name */
    public c f1072c;
    public final byte[] a = new byte[256];

    /* renamed from: d, reason: collision with root package name */
    public int f1073d = 0;

    public void a() {
        this.b = null;
        this.f1072c = null;
    }

    public final boolean b() {
        return this.f1072c.b != 0;
    }

    @NonNull
    public c c() {
        if (this.b != null) {
            if (b()) {
                return this.f1072c;
            }
            k();
            if (!b()) {
                h();
                c cVar = this.f1072c;
                if (cVar.f1068c < 0) {
                    cVar.b = 1;
                }
            }
            return this.f1072c;
        }
        throw new IllegalStateException("You must call setData() before parseHeader()");
    }

    public final int d() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.f1072c.b = 1;
            return 0;
        }
    }

    public final void e() {
        this.f1072c.f1069d.a = n();
        this.f1072c.f1069d.b = n();
        this.f1072c.f1069d.f1064c = n();
        this.f1072c.f1069d.f1065d = n();
        int d2 = d();
        boolean z = (d2 & 128) != 0;
        int pow = (int) Math.pow(2.0d, (d2 & 7) + 1);
        b bVar = this.f1072c.f1069d;
        bVar.f1066e = (d2 & 64) != 0;
        if (z) {
            bVar.k = g(pow);
        } else {
            bVar.k = null;
        }
        this.f1072c.f1069d.j = this.b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f1072c;
        cVar.f1068c++;
        cVar.f1070e.add(cVar.f1069d);
    }

    public final void f() {
        int d2 = d();
        this.f1073d = d2;
        if (d2 <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.f1073d;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.b.get(this.a, i, i2);
                i += i2;
            } catch (Exception e2) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.f1073d, e2);
                }
                this.f1072c.b = 1;
                return;
            }
        }
    }

    @Nullable
    public final int[] g(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = i4 + 1;
                int i6 = i5 + 1;
                int i7 = i2 + 1;
                iArr[i2] = ((bArr[i3] & 255) << 16) | (-16777216) | ((bArr[i4] & 255) << 8) | (bArr[i5] & 255);
                i3 = i6;
                i2 = i7;
            }
        } catch (BufferUnderflowException e2) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e2);
            }
            this.f1072c.b = 1;
        }
        return iArr;
    }

    public final void h() {
        i(Integer.MAX_VALUE);
    }

    public final void i(int i) {
        boolean z = false;
        while (!z && !b() && this.f1072c.f1068c <= i) {
            int d2 = d();
            if (d2 == 33) {
                int d3 = d();
                if (d3 == 1) {
                    q();
                } else if (d3 == 249) {
                    this.f1072c.f1069d = new b();
                    j();
                } else if (d3 == 254) {
                    q();
                } else if (d3 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.a[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (d2 == 44) {
                c cVar = this.f1072c;
                if (cVar.f1069d == null) {
                    cVar.f1069d = new b();
                }
                e();
            } else if (d2 != 59) {
                this.f1072c.b = 1;
            } else {
                z = true;
            }
        }
    }

    public final void j() {
        d();
        int d2 = d();
        b bVar = this.f1072c.f1069d;
        int i = (d2 & 28) >> 2;
        bVar.g = i;
        if (i == 0) {
            bVar.g = 1;
        }
        bVar.f1067f = (d2 & 1) != 0;
        int n = n();
        if (n < 2) {
            n = 10;
        }
        b bVar2 = this.f1072c.f1069d;
        bVar2.i = n * 10;
        bVar2.h = d();
        d();
    }

    public final void k() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f1072c.b = 1;
            return;
        }
        l();
        if (!this.f1072c.h || b()) {
            return;
        }
        c cVar = this.f1072c;
        cVar.a = g(cVar.i);
        c cVar2 = this.f1072c;
        cVar2.l = cVar2.a[cVar2.j];
    }

    public final void l() {
        this.f1072c.f1071f = n();
        this.f1072c.g = n();
        int d2 = d();
        c cVar = this.f1072c;
        cVar.h = (d2 & 128) != 0;
        cVar.i = (int) Math.pow(2.0d, (d2 & 7) + 1);
        this.f1072c.j = d();
        this.f1072c.k = d();
    }

    public final void m() {
        do {
            f();
            byte[] bArr = this.a;
            if (bArr[0] == 1) {
                this.f1072c.m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f1073d <= 0) {
                return;
            }
        } while (!b());
    }

    public final int n() {
        return this.b.getShort();
    }

    public final void o() {
        this.b = null;
        Arrays.fill(this.a, (byte) 0);
        this.f1072c = new c();
        this.f1073d = 0;
    }

    public d p(@NonNull ByteBuffer byteBuffer) {
        o();
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.b = asReadOnlyBuffer;
        asReadOnlyBuffer.position(0);
        this.b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public final void q() {
        int d2;
        do {
            d2 = d();
            this.b.position(Math.min(this.b.position() + d2, this.b.limit()));
        } while (d2 > 0);
    }

    public final void r() {
        d();
        q();
    }
}
