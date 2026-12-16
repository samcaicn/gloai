package f.g.a.h;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* compiled from: StrictLineReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements Closeable {
    public final InputStream a;
    public final Charset b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f1061c;

    /* renamed from: d, reason: collision with root package name */
    public int f1062d;

    /* renamed from: e, reason: collision with root package name */
    public int f1063e;

    /* compiled from: StrictLineReader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a extends ByteArrayOutputStream {
        public a(int i) {
            super(i);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i = ((ByteArrayOutputStream) this).count;
            if (i > 0 && ((ByteArrayOutputStream) this).buf[i - 1] == 13) {
                i--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i, b.this.b.name());
            } catch (UnsupportedEncodingException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    public String K() {
        int i;
        byte[] bArr;
        int i2;
        synchronized (this.a) {
            if (this.f1061c != null) {
                if (this.f1062d >= this.f1063e) {
                    c();
                }
                for (int i3 = this.f1062d; i3 != this.f1063e; i3++) {
                    byte[] bArr2 = this.f1061c;
                    if (bArr2[i3] == 10) {
                        if (i3 != this.f1062d) {
                            i2 = i3 - 1;
                            if (bArr2[i2] == 13) {
                                byte[] bArr3 = this.f1061c;
                                int i4 = this.f1062d;
                                String str = new String(bArr3, i4, i2 - i4, this.b.name());
                                this.f1062d = i3 + 1;
                                return str;
                            }
                        }
                        i2 = i3;
                        byte[] bArr32 = this.f1061c;
                        int i42 = this.f1062d;
                        String str2 = new String(bArr32, i42, i2 - i42, this.b.name());
                        this.f1062d = i3 + 1;
                        return str2;
                    }
                }
                a aVar = new a((this.f1063e - this.f1062d) + 80);
                loop1: while (true) {
                    byte[] bArr4 = this.f1061c;
                    int i5 = this.f1062d;
                    aVar.write(bArr4, i5, this.f1063e - i5);
                    this.f1063e = -1;
                    c();
                    i = this.f1062d;
                    while (i != this.f1063e) {
                        bArr = this.f1061c;
                        if (bArr[i] == 10) {
                            break loop1;
                        }
                        i++;
                    }
                }
                int i6 = this.f1062d;
                if (i != i6) {
                    aVar.write(bArr, i6, i - i6);
                }
                this.f1062d = i + 1;
                return aVar.toString();
            }
            throw new IOException("LineReader is closed");
        }
    }

    public final void c() {
        InputStream inputStream = this.a;
        byte[] bArr = this.f1061c;
        int read = inputStream.read(bArr, 0, bArr.length);
        if (read != -1) {
            this.f1062d = 0;
            this.f1063e = read;
            return;
        }
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.a) {
            if (this.f1061c != null) {
                this.f1061c = null;
                this.a.close();
            }
        }
    }

    public boolean d() {
        return this.f1063e == -1;
    }

    public b(InputStream inputStream, int i, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i >= 0) {
            if (charset.equals(c.a)) {
                this.a = inputStream;
                this.b = charset;
                this.f1061c = new byte[i];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw new IllegalArgumentException("capacity <= 0");
    }
}
