package java.util.zip;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ZipInputStream extends InflaterInputStream implements ZipConstants {
    private static final int DEFLATED = 8;
    private static final int STORED = 0;
    private byte[] b;
    private boolean closed;
    private CRC32 crc;
    private ZipEntry entry;
    private boolean entryEOF;
    private int flag;
    private long remaining;
    private byte[] tmpbuf;
    private ZipCoder zc;

    private void ensureOpen() throws IOException {
        if (this.closed) {
            throw new IOException("Stream closed");
        }
    }

    public ZipInputStream(InputStream in) {
        this(in, StandardCharsets.UTF_8);
    }

    public ZipInputStream(InputStream in, Charset charset) {
        super(new PushbackInputStream(in, 512), new Inflater(true), 512);
        this.crc = new CRC32();
        this.tmpbuf = new byte[512];
        this.closed = false;
        this.entryEOF = false;
        this.b = new byte[256];
        if (in == null) {
            throw new NullPointerException("in is null");
        }
        if (charset == null) {
            throw new NullPointerException("charset is null");
        }
        this.zc = ZipCoder.get(charset);
    }

    public ZipEntry getNextEntry() throws IOException {
        ensureOpen();
        if (this.entry != null) {
            closeEntry();
        }
        this.crc.reset();
        this.inf.reset();
        ZipEntry readLOC = readLOC();
        this.entry = readLOC;
        if (readLOC == null) {
            return null;
        }
        if (this.entry.method == 0 || this.entry.method == 8) {
            this.remaining = this.entry.size;
        }
        this.entryEOF = false;
        return this.entry;
    }

    public void closeEntry() throws IOException {
        ensureOpen();
        do {
        } while (read(this.tmpbuf, 0, this.tmpbuf.length) != -1);
        this.entryEOF = true;
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        ensureOpen();
        if (this.entryEOF) {
            return 0;
        }
        if (this.entry != null && this.remaining == 0) {
            return 0;
        }
        return 1;
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        ensureOpen();
        if (off < 0 || len < 0 || off > b.length - len) {
            throw new IndexOutOfBoundsException();
        }
        if (len == 0) {
            return 0;
        }
        if (this.entry == null) {
            return -1;
        }
        switch (this.entry.method) {
            case 0:
                if (this.remaining <= 0) {
                    this.entryEOF = true;
                    this.entry = null;
                    return -1;
                }
                if (len > this.remaining) {
                    len = (int) this.remaining;
                }
                int len2 = this.in.read(b, off, len);
                if (len2 == -1) {
                    throw new ZipException("unexpected EOF");
                }
                this.crc.update(b, off, len2);
                this.remaining -= len2;
                if (this.remaining == 0 && this.entry.crc != this.crc.getValue()) {
                    throw new ZipException("invalid entry CRC (expected 0x" + Long.toHexString(this.entry.crc) + " but got 0x" + Long.toHexString(this.crc.getValue()) + ")");
                }
                return len2;
            case 8:
                int len3 = super.read(b, off, len);
                if (len3 == -1) {
                    readEnd(this.entry);
                    this.entryEOF = true;
                    this.entry = null;
                } else {
                    this.crc.update(b, off, len3);
                    this.remaining -= len3;
                }
                return len3;
            default:
                throw new ZipException("invalid compression method");
        }
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public long skip(long n) throws IOException {
        if (n < 0) {
            throw new IllegalArgumentException("negative skip length");
        }
        ensureOpen();
        int max = (int) Math.min(n, ZipUtils.UPPER_UNIXTIME_BOUND);
        int total = 0;
        while (true) {
            if (total >= max) {
                break;
            }
            int len = max - total;
            if (len > this.tmpbuf.length) {
                len = this.tmpbuf.length;
            }
            int len2 = read(this.tmpbuf, 0, len);
            if (len2 == -1) {
                this.entryEOF = true;
                break;
            }
            total += len2;
        }
        return total;
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.closed) {
            super.close();
            this.closed = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r1 = r1 * 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r0 > r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r10.b = new byte[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        readFully(r10.b, 0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        if ((r10.flag & 2048) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        r2 = java.util.zip.ZipCoder.toStringUTF8(r10.b, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        r2 = createZipEntry(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if ((r10.flag & 1) == 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        dalvik.system.ZipPathValidator.getInstance().onZipEntryAccess(r2.name);
        r2.method = java.util.zip.ZipUtils.get16(r10.tmpbuf, 8);
        r2.xdostime = java.util.zip.ZipUtils.get32(r10.tmpbuf, 10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if ((r10.flag & 8) != 8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
    
        r2.crc = java.util.zip.ZipUtils.get32(r10.tmpbuf, 14);
        r2.csize = java.util.zip.ZipUtils.get32(r10.tmpbuf, 18);
        r2.size = java.util.zip.ZipUtils.get32(r10.tmpbuf, 22);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009b, code lost:
    
        r0 = java.util.zip.ZipUtils.get16(r10.tmpbuf, 28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        if (r0 <= 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a5, code lost:
    
        r4 = new byte[r0];
        readFully(r4, 0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b3, code lost:
    
        if (r2.csize == 4294967295L) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
    
        if (r2.size != 4294967295L) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bc, code lost:
    
        r2.setExtra0(r4, r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bb, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bf, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c7, code lost:
    
        throw new java.util.zip.ZipException("encrypted ZIP entry not supported");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
    
        r2 = r10.zc.toString(r10.b, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r0 > r1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.zip.ZipEntry readLOC() throws java.io.IOException {
        /*
            r10 = this;
            r0 = 0
            byte[] r1 = r10.tmpbuf     // Catch: java.io.EOFException -> Lc8
            r2 = 30
            r3 = 0
            r10.readFully(r1, r3, r2)     // Catch: java.io.EOFException -> Lc8
            byte[] r1 = r10.tmpbuf
            long r1 = java.util.zip.ZipUtils.get32(r1, r3)
            r4 = 67324752(0x4034b50, double:3.3262847E-316)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L18
            return r0
        L18:
            byte[] r0 = r10.tmpbuf
            r1 = 6
            int r0 = java.util.zip.ZipUtils.get16(r0, r1)
            r10.flag = r0
            byte[] r0 = r10.tmpbuf
            r1 = 26
            int r0 = java.util.zip.ZipUtils.get16(r0, r1)
            byte[] r1 = r10.b
            int r1 = r1.length
            if (r0 <= r1) goto L36
        L2e:
            int r1 = r1 * 2
            if (r0 > r1) goto L2e
            byte[] r2 = new byte[r1]
            r10.b = r2
        L36:
            byte[] r2 = r10.b
            r10.readFully(r2, r3, r0)
            int r2 = r10.flag
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L48
            byte[] r2 = r10.b
            java.lang.String r2 = java.util.zip.ZipCoder.toStringUTF8(r2, r0)
            goto L50
        L48:
            java.util.zip.ZipCoder r2 = r10.zc
            byte[] r4 = r10.b
            java.lang.String r2 = r2.toString(r4, r0)
        L50:
            java.util.zip.ZipEntry r2 = r10.createZipEntry(r2)
            int r4 = r10.flag
            r5 = 1
            r4 = r4 & r5
            if (r4 == r5) goto Lc0
            dalvik.system.ZipPathValidator$Callback r4 = dalvik.system.ZipPathValidator.getInstance()
            java.lang.String r6 = r2.name
            r4.onZipEntryAccess(r6)
            byte[] r4 = r10.tmpbuf
            r6 = 8
            int r4 = java.util.zip.ZipUtils.get16(r4, r6)
            r2.method = r4
            byte[] r4 = r10.tmpbuf
            r7 = 10
            long r7 = java.util.zip.ZipUtils.get32(r4, r7)
            r2.xdostime = r7
            int r4 = r10.flag
            r4 = r4 & r6
            if (r4 != r6) goto L7d
            goto L9b
        L7d:
            byte[] r4 = r10.tmpbuf
            r6 = 14
            long r6 = java.util.zip.ZipUtils.get32(r4, r6)
            r2.crc = r6
            byte[] r4 = r10.tmpbuf
            r6 = 18
            long r6 = java.util.zip.ZipUtils.get32(r4, r6)
            r2.csize = r6
            byte[] r4 = r10.tmpbuf
            r6 = 22
            long r6 = java.util.zip.ZipUtils.get32(r4, r6)
            r2.size = r6
        L9b:
            byte[] r4 = r10.tmpbuf
            r6 = 28
            int r0 = java.util.zip.ZipUtils.get16(r4, r6)
            if (r0 <= 0) goto Lbf
            byte[] r4 = new byte[r0]
            r10.readFully(r4, r3, r0)
            long r6 = r2.csize
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto Lbb
            long r6 = r2.size
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 != 0) goto Lbc
        Lbb:
            r3 = r5
        Lbc:
            r2.setExtra0(r4, r3, r5)
        Lbf:
            return r2
        Lc0:
            java.util.zip.ZipException r3 = new java.util.zip.ZipException
            java.lang.String r4 = "encrypted ZIP entry not supported"
            r3.<init>(r4)
            throw r3
        Lc8:
            r1 = move-exception
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.zip.ZipInputStream.readLOC():java.util.zip.ZipEntry");
    }

    protected ZipEntry createZipEntry(String name) {
        return new ZipEntry(name);
    }

    private void readEnd(ZipEntry e) throws IOException {
        int n = this.inf.getRemaining();
        if (n > 0) {
            ((PushbackInputStream) this.in).unread(this.buf, this.len - n, n);
        }
        if ((this.flag & 8) == 8) {
            if (this.inf.getBytesWritten() > 4294967295L || this.inf.getBytesRead() > 4294967295L) {
                readFully(this.tmpbuf, 0, 24);
                long sig = ZipUtils.get32(this.tmpbuf, 0);
                if (sig != ZipConstants.EXTSIG) {
                    e.crc = sig;
                    e.csize = ZipUtils.get64(this.tmpbuf, 4);
                    e.size = ZipUtils.get64(this.tmpbuf, 12);
                    ((PushbackInputStream) this.in).unread(this.tmpbuf, 20, 4);
                } else {
                    e.crc = ZipUtils.get32(this.tmpbuf, 4);
                    e.csize = ZipUtils.get64(this.tmpbuf, 8);
                    e.size = ZipUtils.get64(this.tmpbuf, 16);
                }
            } else {
                readFully(this.tmpbuf, 0, 16);
                long sig2 = ZipUtils.get32(this.tmpbuf, 0);
                if (sig2 != ZipConstants.EXTSIG) {
                    e.crc = sig2;
                    e.csize = ZipUtils.get32(this.tmpbuf, 4);
                    e.size = ZipUtils.get32(this.tmpbuf, 8);
                    ((PushbackInputStream) this.in).unread(this.tmpbuf, 12, 4);
                } else {
                    e.crc = ZipUtils.get32(this.tmpbuf, 4);
                    e.csize = ZipUtils.get32(this.tmpbuf, 8);
                    e.size = ZipUtils.get32(this.tmpbuf, 12);
                }
            }
        }
        if (e.size != this.inf.getBytesWritten()) {
            throw new ZipException("invalid entry size (expected " + e.size + " but got " + this.inf.getBytesWritten() + " bytes)");
        }
        if (e.csize != this.inf.getBytesRead()) {
            throw new ZipException("invalid entry compressed size (expected " + e.csize + " but got " + this.inf.getBytesRead() + " bytes)");
        }
        if (e.crc != this.crc.getValue()) {
            throw new ZipException("invalid entry CRC (expected 0x" + Long.toHexString(e.crc) + " but got 0x" + Long.toHexString(this.crc.getValue()) + ")");
        }
    }

    private void readFully(byte[] b, int off, int len) throws IOException {
        while (len > 0) {
            int n = this.in.read(b, off, len);
            if (n == -1) {
                throw new EOFException();
            }
            off += n;
            len -= n;
        }
    }
}
