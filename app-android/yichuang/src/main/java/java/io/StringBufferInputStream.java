package java.io;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class StringBufferInputStream extends InputStream {
    protected String buffer;
    protected int count;
    protected int pos;

    public StringBufferInputStream(String s) {
        this.buffer = s;
        this.count = s.length();
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        int i;
        if (this.pos < this.count) {
            String str = this.buffer;
            int i2 = this.pos;
            this.pos = i2 + 1;
            i = str.charAt(i2) & 255;
        } else {
            i = -1;
        }
        return i;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] b, int off, int len) {
        if (b == null) {
            throw new NullPointerException();
        }
        if (off < 0 || off > b.length || len < 0 || off + len > b.length || off + len < 0) {
            throw new IndexOutOfBoundsException();
        }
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
        this.buffer.getBytes(this.pos, this.pos + len, b, off);
        this.pos += len;
        return len;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long n) {
        if (n < 0) {
            return 0L;
        }
        if (n > this.count - this.pos) {
            n = this.count - this.pos;
        }
        this.pos = (int) (this.pos + n);
        return n;
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.count - this.pos;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.pos = 0;
    }
}
