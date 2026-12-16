package java.util.zip;

import java.nio.charset.StandardCharsets;
import java.nio.file.attribute.FileTime;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ZipEntry implements ZipConstants, Cloneable {
    public static final int DEFLATED = 8;
    static final long DOSTIME_BEFORE_1980 = 2162688;
    public static final int STORED = 0;
    public static final long UPPER_DOSTIME_BOUND = 4036608000000L;
    FileTime atime;
    String comment;
    long crc;
    long csize;
    boolean csizeSet;
    FileTime ctime;
    long dataOffset;
    byte[] extra;
    int extraAttributes;
    int flag;
    int method;
    FileTime mtime;
    String name;
    long size;
    long xdostime;

    public ZipEntry(String name, String comment, long crc, long compressedSize, long size, int compressionMethod, int xdostime, byte[] extra, long dataOffset) {
        this.xdostime = -1L;
        this.crc = -1L;
        this.size = -1L;
        this.csize = -1L;
        this.csizeSet = false;
        this.method = -1;
        this.flag = 0;
        this.extraAttributes = -1;
        this.name = name;
        this.comment = comment;
        this.crc = crc;
        this.csize = compressedSize;
        this.size = size;
        this.method = compressionMethod;
        this.xdostime = xdostime;
        this.dataOffset = dataOffset;
        setExtra0(extra, false, false);
    }

    public ZipEntry(String name) {
        this.xdostime = -1L;
        this.crc = -1L;
        this.size = -1L;
        this.csize = -1L;
        this.csizeSet = false;
        this.method = -1;
        this.flag = 0;
        this.extraAttributes = -1;
        Objects.requireNonNull(name, "name");
        if (name.getBytes(StandardCharsets.UTF_8).length > 65535) {
            throw new IllegalArgumentException(name + " too long: " + name.getBytes(StandardCharsets.UTF_8).length);
        }
        this.name = name;
    }

    public ZipEntry(ZipEntry e) {
        this.xdostime = -1L;
        this.crc = -1L;
        this.size = -1L;
        this.csize = -1L;
        this.csizeSet = false;
        this.method = -1;
        this.flag = 0;
        this.extraAttributes = -1;
        Objects.requireNonNull(e, "entry");
        this.name = e.name;
        this.xdostime = e.xdostime;
        this.mtime = e.mtime;
        this.atime = e.atime;
        this.ctime = e.ctime;
        this.crc = e.crc;
        this.size = e.size;
        this.csize = e.csize;
        this.csizeSet = e.csizeSet;
        this.method = e.method;
        this.flag = e.flag;
        this.extra = e.extra;
        this.comment = e.comment;
        this.extraAttributes = e.extraAttributes;
        this.dataOffset = e.dataOffset;
    }

    ZipEntry() {
        this.xdostime = -1L;
        this.crc = -1L;
        this.size = -1L;
        this.csize = -1L;
        this.csizeSet = false;
        this.method = -1;
        this.flag = 0;
        this.extraAttributes = -1;
    }

    public long getDataOffset() {
        return this.dataOffset;
    }

    public String getName() {
        return this.name;
    }

    public void setTime(long time) {
        this.xdostime = ZipUtils.javaToExtendedDosTime(time);
        if (this.xdostime != DOSTIME_BEFORE_1980 && time <= UPPER_DOSTIME_BOUND) {
            this.mtime = null;
            return;
        }
        int localYear = ZipUtils.javaEpochToLocalDateTime(time).getYear();
        if (localYear >= 1980 && localYear <= 2099) {
            this.mtime = null;
        } else {
            this.mtime = FileTime.from(time, TimeUnit.MILLISECONDS);
        }
    }

    public long getTime() {
        if (this.mtime != null) {
            return this.mtime.toMillis();
        }
        if (this.xdostime != -1) {
            return ZipUtils.extendedDosToJavaTime(this.xdostime);
        }
        return -1L;
    }

    public void setTimeLocal(LocalDateTime time) {
        int year = time.getYear() - 1980;
        if (year < 0) {
            this.xdostime = DOSTIME_BEFORE_1980;
        } else {
            this.xdostime = (((year << 25) | (time.getMonthValue() << 21) | (time.getDayOfMonth() << 16) | (time.getHour() << 11) | (time.getMinute() << 5) | (time.getSecond() >> 1)) & 4294967295L) + ((((time.getSecond() & 1) * 1000) + (time.getNano() / 1000000)) << 32);
        }
        if (this.xdostime != DOSTIME_BEFORE_1980 && year <= 127) {
            this.mtime = null;
        } else {
            this.mtime = FileTime.from(ZonedDateTime.of(time, ZoneId.systemDefault()).toInstant());
        }
    }

    public LocalDateTime getTimeLocal() {
        if (this.mtime != null) {
            return LocalDateTime.ofInstant(this.mtime.toInstant(), ZoneId.systemDefault());
        }
        int ms = (int) (this.xdostime >> 32);
        return LocalDateTime.of((int) (((this.xdostime >> 25) & 127) + 1980), (int) ((this.xdostime >> 21) & 15), (int) ((this.xdostime >> 16) & 31), (int) (31 & (this.xdostime >> 11)), (int) ((this.xdostime >> 5) & 63), ((int) ((this.xdostime << 1) & 62)) + (ms / 1000), (ms % 1000) * 1000000);
    }

    public ZipEntry setLastModifiedTime(FileTime time) {
        this.mtime = (FileTime) Objects.requireNonNull(time, "lastModifiedTime");
        this.xdostime = ZipUtils.javaToExtendedDosTime(time.to(TimeUnit.MILLISECONDS));
        return this;
    }

    public FileTime getLastModifiedTime() {
        if (this.mtime != null) {
            return this.mtime;
        }
        if (this.xdostime == -1) {
            return null;
        }
        return FileTime.from(getTime(), TimeUnit.MILLISECONDS);
    }

    public ZipEntry setLastAccessTime(FileTime time) {
        this.atime = (FileTime) Objects.requireNonNull(time, "lastAccessTime");
        return this;
    }

    public FileTime getLastAccessTime() {
        return this.atime;
    }

    public ZipEntry setCreationTime(FileTime time) {
        this.ctime = (FileTime) Objects.requireNonNull(time, "creationTime");
        return this;
    }

    public FileTime getCreationTime() {
        return this.ctime;
    }

    public void setSize(long size) {
        if (size < 0) {
            throw new IllegalArgumentException("invalid entry size");
        }
        this.size = size;
    }

    public long getSize() {
        return this.size;
    }

    public long getCompressedSize() {
        return this.csize;
    }

    public void setCompressedSize(long csize) {
        this.csize = csize;
        this.csizeSet = true;
    }

    public void setCrc(long crc) {
        if (crc < 0 || crc > 4294967295L) {
            throw new IllegalArgumentException("invalid entry crc-32");
        }
        this.crc = crc;
    }

    public long getCrc() {
        return this.crc;
    }

    public void setMethod(int method) {
        if (method != 0 && method != 8) {
            throw new IllegalArgumentException("invalid compression method");
        }
        this.method = method;
    }

    public int getMethod() {
        return this.method;
    }

    public void setExtra(byte[] extra) {
        setExtra0(extra, false, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setExtra0(byte[] extra, boolean doZIP64, boolean isLOC) {
        if (extra != null) {
            if (extra.length > 65535) {
                throw new IllegalArgumentException("invalid extra field length");
            }
            int off = 0;
            int len = extra.length;
            while (off + 4 < len) {
                int tag = ZipUtils.get16(extra, off);
                int sz = ZipUtils.get16(extra, off + 2);
                int off2 = off + 4;
                if (off2 + sz <= len) {
                    switch (tag) {
                        case 1:
                            if (!doZIP64) {
                                break;
                            } else if (isLOC) {
                                if (sz < 16) {
                                    break;
                                } else {
                                    this.size = ZipUtils.get64(extra, off2);
                                    this.csize = ZipUtils.get64(extra, off2 + 8);
                                    break;
                                }
                            } else {
                                if (this.size == 4294967295L) {
                                    if (off2 + 8 > len) {
                                        break;
                                    } else {
                                        this.size = ZipUtils.get64(extra, off2);
                                    }
                                }
                                if (this.csize == 4294967295L && off2 + 16 <= len) {
                                    this.csize = ZipUtils.get64(extra, off2 + 8);
                                    break;
                                }
                            }
                            break;
                        case 10:
                            if (sz >= 32) {
                                int pos = off2 + 4;
                                if (ZipUtils.get16(extra, pos) == 1 && ZipUtils.get16(extra, pos + 2) == 24) {
                                    long wtime = ZipUtils.get64(extra, pos + 4);
                                    if (wtime != Long.MIN_VALUE) {
                                        this.mtime = ZipUtils.winTimeToFileTime(wtime);
                                    }
                                    long wtime2 = ZipUtils.get64(extra, pos + 12);
                                    if (wtime2 != Long.MIN_VALUE) {
                                        this.atime = ZipUtils.winTimeToFileTime(wtime2);
                                    }
                                    long wtime3 = ZipUtils.get64(extra, pos + 20);
                                    if (wtime3 == Long.MIN_VALUE) {
                                        break;
                                    } else {
                                        this.ctime = ZipUtils.winTimeToFileTime(wtime3);
                                        break;
                                    }
                                }
                            } else {
                                break;
                            }
                            break;
                        case 21589:
                            int flag = Byte.toUnsignedInt(extra[off2]);
                            int sz0 = 1;
                            if ((flag & 1) != 0 && 1 + 4 <= sz) {
                                this.mtime = ZipUtils.unixTimeToFileTime(ZipUtils.get32S(extra, off2 + 1));
                                sz0 = 1 + 4;
                            }
                            if ((flag & 2) != 0 && sz0 + 4 <= sz) {
                                this.atime = ZipUtils.unixTimeToFileTime(ZipUtils.get32S(extra, off2 + sz0));
                                sz0 += 4;
                            }
                            if ((flag & 4) != 0 && sz0 + 4 <= sz) {
                                this.ctime = ZipUtils.unixTimeToFileTime(ZipUtils.get32S(extra, off2 + sz0));
                                int i = sz0 + 4;
                                break;
                            }
                            break;
                    }
                    off = off2 + sz;
                }
            }
        }
        this.extra = extra;
    }

    public byte[] getExtra() {
        return this.extra;
    }

    public void setComment(String comment) {
        if (comment != null && comment.getBytes(StandardCharsets.UTF_8).length > 65535) {
            throw new IllegalArgumentException(comment + " too long: " + comment.getBytes(StandardCharsets.UTF_8).length);
        }
        this.comment = comment;
    }

    public String getComment() {
        return this.comment;
    }

    public boolean isDirectory() {
        return this.name.endsWith("/");
    }

    public String toString() {
        return getName();
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public Object clone() {
        try {
            ZipEntry e = (ZipEntry) super.clone();
            e.extra = this.extra == null ? null : (byte[]) this.extra.clone();
            return e;
        } catch (CloneNotSupportedException e2) {
            throw new InternalError(e2);
        }
    }
}
