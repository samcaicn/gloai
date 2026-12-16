package WV;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ni, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0345Ni extends AbstractC0271Kl implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final RunnableC0345Ni h;
    public static final long i;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.Kl, WV.Ni, WV.Ll] */
    static {
        Long l;
        ?? abstractC0271Kl = new AbstractC0271Kl();
        h = abstractC0271Kl;
        abstractC0271Kl.s(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        i = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // WV.AbstractC0297Ll
    public final Thread n() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(RunnableC0345Ni.class.getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
            return thread;
        }
        return thread2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        boolean x;
        DU.a.set(this);
        try {
            synchronized (this) {
                int i2 = debugStatus;
                if (i2 != 2 && i2 != 3) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    if (!x) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long y = y();
                    if (y == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = i + nanoTime;
                        }
                        long j2 = j - nanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            z();
                            if (!x()) {
                                n();
                                return;
                            }
                            return;
                        }
                        if (y > j2) {
                            y = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (y > 0) {
                        int i3 = debugStatus;
                        if (i3 != 2 && i3 != 3) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            _thread = null;
                            z();
                            if (!x()) {
                                n();
                                return;
                            }
                            return;
                        }
                        LockSupport.parkNanos(this, y);
                    }
                }
            }
        } finally {
            _thread = null;
            z();
            if (!x()) {
                n();
            }
        }
    }

    @Override // WV.AbstractC0271Kl, WV.AbstractC0297Ll
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // WV.AbstractC0271Kl
    public final void w(Runnable runnable) {
        if (debugStatus != 4) {
            super.w(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void z() {
        boolean z;
        int i2 = debugStatus;
        if (i2 != 2 && i2 != 3) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return;
        }
        debugStatus = 3;
        AbstractC0271Kl.e.set(this, null);
        AbstractC0271Kl.f.set(this, null);
        notifyAll();
    }
}
