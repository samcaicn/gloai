package glide.g_.a.j.j;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.OutputStream;

/* compiled from: BufferedOutputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c extends OutputStream {

    @NonNull
    public final OutputStream a;
    public byte[] b;

    /* renamed from: c, reason: collision with root package name */
    public glide.g_.a.j.k.x.b f1082c;

    /* renamed from: d, reason: collision with root package name */
    public int f1083d;

    public c(@NonNull OutputStream outputStream, @NonNull glide.g_.a.j.k.x.b bVar) {
        this(outputStream, bVar, 65536);
    }

    public final void a() {
        int i = this.f1083d;
        if (i > 0) {
            this.a.write(this.b, 0, i);
            this.f1083d = 0;
        }
    }

    public final void c() {
        if (this.f1083d == this.b.length) {
            a();
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.a.close();
            d();
        } catch (Throwable th) {
            this.a.close();
            throw th;
        }
    }

    public final void d() {
        byte[] bArr = this.b;
        if (bArr != null) {
            this.f1082c.d(bArr);
            this.b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        a();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.b;
        int i2 = this.f1083d;
        this.f1083d = i2 + 1;
        bArr[i2] = (byte) i;
        c();
    }

    @VisibleForTesting
    public c(@NonNull OutputStream outputStream, glide.g_.a.j.k.x.b bVar, int i) {
        this.a = outputStream;
        this.f1082c = bVar;
        this.b = (byte[]) bVar.e(i, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f1083d;
            if (i6 == 0 && i4 >= this.b.length) {
                this.a.write(bArr, i5, i4);
                return;
            }
            int min = Math.min(i4, this.b.length - i6);
            System.arraycopy(bArr, i5, this.b, this.f1083d, min);
            this.f1083d += min;
            i3 += min;
            c();
        } while (i3 < i2);
    }
}
