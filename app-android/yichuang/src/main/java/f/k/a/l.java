package f.k.a;

import com.danikula.videocache.InterruptedProxyCacheException;
import com.danikula.videocache.ProxyCacheException;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ProxyCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l {
    public static final q.e.b i = q.e.c.i("ProxyCache");
    public final n a;
    public final f.k.a.a b;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicInteger f1415e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Thread f1416f;
    public volatile boolean g;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1413c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final Object f1414d = new Object();
    public volatile int h = -1;

    /* compiled from: ProxyCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.k();
        }
    }

    public l(n nVar, f.k.a.a aVar) {
        k.d(nVar);
        this.a = nVar;
        k.d(aVar);
        this.b = aVar;
        this.f1415e = new AtomicInteger();
    }

    public final void b() {
        int i2 = this.f1415e.get();
        if (i2 < 1) {
            return;
        }
        this.f1415e.set(0);
        throw new ProxyCacheException("Error reading source " + i2 + " times");
    }

    public final void c() {
        try {
            this.a.close();
        } catch (ProxyCacheException e2) {
            h(new ProxyCacheException("Error closing source " + this.a, e2));
        }
    }

    public final boolean d() {
        return Thread.currentThread().isInterrupted() || this.g;
    }

    public final void e(long j, long j2) {
        f(j, j2);
        synchronized (this.f1413c) {
            this.f1413c.notifyAll();
        }
    }

    public void f(long j, long j2) {
        int i2 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1)) == 0 ? 100 : (int) ((((float) j) / ((float) j2)) * 100.0f);
        boolean z = i2 != this.h;
        if ((j2 >= 0) && z) {
            g(i2);
        }
        this.h = i2;
    }

    public void g(int i2) {
        throw null;
    }

    public final void h(Throwable th) {
        if (th instanceof InterruptedProxyCacheException) {
            i.debug("ProxyCache is interrupted");
        } else {
            i.error("ProxyCache error", th);
        }
    }

    public final void i() {
        this.h = 100;
        g(this.h);
    }

    public int j(byte[] bArr, long j, int i2) {
        m.a(bArr, j, i2);
        while (!this.b.isCompleted() && this.b.available() < i2 + j && !this.g) {
            l();
            o();
            b();
        }
        int b2 = this.b.b(bArr, j, i2);
        if (this.b.isCompleted() && this.h != 100) {
            this.h = 100;
            g(100);
        }
        return b2;
    }

    public final void k() {
        long j = -1;
        long j2 = 0;
        try {
            j2 = this.b.available();
            this.a.a(j2);
            j = this.a.length();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = this.a.read(bArr);
                if (read != -1) {
                    synchronized (this.f1414d) {
                        if (d()) {
                            return;
                        } else {
                            this.b.a(bArr, read);
                        }
                    }
                    j2 += read;
                    e(j2, j);
                } else {
                    n();
                    i();
                    break;
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public final synchronized void l() {
        boolean z = (this.f1416f == null || this.f1416f.getState() == Thread.State.TERMINATED) ? false : true;
        if (!this.g && !this.b.isCompleted() && !z) {
            this.f1416f = new Thread(new b(), "Source reader for " + this.a);
            this.f1416f.start();
        }
    }

    public void m() {
        synchronized (this.f1414d) {
            i.debug("Shutdown proxy for " + this.a);
            try {
                this.g = true;
                if (this.f1416f != null) {
                    this.f1416f.interrupt();
                }
                this.b.close();
            } catch (ProxyCacheException e2) {
                h(e2);
            }
        }
    }

    public final void n() {
        synchronized (this.f1414d) {
            if (!d() && this.b.available() == this.a.length()) {
                this.b.complete();
            }
        }
    }

    public final void o() {
        synchronized (this.f1413c) {
            try {
                try {
                    this.f1413c.wait(1000L);
                } catch (InterruptedException e2) {
                    throw new ProxyCacheException("Waiting source data is interrupted!", e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
