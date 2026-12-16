package java.util.zip;

import java.nio.ByteBuffer;
import java.nio.file.attribute.FileTime;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jdk.internal.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ZipUtils {
    static final long END_MAXLEN = 65557;
    static final int FILE_ATTRIBUTES_UNIX = 3;
    static final int READBLOCKSZ = 128;
    public static final long UPPER_UNIXTIME_BOUND = 2147483647L;
    static final int VERSION_MADE_BY_BASE_UNIX = 768;
    private static final long WINDOWS_EPOCH_IN_MICROSECONDS = -11644473600000000L;
    public static final long WINDOWS_TIME_NOT_AVAILABLE = Long.MIN_VALUE;
    static final ByteBuffer defaultBuf = ByteBuffer.allocate(0);
    private static final Unsafe unsafe = Unsafe.getUnsafe();
    private static final long byteBufferArrayOffset = unsafe.objectFieldOffset(ByteBuffer.class, "hb");
    private static final long byteBufferOffsetOffset = unsafe.objectFieldOffset(ByteBuffer.class, "offset");

    ZipUtils() {
    }

    public static final FileTime winTimeToFileTime(long wtime) {
        return FileTime.from((wtime / 10) + WINDOWS_EPOCH_IN_MICROSECONDS, TimeUnit.MICROSECONDS);
    }

    public static final long fileTimeToWinTime(FileTime ftime) {
        return (ftime.to(TimeUnit.MICROSECONDS) - WINDOWS_EPOCH_IN_MICROSECONDS) * 10;
    }

    public static final FileTime unixTimeToFileTime(long utime) {
        return FileTime.from(utime, TimeUnit.SECONDS);
    }

    public static final long fileTimeToUnixTime(FileTime ftime) {
        return ftime.to(TimeUnit.SECONDS);
    }

    public static long dosToJavaTime(long dtime) {
        int year = (int) (((dtime >> 25) & 127) + 1980);
        int month = (int) ((dtime >> 21) & 15);
        int day = (int) ((dtime >> 16) & 31);
        int hour = (int) ((dtime >> 11) & 31);
        int minute = (int) ((dtime >> 5) & 63);
        int second = (int) ((dtime << 1) & 62);
        if (month > 0 && month < 13 && day > 0 && hour < 24 && minute < 60 && second < 60) {
            try {
                LocalDateTime ldt = LocalDateTime.of(year, month, day, hour, minute, second);
                return TimeUnit.MILLISECONDS.convert(ldt.toEpochSecond(ZoneId.systemDefault().getRules().getOffset(ldt)), TimeUnit.SECONDS);
            } catch (DateTimeException e) {
            }
        }
        return overflowDosToJavaTime(year, month, day, hour, minute, second);
    }

    private static long overflowDosToJavaTime(int year, int month, int day, int hour, int minute, int second) {
        return new Date(year - 1900, month - 1, day, hour, minute, second).getTime();
    }

    public static long extendedDosToJavaTime(long xdostime) {
        long time = dosToJavaTime(xdostime);
        return (xdostime >> 32) + time;
    }

    private static long javaToDosTime(LocalDateTime ldt) {
        int year = ldt.getYear() - 1980;
        return ((year << 25) | (ldt.getMonthValue() << 21) | (ldt.getDayOfMonth() << 16) | (ldt.getHour() << 11) | (ldt.getMinute() << 5) | (ldt.getSecond() >> 1)) & 4294967295L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long javaToExtendedDosTime(long time) {
        LocalDateTime ldt = javaEpochToLocalDateTime(time);
        if (ldt.getYear() >= 1980) {
            return javaToDosTime(ldt) + ((time % 2000) << 32);
        }
        return 2162688L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static LocalDateTime javaEpochToLocalDateTime(long time) {
        Instant instant = Instant.ofEpochMilli(time);
        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
    }

    public static final int get16(byte[] b, int off) {
        return (b[off] & Character.DIRECTIONALITY_UNDEFINED) | ((b[off + 1] & Character.DIRECTIONALITY_UNDEFINED) << 8);
    }

    public static final long get32(byte[] b, int off) {
        return (get16(b, off) | (get16(b, off + 2) << 16)) & 4294967295L;
    }

    public static final long get64(byte[] b, int off) {
        return get32(b, off) | (get32(b, off + 4) << 32);
    }

    public static final int get32S(byte[] b, int off) {
        return get16(b, off) | (get16(b, off + 2) << 16);
    }

    static final int CH(byte[] b, int n) {
        return b[n] & Character.DIRECTIONALITY_UNDEFINED;
    }

    static final int SH(byte[] b, int n) {
        return (b[n] & Character.DIRECTIONALITY_UNDEFINED) | ((b[n + 1] & Character.DIRECTIONALITY_UNDEFINED) << 8);
    }

    static final long LG(byte[] b, int n) {
        return (SH(b, n) | (SH(b, n + 2) << 16)) & 4294967295L;
    }

    static final long LL(byte[] b, int n) {
        return LG(b, n) | (LG(b, n + 4) << 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long GETSIG(byte[] b) {
        return LG(b, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long LOCSIG(byte[] b) {
        return LG(b, 0);
    }

    static final int LOCVER(byte[] b) {
        return SH(b, 4);
    }

    static final int LOCFLG(byte[] b) {
        return SH(b, 6);
    }

    static final int LOCHOW(byte[] b) {
        return SH(b, 8);
    }

    static final long LOCTIM(byte[] b) {
        return LG(b, 10);
    }

    static final long LOCCRC(byte[] b) {
        return LG(b, 14);
    }

    static final long LOCSIZ(byte[] b) {
        return LG(b, 18);
    }

    static final long LOCLEN(byte[] b) {
        return LG(b, 22);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int LOCNAM(byte[] b) {
        return SH(b, 26);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int LOCEXT(byte[] b) {
        return SH(b, 28);
    }

    static final long EXTCRC(byte[] b) {
        return LG(b, 4);
    }

    static final long EXTSIZ(byte[] b) {
        return LG(b, 8);
    }

    static final long EXTLEN(byte[] b) {
        return LG(b, 12);
    }

    static final int ENDSUB(byte[] b) {
        return SH(b, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int ENDTOT(byte[] b) {
        return SH(b, 10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long ENDSIZ(byte[] b) {
        return LG(b, 12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long ENDOFF(byte[] b) {
        return LG(b, 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int ENDCOM(byte[] b) {
        return SH(b, 20);
    }

    static final int ENDCOM(byte[] b, int off) {
        return SH(b, off + 20);
    }

    static final long ZIP64_ENDTOD(byte[] b) {
        return LL(b, 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long ZIP64_ENDTOT(byte[] b) {
        return LL(b, 32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long ZIP64_ENDSIZ(byte[] b) {
        return LL(b, 40);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long ZIP64_ENDOFF(byte[] b) {
        return LL(b, 48);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long ZIP64_LOCOFF(byte[] b) {
        return LL(b, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long CENSIG(byte[] b, int pos) {
        return LG(b, pos + 0);
    }

    static final int CENVEM(byte[] b, int pos) {
        return SH(b, pos + 4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int CENVEM_FA(byte[] b, int pos) {
        return CH(b, pos + 5);
    }

    static final int CENVER(byte[] b, int pos) {
        return SH(b, pos + 6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int CENFLG(byte[] b, int pos) {
        return SH(b, pos + 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int CENHOW(byte[] b, int pos) {
        return SH(b, pos + 10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long CENTIM(byte[] b, int pos) {
        return LG(b, pos + 12);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long CENCRC(byte[] b, int pos) {
        return LG(b, pos + 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long CENSIZ(byte[] b, int pos) {
        return LG(b, pos + 20);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long CENLEN(byte[] b, int pos) {
        return LG(b, pos + 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int CENNAM(byte[] b, int pos) {
        return SH(b, pos + 28);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int CENEXT(byte[] b, int pos) {
        return SH(b, pos + 30);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int CENCOM(byte[] b, int pos) {
        return SH(b, pos + 32);
    }

    static final int CENDSK(byte[] b, int pos) {
        return SH(b, pos + 34);
    }

    static final int CENATT(byte[] b, int pos) {
        return SH(b, pos + 36);
    }

    static final long CENATX(byte[] b, int pos) {
        return LG(b, pos + 38);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int CENATX_PERMS(byte[] b, int pos) {
        return SH(b, pos + 40);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long CENOFF(byte[] b, int pos) {
        return LG(b, pos + 42);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] getBufferArray(ByteBuffer byteBuffer) {
        return (byte[]) unsafe.getReference(byteBuffer, byteBufferArrayOffset);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getBufferOffset(ByteBuffer byteBuffer) {
        return unsafe.getInt(byteBuffer, byteBufferOffsetOffset);
    }
}
