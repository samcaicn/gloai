package b.b;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* compiled from: BdFileSystem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final b.a.b f176a = b.a.b.a();

    public static a a(String str) throws IOException, b.b.a_.a {
        return new a(str);
    }

    public static boolean delete(File file) throws b.b.a_.a {
        return f176a.a(file).delete();
    }

    public static boolean delete(String str) throws IOException {
        return a(str).delete();
    }

    public static void a(File file, File file2) throws IOException {
        FileOutputStream fileOutputStream;
        b.a.b bVar = f176a;
        a a2 = bVar.a(file);
        a a3 = bVar.a(file2);
        if (!a2.exists()) {
            throw new FileNotFoundException("Failed to copy from->" + a2 + "to->" + a3 + "because of srcFile not exist");
        }
        if (a2.getCanonicalPath().equals(a3.getCanonicalPath())) {
            throw new IOException("Failed to copy same path from->" + a2 + " to->" + a3);
        }
        if (a3.getParentFile() != null && !a3.getParentFile().exists() && !a3.getParentFile().mkdirs()) {
            throw new IOException("Failed to copy from->" + a2 + " to->" + a3 + " because of dest parent mkdir failed");
        }
        if (a3.exists() && !a3.canWrite()) {
            throw new IOException("Failed to copy from->" + a2 + " to->" + a3 + "because of destFile cant write!");
        }
        if (a2.length() == -1) {
            throw new IOException("Failed to copy from->" + a2 + " to->" + a3 + " fileLen=-1");
        }
        b.d.b.a("begin to copy from->" + a2 + " to->" + a3);
        FileInputStream fileInputStream = null;
        try {
            byte[] bArr = new byte[4096];
            FileInputStream fileInputStream2 = new FileInputStream(a2);
            try {
                fileOutputStream = new FileOutputStream(a3);
                while (true) {
                    try {
                        int read = fileInputStream2.read(bArr);
                        if (read < 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        b.d.a_.a(fileInputStream);
                        b.d.a_.a(fileOutputStream);
                        throw th;
                    }
                }
                fileOutputStream.flush();
                fileOutputStream.getFD().sync();
                b.d.a_.a(fileInputStream2);
                b.d.a_.a(fileOutputStream);
                if (a2.length() != a3.length()) {
                    throw new IOException("Failed to copy full contents from->" + a2 + " to->" + a3);
                }
                a3.setLastModified(a2.lastModified());
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }
}
