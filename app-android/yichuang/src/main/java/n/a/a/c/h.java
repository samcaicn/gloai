package n.a.a.c;

import java.io.IOException;
import java.io.InputStream;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: ZipInputStream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class h extends InputStream {
    public a a;

    public h(a aVar) {
        this.a = aVar;
    }

    public void a(boolean z) {
        try {
            this.a.close();
            if (z || this.a.a() == null) {
                return;
            }
            this.a.a().b();
        } catch (ZipException e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a(false);
    }

    @Override // java.io.InputStream
    public int read() {
        int read = this.a.read();
        if (read != -1) {
            this.a.a().u(read);
        }
        return read;
    }

    @Override // java.io.InputStream
    public long skip(long j2) {
        return this.a.skip(j2);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        int read = this.a.read(bArr, i2, i3);
        if (read > 0 && this.a.a() != null) {
            this.a.a().v(bArr, i2, read);
        }
        return read;
    }
}
