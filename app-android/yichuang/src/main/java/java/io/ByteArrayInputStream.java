package java.io;

import java.util.Arrays;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ByteArrayInputStream extends InputStream {
    protected byte[] buf;
    protected int count;
    protected int mark;
    protected int pos;

    public ByteArrayInputStream(byte[] buf) {
        this.mark = 0;
        this.buf = buf;
        this.pos = 0;
        this.count = buf.length;
    }

    public ByteArrayInputStream(byte[] buf, int offset, int length) {
        this.mark = 0;
        this.buf = buf;
        this.pos = offset;
        this.count = Math.min(offset + length, buf.length);
        this.mark = offset;
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        int i;
        if (this.pos < this.count) {
            byte[] bArr = this.buf;
            int i2 = this.pos;
            this.pos = i2 + 1;
            i = bArr[i2] & Character.DIRECTIONALITY_UNDEFINED;
        } else {
            i = -1;
        }
        return i;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] b, int off, int len) {
        Objects.checkFromIndexSize(off, len, b.length);
        if (this.pos >= this.count) {
            return -1;
        }
        int avail = this.count - this.pos;
        if (len > avail) {
            len = avail;
        }
        if (len <= 0) {
            return 0;
        }
        System.arraycopy((Object) this.buf, this.pos, (Object) b, off, len);
        this.pos += len;
        return len;
    }

    @Override // java.io.InputStream
    public synchronized byte[] readAllBytes() {
        byte[] result;
        result = Arrays.copyOfRange(this.buf, this.pos, this.count);
        this.pos = this.count;
        return result;
    }

    @Override // java.io.InputStream
    public int readNBytes(byte[] b, int off, int len) {
        int n = read(b, off, len);
        if (n == -1) {
            return 0;
        }
        return n;
    }

    @Override // java.io.InputStream
    public synchronized long transferTo(OutputStream out) throws IOException {
        int len;
        len = this.count - this.pos;
        out.write(this.buf, this.pos, len);
        this.pos = this.count;
        return len;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long n) {
        long k;
        k = this.count - this.pos;
        if (n < k) {
            long j = 0;
            if (n >= 0) {
                j = n;
            }
            k = j;
        }
        this.pos = (int) (this.pos + k);
        return k;
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.count - this.pos;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public void mark(int readAheadLimit) {
        this.mark = this.pos;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.pos = this.mark;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
