package f.a0.a.z.a;

import f.a0.a.z.i;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public static String a = "";

    public static ByteBuffer a(ByteBuffer byteBuffer, int i2) {
        if (i2 >= 8) {
            int capacity = byteBuffer.capacity();
            if (i2 <= byteBuffer.capacity()) {
                int limit = byteBuffer.limit();
                int position = byteBuffer.position();
                try {
                    byteBuffer.position(0);
                    byteBuffer.limit(i2);
                    byteBuffer.position(8);
                    ByteBuffer slice = byteBuffer.slice();
                    slice.order(byteBuffer.order());
                    return slice;
                } finally {
                    byteBuffer.position(0);
                    byteBuffer.limit(limit);
                    byteBuffer.position(position);
                }
            }
            throw new IllegalArgumentException("end > capacity: " + i2 + " > " + capacity);
        }
        throw new IllegalArgumentException("end < start: " + i2 + " < 8");
    }

    public static String[] b(File file) {
        String str;
        ByteBuffer c;
        boolean z;
        String str2 = "";
        try {
            c = c(file);
        } catch (Exception unused) {
            str = "";
        }
        if (c.order() == ByteOrder.LITTLE_ENDIAN) {
            ByteBuffer a2 = a(c, c.capacity() - 24);
            int i2 = 0;
            while (a2.hasRemaining()) {
                i2++;
                if (a2.remaining() >= 8) {
                    long j2 = a2.getLong();
                    if (j2 >= 4 && j2 <= 2147483647L) {
                        int i3 = (int) j2;
                        int position = a2.position() + i3;
                        if (i3 <= a2.remaining()) {
                            int i4 = a2.getInt();
                            if (i4 == -262969152) {
                                a = "V3";
                            } else if (i4 == 1896449818) {
                                a = "V2";
                            } else {
                                a2.position(position);
                            }
                            z = true;
                            break;
                        }
                        throw new Exception("APK Signing Block entry #" + i2 + " size out of range: " + i3 + ", available: " + a2.remaining());
                    }
                    throw new Exception("APK Signing Block entry #" + i2 + " size out of range: " + j2);
                }
                throw new Exception("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i2)));
            }
            z = false;
            if (z) {
                str2 = i.c(c.array());
                str = "";
            } else {
                str = "without v2 & v3 signature.";
            }
            return new String[]{str2, a, str};
        }
        throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004b A[Catch: all -> 0x018c, TryCatch #0 {all -> 0x018c, blocks: (B:5:0x0008, B:9:0x0024, B:11:0x003a, B:15:0x004b, B:17:0x005d, B:21:0x0075, B:23:0x00a8, B:25:0x00b5, B:29:0x00c9, B:31:0x00d3, B:33:0x00f4, B:37:0x0104, B:38:0x011f, B:39:0x0120, B:40:0x012f, B:41:0x0130, B:42:0x013f, B:43:0x0140, B:44:0x0147, B:45:0x0148, B:46:0x0157, B:47:0x0158, B:48:0x015f, B:49:0x0160, B:50:0x017b, B:51:0x017c, B:52:0x0183, B:54:0x0184, B:55:0x018b, B:56:0x0014, B:59:0x001b), top: B:4:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017c A[Catch: all -> 0x018c, TryCatch #0 {all -> 0x018c, blocks: (B:5:0x0008, B:9:0x0024, B:11:0x003a, B:15:0x004b, B:17:0x005d, B:21:0x0075, B:23:0x00a8, B:25:0x00b5, B:29:0x00c9, B:31:0x00d3, B:33:0x00f4, B:37:0x0104, B:38:0x011f, B:39:0x0120, B:40:0x012f, B:41:0x0130, B:42:0x013f, B:43:0x0140, B:44:0x0147, B:45:0x0148, B:46:0x0157, B:47:0x0158, B:48:0x015f, B:49:0x0160, B:50:0x017b, B:51:0x017c, B:52:0x0183, B:54:0x0184, B:55:0x018b, B:56:0x0014, B:59:0x001b), top: B:4:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.nio.ByteBuffer c(java.io.File r13) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a0.a.z.a.b.c(java.io.File):java.nio.ByteBuffer");
    }
}
