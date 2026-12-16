package f.d.b.u;

import androidx.annotation.NonNull;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {
    @NonNull
    public static File a(String str, int i, int i2) {
        File file = new File(n.c(f.d.b.n.x(), str), "logcat.txt");
        if (file.exists() && file.length() > 0) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.f(file.getAbsolutePath(), String.valueOf(i), String.valueOf(i2));
        return file;
    }

    public static void b() {
        try {
            a(f.d.b.n.w(), f.d.b.n.z().getLogcatDumpCount(), f.d.b.n.z().getLogcatLevel());
            if (f.d.b.n.M()) {
                c();
                e();
                d();
                f();
            }
        } catch (Throwable unused) {
        }
    }

    @NonNull
    public static File c() {
        File file = new File(n.t(f.d.b.n.x()), "maps.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.w(file.getAbsolutePath());
        return file;
    }

    @NonNull
    public static File d() {
        File file = new File(n.t(f.d.b.n.x()), "meminfo.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.r(file.getAbsolutePath());
        return file;
    }

    public static File e() {
        File file = new File(n.t(f.d.b.n.x()), "fds.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.t(file.getAbsolutePath());
        return file;
    }

    public static File f() {
        File file = new File(n.t(f.d.b.n.x()), "threads.txt");
        if (file.exists()) {
            return file;
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        NativeImpl.x(file.getAbsolutePath());
        return file;
    }

    public static File g() {
        BufferedWriter bufferedWriter;
        File file = new File(n.t(f.d.b.n.x()), "anr_trace.txt");
        if (file.exists() || !f.d.b.w.b.r()) {
            return file;
        }
        File file2 = new File("/data/anr/traces.txt");
        if (!file2.exists()) {
            return file;
        }
        BufferedReader bufferedReader = null;
        try {
            file.getParentFile().mkdirs();
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file2));
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(file));
                int i = 0;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        bufferedWriter.write(readLine);
                        bufferedWriter.write(10);
                        i += readLine.length();
                    } catch (IOException unused) {
                        bufferedReader = bufferedReader2;
                        k.a(bufferedReader);
                        k.a(bufferedWriter);
                        return file;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        k.a(bufferedReader);
                        k.a(bufferedWriter);
                        throw th;
                    }
                } while (i < 1048576);
                k.a(bufferedReader2);
            } catch (IOException unused2) {
                bufferedWriter = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = null;
            }
        } catch (IOException unused3) {
            bufferedWriter = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter = null;
        }
        k.a(bufferedWriter);
        return file;
    }
}
