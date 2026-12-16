package java.util.zip;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Vector;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ZipOutputStream extends DeflaterOutputStream implements ZipConstants {
    public static final int DEFLATED = 8;
    public static final int STORED = 0;
    private static final boolean inhibitZip64 = false;
    private boolean closed;
    private byte[] comment;
    private CRC32 crc;
    private XEntry current;
    private boolean finished;
    private long locoff;
    private int method;
    private HashSet<String> names;
    private long written;
    private Vector<XEntry> xentries;
    private final ZipCoder zc;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class XEntry {
        final ZipEntry entry;
        final long offset;

        public XEntry(ZipEntry entry, long offset) {
            this.entry = entry;
            this.offset = offset;
        }
    }

    private static int version(ZipEntry e) throws ZipException {
        switch (e.method) {
            case 0:
                return 10;
            case 8:
                return 20;
            default:
                throw new ZipException("unsupported compression method");
        }
    }

    private void ensureOpen() throws IOException {
        if (this.closed) {
            throw new IOException("Stream closed");
        }
    }

    public ZipOutputStream(OutputStream out) {
        this(out, StandardCharsets.UTF_8);
    }

    public ZipOutputStream(OutputStream out, Charset charset) {
        super(out, out != null ? new Deflater(-1, true) : null);
        this.xentries = new Vector<>();
        this.names = new HashSet<>();
        this.crc = new CRC32();
        this.written = 0L;
        this.locoff = 0L;
        this.method = 8;
        this.closed = inhibitZip64;
        if (charset == null) {
            throw new NullPointerException("charset is null");
        }
        this.zc = ZipCoder.get(charset);
        this.usesDefaultDeflater = true;
    }

    public void setComment(String comment) {
        byte[] bytes = null;
        if (comment != null) {
            bytes = this.zc.getBytes(comment);
            if (bytes.length > 65535) {
                throw new IllegalArgumentException("ZIP file comment too long");
            }
        }
        this.comment = bytes;
    }

    public void setMethod(int method) {
        if (method != 8 && method != 0) {
            throw new IllegalArgumentException("invalid compression method");
        }
        this.method = method;
    }

    public void setLevel(int level) {
        this.def.setLevel(level);
    }

    public void putNextEntry(ZipEntry e) throws IOException {
        ensureOpen();
        if (this.current != null) {
            closeEntry();
        }
        if (e.xdostime == -1) {
            e.setTime(System.currentTimeMillis());
        }
        if (e.method == -1) {
            e.method = this.method;
        }
        e.flag = 0;
        switch (e.method) {
            case 0:
                if (e.size == -1) {
                    e.size = e.csize;
                } else if (e.csize == -1) {
                    e.csize = e.size;
                } else if (e.size != e.csize) {
                    throw new ZipException("STORED entry where compressed != uncompressed size");
                }
                if (e.size == -1 || e.crc == -1) {
                    throw new ZipException("STORED entry missing size, compressed size, or crc-32");
                }
                break;
            case 8:
                if (e.size == -1 || e.csize == -1 || e.crc == -1 || !e.csizeSet) {
                    e.flag = 8;
                    break;
                }
                break;
            default:
                throw new ZipException("unsupported compression method");
        }
        if (!this.names.add(e.name)) {
            throw new ZipException("duplicate entry: " + e.name);
        }
        if (this.zc.isUTF8()) {
            e.flag |= 2048;
        }
        this.current = new XEntry(e, this.written);
        this.xentries.add(this.current);
        writeLOC(this.current);
    }

    public void closeEntry() throws IOException {
        ensureOpen();
        if (this.current != null) {
            try {
                ZipEntry e = this.current.entry;
                switch (e.method) {
                    case 0:
                        if (e.size != this.written - this.locoff) {
                            throw new ZipException("invalid entry size (expected " + e.size + " but got " + (this.written - this.locoff) + " bytes)");
                        }
                        if (e.crc != this.crc.getValue()) {
                            throw new ZipException("invalid entry crc-32 (expected 0x" + Long.toHexString(e.crc) + " but got 0x" + Long.toHexString(this.crc.getValue()) + ")");
                        }
                        break;
                    case 8:
                        this.def.finish();
                        while (!this.def.finished()) {
                            deflate();
                        }
                        if ((e.flag & 8) != 0) {
                            e.size = this.def.getBytesRead();
                            e.csize = this.def.getBytesWritten();
                            e.crc = this.crc.getValue();
                            writeEXT(e);
                        } else {
                            if (e.size != this.def.getBytesRead()) {
                                throw new ZipException("invalid entry size (expected " + e.size + " but got " + this.def.getBytesRead() + " bytes)");
                            }
                            if (e.csize != this.def.getBytesWritten()) {
                                throw new ZipException("invalid entry compressed size (expected " + e.csize + " but got " + this.def.getBytesWritten() + " bytes)");
                            }
                            if (e.crc != this.crc.getValue()) {
                                throw new ZipException("invalid entry CRC-32 (expected 0x" + Long.toHexString(e.crc) + " but got 0x" + Long.toHexString(this.crc.getValue()) + ")");
                            }
                        }
                        this.def.reset();
                        this.written += e.csize;
                        break;
                    default:
                        throw new ZipException("invalid compression method");
                }
                this.crc.reset();
                this.current = null;
            } catch (IOException e2) {
                if (this.def.shouldFinish() && this.usesDefaultDeflater && !(e2 instanceof ZipException)) {
                    this.def.end();
                }
                throw e2;
            }
        }
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] b, int off, int len) throws IOException {
        ensureOpen();
        if (off < 0 || len < 0 || off > b.length - len) {
            throw new IndexOutOfBoundsException();
        }
        if (len == 0) {
            return;
        }
        if (this.current == null) {
            throw new ZipException("no current ZIP entry");
        }
        ZipEntry entry = this.current.entry;
        switch (entry.method) {
            case 0:
                this.written += len;
                if (this.written - this.locoff > entry.size) {
                    throw new ZipException("attempt to write past end of STORED entry");
                }
                this.out.write(b, off, len);
                break;
            case 8:
                super.write(b, off, len);
                break;
            default:
                throw new ZipException("invalid compression method");
        }
        this.crc.update(b, off, len);
    }

    @Override // java.util.zip.DeflaterOutputStream
    public void finish() throws IOException {
        ensureOpen();
        if (this.finished) {
            return;
        }
        if (this.current != null) {
            closeEntry();
        }
        long off = this.written;
        Iterator<XEntry> it = this.xentries.iterator();
        while (it.hasNext()) {
            XEntry xentry = it.next();
            writeCEN(xentry);
        }
        writeEND(off, this.written - off);
        this.finished = true;
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.closed) {
            super.close();
            this.closed = true;
        }
    }

    private void writeLOC(XEntry xentry) throws IOException {
        long uctime;
        ZipEntry e = xentry.entry;
        int flag = e.flag;
        boolean hasZip64 = inhibitZip64;
        int elen = getExtraLen(e.extra);
        writeInt(ZipConstants.LOCSIG);
        if ((flag & 8) == 8) {
            writeShort(version(e));
            writeShort(flag);
            writeShort(e.method);
            writeInt(e.xdostime);
            writeInt(0L);
            writeInt(0L);
            writeInt(0L);
        } else {
            if (e.csize < 4294967295L && e.size < 4294967295L) {
                writeShort(version(e));
            } else {
                hasZip64 = true;
                writeShort(45);
            }
            writeShort(flag);
            writeShort(e.method);
            writeInt(e.xdostime);
            writeInt(e.crc);
            if (!hasZip64) {
                writeInt(e.csize);
                writeInt(e.size);
            } else {
                writeInt(4294967295L);
                writeInt(4294967295L);
                elen += 20;
            }
        }
        byte[] nameBytes = this.zc.getBytes(e.name);
        writeShort(nameBytes.length);
        int elenEXTT = 0;
        int flagEXTT = 0;
        long umtime = -1;
        long uatime = -1;
        if (e.mtime != null) {
            elenEXTT = 0 + 4;
            flagEXTT = 0 | 1;
            umtime = ZipUtils.fileTimeToUnixTime(e.mtime);
        }
        if (e.atime != null) {
            elenEXTT += 4;
            flagEXTT |= 2;
            uatime = ZipUtils.fileTimeToUnixTime(e.atime);
        }
        if (e.ctime == null) {
            uctime = -1;
        } else {
            elenEXTT += 4;
            flagEXTT |= 4;
            long uctime2 = ZipUtils.fileTimeToUnixTime(e.ctime);
            uctime = uctime2;
        }
        if (flagEXTT != 0) {
            if (umtime > ZipUtils.UPPER_UNIXTIME_BOUND || uatime > ZipUtils.UPPER_UNIXTIME_BOUND || uctime > ZipUtils.UPPER_UNIXTIME_BOUND) {
                elen += 36;
            } else {
                elen += elenEXTT + 5;
            }
        }
        writeShort(elen);
        writeBytes(nameBytes, 0, nameBytes.length);
        if (hasZip64) {
            writeShort(1);
            writeShort(16);
            writeLong(e.size);
            writeLong(e.csize);
        }
        if (flagEXTT != 0) {
            if (umtime > ZipUtils.UPPER_UNIXTIME_BOUND || uatime > ZipUtils.UPPER_UNIXTIME_BOUND || uctime > ZipUtils.UPPER_UNIXTIME_BOUND) {
                writeShort(10);
                writeShort(32);
                writeInt(0L);
                writeShort(1);
                writeShort(24);
                writeLong(e.mtime == null ? Long.MIN_VALUE : ZipUtils.fileTimeToWinTime(e.mtime));
                writeLong(e.atime == null ? Long.MIN_VALUE : ZipUtils.fileTimeToWinTime(e.atime));
                writeLong(e.ctime == null ? Long.MIN_VALUE : ZipUtils.fileTimeToWinTime(e.ctime));
            } else {
                writeShort(21589);
                writeShort(elenEXTT + 1);
                writeByte(flagEXTT);
                if (e.mtime != null) {
                    writeInt(umtime);
                }
                if (e.atime != null) {
                    writeInt(uatime);
                }
                if (e.ctime != null) {
                    writeInt(uctime);
                }
            }
        }
        writeExtra(e.extra);
        this.locoff = this.written;
    }

    private void writeEXT(ZipEntry e) throws IOException {
        writeInt(ZipConstants.EXTSIG);
        writeInt(e.crc);
        if (e.csize >= 4294967295L || e.size >= 4294967295L) {
            writeLong(e.csize);
            writeLong(e.size);
        } else {
            writeInt(e.csize);
            writeInt(e.size);
        }
    }

    private int versionMadeBy(ZipEntry e, int version) {
        return e.extraAttributes < 0 ? version : (version & 255) | 768;
    }

    private void writeCEN(XEntry xentry) throws IOException {
        int flag;
        long umtime;
        int flagEXTT;
        long umtime2;
        byte[] commentBytes;
        int i;
        long csize;
        ZipEntry e = xentry.entry;
        int flag2 = e.flag;
        int version = version(e);
        long csize2 = e.csize;
        long size = e.size;
        long offset = xentry.offset;
        int elenZIP64 = 0;
        boolean hasZip64 = inhibitZip64;
        if (e.csize >= 4294967295L) {
            csize2 = 4294967295L;
            elenZIP64 = 0 + 8;
            hasZip64 = true;
        }
        if (e.size >= 4294967295L) {
            size = 4294967295L;
            elenZIP64 += 8;
            hasZip64 = true;
        }
        if (xentry.offset >= 4294967295L) {
            offset = 4294967295L;
            elenZIP64 += 8;
            hasZip64 = true;
        }
        writeInt(ZipConstants.CENSIG);
        if (hasZip64) {
            writeShort(versionMadeBy(e, 45));
            writeShort(45);
        } else {
            writeShort(versionMadeBy(e, version));
            writeShort(version);
        }
        writeShort(flag2);
        writeShort(e.method);
        writeInt(e.xdostime);
        writeInt(e.crc);
        writeInt(csize2);
        writeInt(size);
        byte[] nameBytes = this.zc.getBytes(e.name);
        writeShort(nameBytes.length);
        int elen = getExtraLen(e.extra);
        if (hasZip64) {
            elen += elenZIP64 + 4;
        }
        int flagEXTT2 = 0;
        long uatime = -1;
        long uctime = -1;
        if (e.mtime == null) {
            flag = flag2;
            umtime = -1;
        } else {
            flagEXTT2 = 0 | 1;
            long umtime3 = ZipUtils.fileTimeToUnixTime(e.mtime);
            flag = flag2;
            umtime = umtime3;
        }
        if (e.atime != null) {
            flagEXTT2 |= 2;
            uatime = ZipUtils.fileTimeToUnixTime(e.atime);
        }
        if (e.ctime == null) {
            flagEXTT = flagEXTT2;
        } else {
            uctime = ZipUtils.fileTimeToUnixTime(e.ctime);
            flagEXTT = flagEXTT2 | 4;
        }
        if (flagEXTT == 0) {
            umtime2 = umtime;
        } else {
            if (umtime > ZipUtils.UPPER_UNIXTIME_BOUND || uatime > ZipUtils.UPPER_UNIXTIME_BOUND) {
                umtime2 = umtime;
            } else if (uctime > ZipUtils.UPPER_UNIXTIME_BOUND) {
                umtime2 = umtime;
            } else {
                elen += 5;
                umtime2 = umtime;
                if (e.mtime != null) {
                    elen += 4;
                }
            }
            elen += 36;
        }
        writeShort(elen);
        if (e.comment != null) {
            byte[] commentBytes2 = this.zc.getBytes(e.comment);
            writeShort(Math.min(commentBytes2.length, 65535));
            commentBytes = commentBytes2;
            i = 0;
        } else {
            commentBytes = null;
            i = 0;
            writeShort(0);
        }
        writeShort(i);
        writeShort(i);
        int flagEXTT3 = flagEXTT;
        writeInt(e.extraAttributes > 0 ? e.extraAttributes << 16 : 0L);
        writeInt(offset);
        writeBytes(nameBytes, 0, nameBytes.length);
        if (hasZip64) {
            writeShort(1);
            writeShort(elenZIP64);
            if (size != 4294967295L) {
                csize = csize2;
            } else {
                csize = csize2;
                writeLong(e.size);
            }
            if (csize == 4294967295L) {
                writeLong(e.csize);
            }
            if (offset == 4294967295L) {
                writeLong(xentry.offset);
            }
        }
        if (flagEXTT3 != 0) {
            if (umtime2 <= ZipUtils.UPPER_UNIXTIME_BOUND && uatime <= ZipUtils.UPPER_UNIXTIME_BOUND) {
                if (uctime <= ZipUtils.UPPER_UNIXTIME_BOUND) {
                    writeShort(21589);
                    if (e.mtime != null) {
                        writeShort(5);
                        writeByte(flagEXTT3);
                        writeInt(umtime2);
                    } else {
                        writeShort(1);
                        writeByte(flagEXTT3);
                    }
                }
            }
            writeShort(10);
            writeShort(32);
            writeInt(0L);
            writeShort(1);
            writeShort(24);
            writeLong(e.mtime == null ? Long.MIN_VALUE : ZipUtils.fileTimeToWinTime(e.mtime));
            writeLong(e.atime == null ? Long.MIN_VALUE : ZipUtils.fileTimeToWinTime(e.atime));
            writeLong(e.ctime == null ? Long.MIN_VALUE : ZipUtils.fileTimeToWinTime(e.ctime));
        }
        writeExtra(e.extra);
        if (commentBytes != null) {
            writeBytes(commentBytes, 0, Math.min(commentBytes.length, 65535));
        }
    }

    private void writeEND(long off, long len) throws IOException {
        boolean hasZip64 = inhibitZip64;
        long xlen = len;
        long xoff = off;
        if (xlen >= 4294967295L) {
            xlen = 4294967295L;
            hasZip64 = true;
        }
        if (xoff >= 4294967295L) {
            xoff = 4294967295L;
            hasZip64 = true;
        }
        int count = this.xentries.size();
        if (count >= 65535 && ((hasZip64 = hasZip64 | true))) {
            count = 65535;
        }
        if (hasZip64) {
            long off64 = this.written;
            writeInt(101075792L);
            writeLong(44L);
            writeShort(45);
            writeShort(45);
            writeInt(0L);
            writeInt(0L);
            writeLong(this.xentries.size());
            writeLong(this.xentries.size());
            writeLong(len);
            writeLong(off);
            writeInt(117853008L);
            writeInt(0L);
            writeLong(off64);
            writeInt(1L);
        }
        writeInt(ZipConstants.ENDSIG);
        writeShort(0);
        writeShort(0);
        writeShort(count);
        writeShort(count);
        writeInt(xlen);
        writeInt(xoff);
        if (this.comment != null) {
            writeShort(this.comment.length);
            writeBytes(this.comment, 0, this.comment.length);
        } else {
            writeShort(0);
        }
    }

    private int getExtraLen(byte[] extra) {
        if (extra == null) {
            return 0;
        }
        int skipped = 0;
        int len = extra.length;
        int off = 0;
        while (off + 4 <= len) {
            int tag = ZipUtils.get16(extra, off);
            int sz = ZipUtils.get16(extra, off + 2);
            if (sz < 0 || off + 4 + sz > len) {
                break;
            }
            if (tag == 21589 || tag == 1) {
                skipped += sz + 4;
            }
            off += sz + 4;
        }
        return len - skipped;
    }

    private void writeExtra(byte[] extra) throws IOException {
        if (extra != null) {
            int len = extra.length;
            int off = 0;
            while (off + 4 <= len) {
                int tag = ZipUtils.get16(extra, off);
                int sz = ZipUtils.get16(extra, off + 2);
                if (sz < 0 || off + 4 + sz > len) {
                    writeBytes(extra, off, len - off);
                    return;
                }
                if (tag != 21589 && tag != 1) {
                    writeBytes(extra, off, sz + 4);
                }
                off += sz + 4;
            }
            if (off < len) {
                writeBytes(extra, off, len - off);
            }
        }
    }

    private void writeByte(int v) throws IOException {
        OutputStream out = this.out;
        out.write(v & 255);
        this.written++;
    }

    private void writeShort(int v) throws IOException {
        OutputStream out = this.out;
        out.write((v >>> 0) & 255);
        out.write((v >>> 8) & 255);
        this.written += 2;
    }

    private void writeInt(long v) throws IOException {
        OutputStream out = this.out;
        out.write((int) ((v >>> 0) & 255));
        out.write((int) ((v >>> 8) & 255));
        out.write((int) ((v >>> 16) & 255));
        out.write((int) ((v >>> 24) & 255));
        this.written += 4;
    }

    private void writeLong(long v) throws IOException {
        OutputStream out = this.out;
        out.write((int) ((v >>> 0) & 255));
        out.write((int) ((v >>> 8) & 255));
        out.write((int) ((v >>> 16) & 255));
        out.write((int) ((v >>> 24) & 255));
        out.write((int) ((v >>> 32) & 255));
        out.write((int) ((v >>> 40) & 255));
        out.write((int) ((v >>> 48) & 255));
        out.write((int) ((v >>> 56) & 255));
        this.written += 8;
    }

    private void writeBytes(byte[] b, int off, int len) throws IOException {
        this.out.write(b, off, len);
        this.written += len;
    }
}
