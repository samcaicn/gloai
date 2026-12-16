package o.l0.l;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import p.k;
import p.q;
import p.r;

/* compiled from: FileSystem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface a {
    public static final a a = new C0040a();

    /* compiled from: FileSystem.java */
    /* renamed from: o.l0.l.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0040a implements a {
        @Override // o.l0.l.a
        public r a(File file) {
            return k.j(file);
        }

        @Override // o.l0.l.a
        public q b(File file) {
            try {
                return k.f(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return k.f(file);
            }
        }

        @Override // o.l0.l.a
        public void c(File file) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        c(file2);
                    }
                    if (!file2.delete()) {
                        throw new IOException("failed to delete " + file2);
                    }
                }
                return;
            }
            throw new IOException("not a readable directory: " + file);
        }

        @Override // o.l0.l.a
        public boolean d(File file) {
            return file.exists();
        }

        @Override // o.l0.l.a
        public void e(File file, File file2) {
            f(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }

        @Override // o.l0.l.a
        public void f(File file) {
            if (file.delete() || !file.exists()) {
                return;
            }
            throw new IOException("failed to delete " + file);
        }

        @Override // o.l0.l.a
        public q g(File file) {
            try {
                return k.a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return k.a(file);
            }
        }

        @Override // o.l0.l.a
        public long h(File file) {
            return file.length();
        }
    }

    r a(File file);

    q b(File file);

    void c(File file);

    boolean d(File file);

    void e(File file, File file2);

    void f(File file);

    q g(File file);

    long h(File file);
}
