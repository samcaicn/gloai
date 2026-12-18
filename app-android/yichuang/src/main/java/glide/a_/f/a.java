package glide.a_.f;

import g.l;
import g.r;
import g.s;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: FileSystem.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface a {
    public static final a a = new a() { // from class: glide.a_.f.a_.1
        @Override // glide.a_.f.a
        public s a(File file) throws FileNotFoundException {
            return l.a(file);
        }

        @Override // glide.a_.f.a
        public r b(File file) throws FileNotFoundException {
            try {
                return l.b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return l.b(file);
            }
        }

        @Override // glide.a_.f.a
        public r c(File file) throws FileNotFoundException {
            try {
                return l.c(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return l.c(file);
            }
        }

        @Override // glide.a_.f.a
        public void delete(File file) throws IOException {
            if (file.delete() || !file.exists()) {
                return;
            }
            throw new IOException("failed to delete " + file);
        }

        @Override // glide.a_.f.a
        public boolean d(File file) {
            return file.exists();
        }

        @Override // glide.a_.f.a
        public long e(File file) {
            return file.length();
        }

        @Override // glide.a_.f.a
        public void a(File file, File file2) throws IOException {
            delete(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }

        @Override // glide.a_.f.a
        public void f(File file) throws IOException {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                throw new IOException("not a readable directory: " + file);
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    f(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete " + file2);
                }
            }
        }
    };

    s a(File file) throws FileNotFoundException;

    void a(File file, File file2) throws IOException;

    r b(File file) throws FileNotFoundException;

    r c(File file) throws FileNotFoundException;

    boolean d(File file);

    void delete(File file) throws IOException;

    long e(File file);

    void f(File file) throws IOException;
}
