package f.a0.a.z.c.a;

import f.a0.a.z.c.c.d;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public static d a(String str) {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
            try {
                if (randomAccessFile2.length() >= 22) {
                    d dVar = new d(str);
                    long length = randomAccessFile2.length();
                    if (length >= 22) {
                        long j2 = length - 22;
                        randomAccessFile2.seek(j2);
                        if (dVar.c.a(randomAccessFile2) != 101010256) {
                            j2 = c(randomAccessFile2, dVar);
                        }
                        randomAccessFile2.seek(j2 + 4);
                        f.a0.a.z.c.c.b bVar = new f.a0.a.z.c.c.b();
                        randomAccessFile2.skipBytes(6);
                        bVar.a = dVar.c.f(randomAccessFile2);
                        randomAccessFile2.skipBytes(4);
                        bVar.b = dVar.c.a(randomAccessFile2);
                        dVar.b = bVar;
                        if (bVar.a == 0) {
                            try {
                                randomAccessFile2.close();
                            } catch (IOException unused) {
                            }
                            return dVar;
                        }
                        b(randomAccessFile2, dVar);
                        try {
                            randomAccessFile2.close();
                        } catch (IOException unused2) {
                        }
                        return dVar;
                    }
                    throw new IOException("Zip file size less than size of zip headers. Probably not a zip file.");
                }
                throw new IOException("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void b(RandomAccessFile randomAccessFile, d dVar) {
        f.a0.a.z.c.c.a aVar = new f.a0.a.z.c.c.a();
        ArrayList arrayList = new ArrayList();
        f.a0.a.z.c.c.b bVar = dVar.b;
        long j2 = bVar.b;
        long j3 = bVar.a;
        randomAccessFile.seek(j2);
        for (int i2 = 0; i2 < j3; i2++) {
            f.a0.a.z.c.c.c cVar = new f.a0.a.z.c.c.c();
            if (dVar.c.a(randomAccessFile) == 33639248) {
                randomAccessFile.skipBytes(6);
                cVar.a = dVar.c.f(randomAccessFile);
                randomAccessFile.skipBytes(4);
                cVar.b = dVar.c.a(randomAccessFile);
                cVar.c = dVar.c.a(randomAccessFile);
                cVar.d = dVar.c.a(randomAccessFile);
                int f2 = dVar.c.f(randomAccessFile);
                cVar.e = f2;
                cVar.f68f = dVar.c.f(randomAccessFile);
                int f3 = dVar.c.f(randomAccessFile);
                randomAccessFile.skipBytes(8);
                cVar.f71i = dVar.c.a(randomAccessFile);
                if (f2 > 0) {
                    byte[] bArr = new byte[f2];
                    randomAccessFile.readFully(bArr);
                    cVar.f70h = new String(bArr, Charset.forName("UTF-8"));
                    randomAccessFile.skipBytes(cVar.f68f);
                    if (f3 > 0) {
                        randomAccessFile.skipBytes(f3);
                    }
                    long filePointer = randomAccessFile.getFilePointer();
                    randomAccessFile.seek(cVar.f71i + 28);
                    cVar.f69g = dVar.c.f(randomAccessFile);
                    randomAccessFile.seek(filePointer);
                    arrayList.add(cVar);
                } else {
                    throw new IOException("Invalid entry name in file header");
                }
            } else {
                throw new IOException("Expected central directory entry not found (#" + (i2 + 1) + ")");
            }
        }
        aVar.a = arrayList;
        dVar.a = aVar;
    }

    public static long c(RandomAccessFile randomAccessFile, d dVar) {
        long length = randomAccessFile.length() - 22;
        for (long length2 = randomAccessFile.length() < 65536 ? randomAccessFile.length() : 65536L; length2 > 0 && length > 0; length2--) {
            length--;
            randomAccessFile.seek(length);
            if (dVar.c.a(randomAccessFile) == 101010256) {
                return length;
            }
        }
        throw new IOException("Zip headers not found. Probably not a zip file");
    }
}
