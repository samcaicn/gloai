package WV;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractRunnableC1125gx extends AtomicReference implements Runnable {
    public static final RunnableC1060fx a = new Object();
    public static final RunnableC1060fx b = new Object();

    public abstract void a(Throwable th);

    public abstract void b(Object obj);

    public final void c() {
        RunnableC1060fx runnableC1060fx = b;
        RunnableC1060fx runnableC1060fx2 = a;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            RunnableC0995ex runnableC0995ex = new RunnableC0995ex(this);
            RunnableC0995ex.a(runnableC0995ex, Thread.currentThread());
            if (compareAndSet(runnable, runnableC0995ex)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(runnableC1060fx2)) == runnableC1060fx) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    public abstract boolean d();

    public abstract Object e();

    public abstract String f();

    public final void g(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC0995ex runnableC0995ex = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof RunnableC0995ex;
            RunnableC1060fx runnableC1060fx = b;
            if (!z2 && runnable != runnableC1060fx) {
                break;
            }
            if (z2) {
                runnableC0995ex = (RunnableC0995ex) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == runnableC1060fx || compareAndSet(runnable, runnableC1060fx)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(runnableC0995ex);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            boolean d = d();
            RunnableC1060fx runnableC1060fx = a;
            if (!d) {
                try {
                    obj = e();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, runnableC1060fx)) {
                            g(currentThread);
                        }
                        if (!d) {
                            a(th);
                            return;
                        }
                        return;
                    } finally {
                        if (!compareAndSet(currentThread, runnableC1060fx)) {
                            g(currentThread);
                        }
                        if (!d) {
                            b(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == a) {
            str = "running=[DONE]";
        } else if (runnable instanceof RunnableC0995ex) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = AbstractC1915tH.a("running=[RUNNING ON ", ((Thread) runnable).getName(), "]");
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return AbstractC1960u.b(str, ", ", f());
    }
}
