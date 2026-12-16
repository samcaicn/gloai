package n.a.a.g;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: CRCUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public static long a(String str, n.a.a.e.a aVar) {
        FileInputStream fileInputStream;
        if (e.v(str)) {
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    e.c(str);
                    fileInputStream = new FileInputStream(new File(str));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            } catch (Exception e2) {
                e = e2;
            }
            try {
                byte[] bArr = new byte[16384];
                CRC32 crc32 = new CRC32();
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read == -1) {
                        long value = crc32.getValue();
                        try {
                            fileInputStream.close();
                            return value;
                        } catch (IOException unused) {
                            throw new ZipException("error while closing the file after calculating crc");
                        }
                    }
                    crc32.update(bArr, 0, read);
                    if (aVar != null) {
                        aVar.m(read);
                        if (aVar.f()) {
                            aVar.j(3);
                            aVar.k(0);
                            try {
                                fileInputStream.close();
                                return 0L;
                            } catch (IOException unused2) {
                                throw new ZipException("error while closing the file after calculating crc");
                            }
                        }
                    }
                }
            } catch (IOException e3) {
                e = e3;
                throw new ZipException(e);
            } catch (Exception e4) {
                e = e4;
                throw new ZipException(e);
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused3) {
                        throw new ZipException("error while closing the file after calculating crc");
                    }
                }
                throw th;
            }
        } else {
            throw new ZipException("input file is null or empty, cannot calculate CRC for the file");
        }
    }
}
