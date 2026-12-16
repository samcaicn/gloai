package ab.yu.ab.Vb;

import android.util.SparseArray;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class k {
    private volatile int a = 0;
    private ThreadPoolExecutor b = e();
    private final SparseArray<ab.yu.ab.Hx.b> c = new SparseArray<>();

    private ThreadPoolExecutor e() {
        this.a = 0;
        return new ThreadPoolExecutor(6, 6, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ab.yu.ab.Hx.g gVar) {
        if (this.b.isShutdown()) {
            this.b = e();
        }
        b(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ab.yu.ab.Hx.g gVar) {
        synchronized (this.c) {
            if (gVar.q() == 0) {
                ab.yu.ab.yu.b.a("increaseThread no need");
                return;
            }
            if (this.c.size() >= gVar.e()) {
                ab.yu.ab.yu.b.a("threadPool is full");
                return;
            }
            try {
                int i = this.a;
                this.a = i + 1;
                a aVar = new a(i, gVar);
                this.b.execute(aVar);
                this.c.put(aVar.a(), aVar);
                ab.yu.ab.yu.b.c("increaseThread [%d]", Integer.valueOf(aVar.a()));
            } catch (Exception e) {
                ab.yu.ab.yu.b.d("increaseThread fail=%s", e.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return d() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        int size;
        synchronized (this.c) {
            size = this.c.size();
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        synchronized (this.c) {
            if (d() <= 1) {
                ab.yu.ab.yu.b.d("decreaseThread none");
                return;
            }
            int size = this.c.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                ab.yu.ab.Hx.b valueAt = this.c.valueAt(size);
                if (!valueAt.b()) {
                    valueAt.a(true);
                    this.b.remove(valueAt);
                    ab.yu.ab.yu.b.c("decreaseThread [%d]", Integer.valueOf(valueAt.a()));
                    break;
                }
                size--;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        this.b.shutdown();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i) {
        synchronized (this.c) {
            this.c.remove(i);
            ab.yu.ab.yu.b.c("removeThread[%d],left=%d", Integer.valueOf(i), Integer.valueOf(this.c.size()));
        }
    }
}
