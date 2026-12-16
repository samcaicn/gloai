package q.b.c;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import q.b.b.e;

/* compiled from: ConstrainableInputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a extends BufferedInputStream {
    public final boolean a;
    public final int b;
    public long c;
    public long d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f536f;

    public a(InputStream inputStream, int i2, int i3) {
        super(inputStream, i2);
        this.d = 0L;
        e.d(i3 >= 0);
        this.b = i3;
        this.e = i3;
        this.a = i3 != 0;
        this.c = System.nanoTime();
    }

    public static a K(InputStream inputStream, int i2, int i3) {
        if (inputStream instanceof a) {
            return (a) inputStream;
        }
        return new a(inputStream, i2, i3);
    }

    public final boolean a() {
        return this.d != 0 && System.nanoTime() - this.c > this.d;
    }

    public ByteBuffer c(int i2) {
        e.e(i2 >= 0, "maxSize must be 0 (unlimited) or larger");
        boolean z = i2 > 0;
        int i3 = 32768;
        if (z && i2 < 32768) {
            i3 = i2;
        }
        byte[] bArr = new byte[i3];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        while (true) {
            int read = read(bArr, 0, z ? Math.min(i2, i3) : i3);
            if (read == -1) {
                break;
            }
            if (z) {
                if (read >= i2) {
                    byteArrayOutputStream.write(bArr, 0, i2);
                    break;
                }
                i2 -= read;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    public a d(long j2, long j3) {
        this.c = j2;
        this.d = j3 * 1000000;
        return this;
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        int i4;
        if (this.f536f || (this.a && this.e <= 0)) {
            return -1;
        }
        if (Thread.interrupted()) {
            this.f536f = true;
            return -1;
        }
        if (!a()) {
            if (this.a && i3 > (i4 = this.e)) {
                i3 = i4;
            }
            try {
                int read = super.read(bArr, i2, i3);
                this.e -= read;
                return read;
            } catch (SocketTimeoutException unused) {
                return 0;
            }
        }
        throw new SocketTimeoutException("Read timeout");
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        super.reset();
        this.e = this.b - ((BufferedInputStream) this).markpos;
    }
}
