package f.a0.a.z.c;

import f.a0.a.z.j;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.zip.ZipException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class b {
    public final f.a0.a.z.c.c.d a;

    public b(f.a0.a.z.c.c.d dVar) {
        this.a = dVar;
    }

    public static void a(File file) {
        if (file.exists() && !file.delete()) {
            throw new ZipException("Could not delete temporary file");
        }
    }

    public static void b(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j2, long j3, String str) {
        j.e(randomAccessFile, randomAccessFile2, j2, j2 + j3, str);
    }
}
