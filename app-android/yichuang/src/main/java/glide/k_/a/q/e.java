package glide.k_.a.q;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: LruDiskUsage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class e implements glide.k_.a.q.a {
    public static final q.e.b b = q.e.c.i("LruDiskUsage");
    public final ExecutorService a = Executors.newSingleThreadExecutor();

    /* compiled from: LruDiskUsage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Callable<Void> {
        public final File a;

        public a(File file) {
            this.a = file;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            e.this.e(this.a);
            return null;
        }
    }

    @Override // glide.k_.a.q.a
    public void a(File file) {
        this.a.submit(new a(file));
    }

    public abstract boolean b(File file, long j, int i);

    public final long d(List<File> list) {
        Iterator<File> it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += it.next().length();
        }
        return j;
    }

    public final void e(File file) {
        d.e(file);
        f(d.a(file.getParentFile()));
    }

    public final void f(List<File> list) {
        long d2 = d(list);
        int size = list.size();
        for (File file : list) {
            if (!b(file, d2, size)) {
                long length = file.length();
                if (file.delete()) {
                    size--;
                    d2 -= length;
                    b.info("Cache file " + file + " is deleted because it exceeds cache limit");
                } else {
                    b.error("Error deleting file " + file + " for trimming cache");
                }
            }
        }
    }
}
