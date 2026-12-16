package n.a.a.c;

import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: PartInputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f extends a {
    public RandomAccessFile a;
    public long c;
    public n.a.a.f.c d;
    public n.a.a.b.c e;

    /* renamed from: i, reason: collision with root package name */
    public boolean f160i;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f157f = new byte[1];

    /* renamed from: g, reason: collision with root package name */
    public byte[] f158g = new byte[16];

    /* renamed from: h, reason: collision with root package name */
    public int f159h = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f161j = -1;
    public long b = 0;

    public f(RandomAccessFile randomAccessFile, long j2, long j3, n.a.a.f.c cVar) {
        this.f160i = false;
        this.a = randomAccessFile;
        this.d = cVar;
        this.e = cVar.i();
        this.c = j3;
        this.f160i = cVar.j().w() && cVar.j().g() == 99;
    }

    @Override // n.a.a.c.a
    public n.a.a.f.c a() {
        return this.d;
    }

    @Override // n.a.a.c.a, java.io.InputStream
    public int available() {
        long j2 = this.c - this.b;
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) j2;
    }

    public final void c() {
        n.a.a.b.c cVar;
        if (this.f160i && (cVar = this.e) != null && (cVar instanceof n.a.a.b.a) && ((n.a.a.b.a) cVar).f() == null) {
            byte[] bArr = new byte[10];
            int read = this.a.read(bArr);
            if (read != 10) {
                if (this.d.p().j()) {
                    this.a.close();
                    RandomAccessFile s2 = this.d.s();
                    this.a = s2;
                    s2.read(bArr, read, 10 - read);
                } else {
                    throw new IOException("Error occured while reading stored AES authentication bytes");
                }
            }
            ((n.a.a.b.a) this.d.i()).h(bArr);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // n.a.a.c.a, java.io.InputStream
    public int read() {
        if (this.b >= this.c) {
            return -1;
        }
        if (this.f160i) {
            int i2 = this.f159h;
            if (i2 == 0 || i2 == 16) {
                if (read(this.f158g) == -1) {
                    return -1;
                }
                this.f159h = 0;
            }
            byte[] bArr = this.f158g;
            int i3 = this.f159h;
            this.f159h = i3 + 1;
            return bArr[i3] & 255;
        }
        if (read(this.f157f, 0, 1) == -1) {
            return -1;
        }
        return this.f157f[0] & 255;
    }

    @Override // java.io.InputStream
    public long skip(long j2) {
        if (j2 >= 0) {
            long j3 = this.c;
            long j4 = this.b;
            if (j2 > j3 - j4) {
                j2 = j3 - j4;
            }
            this.b = j4 + j2;
            return j2;
        }
        throw new IllegalArgumentException();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        int i4;
        long j2 = i3;
        long j3 = this.c;
        long j4 = this.b;
        if (j2 > j3 - j4 && (i3 = (int) (j3 - j4)) == 0) {
            c();
            return -1;
        }
        if ((this.d.i() instanceof n.a.a.b.a) && this.b + i3 < this.c && (i4 = i3 % 16) != 0) {
            i3 -= i4;
        }
        synchronized (this.a) {
            int read = this.a.read(bArr, i2, i3);
            this.f161j = read;
            if (read < i3 && this.d.p().j()) {
                this.a.close();
                RandomAccessFile s2 = this.d.s();
                this.a = s2;
                if (this.f161j < 0) {
                    this.f161j = 0;
                }
                int i5 = this.f161j;
                int read2 = s2.read(bArr, i5, i3 - i5);
                if (read2 > 0) {
                    this.f161j += read2;
                }
            }
        }
        int i6 = this.f161j;
        if (i6 > 0) {
            n.a.a.b.c cVar = this.e;
            if (cVar != null) {
                try {
                    cVar.a(bArr, i2, i6);
                } catch (ZipException e) {
                    throw new IOException(e.getMessage());
                }
            }
            this.b += this.f161j;
        }
        if (this.b >= this.c) {
            c();
        }
        return this.f161j;
    }
}
