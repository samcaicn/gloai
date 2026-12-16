package WV;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class C implements InterfaceFutureC1704pz {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final AbstractC2024v e;
    public static final Object f;
    public volatile Object a;
    public volatile C2216y b;
    public volatile B c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [WV.v] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    static {
        ?? r4;
        try {
            r4 = new C2280z(AtomicReferenceFieldUpdater.newUpdater(B.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(B.class, B.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C.class, B.class, "c"), AtomicReferenceFieldUpdater.newUpdater(C.class, C2216y.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C.class, Object.class, "a"));
        } catch (Throwable unused) {
            r4 = new Object();
        }
        e = r4;
        f = new Object();
    }

    public static void c(C c) {
        B b;
        C2216y c2216y;
        C2216y c2216y2;
        C2216y c2216y3;
        do {
            b = c.c;
        } while (!e.c(c, b, B.c));
        while (true) {
            c2216y = null;
            if (b == null) {
                break;
            }
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
            b = b.b;
        }
        do {
            c2216y2 = c.b;
        } while (!e.a(c, c2216y2, C2216y.d));
        while (true) {
            c2216y3 = c2216y;
            c2216y = c2216y2;
            if (c2216y == null) {
                break;
            }
            c2216y2 = c2216y.c;
            c2216y.c = c2216y3;
        }
        while (c2216y3 != null) {
            C2216y c2216y4 = c2216y3.c;
            Runnable runnable = c2216y3.a;
            Executor executor = c2216y3.b;
            try {
                executor.execute(runnable);
            } catch (RuntimeException unused) {
                Objects.toString(runnable);
                Objects.toString(executor);
            }
            c2216y3 = c2216y4;
        }
    }

    public static Object d(Object obj) {
        if (!(obj instanceof C2088w)) {
            if (!(obj instanceof C2152x)) {
                if (obj == f) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((C2152x) obj).a);
        }
        CancellationException cancellationException = ((C2088w) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public static Object e(C c) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = c.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // WV.InterfaceFutureC1704pz
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        C2216y c2216y = this.b;
        C2216y c2216y2 = C2216y.d;
        if (c2216y != c2216y2) {
            C2216y c2216y3 = new C2216y(runnable, executor);
            do {
                c2216y3.c = c2216y;
                if (!e.a(this, c2216y, c2216y3)) {
                    c2216y = this.b;
                } else {
                    return;
                }
            } while (c2216y != c2216y2);
        }
        try {
            executor.execute(runnable);
        } catch (RuntimeException unused) {
            Objects.toString(runnable);
            Objects.toString(executor);
        }
    }

    public final void b(StringBuilder sb) {
        String valueOf;
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(e2);
            }
            sb.append(valueOf);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C2088w c2088w;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                c2088w = new C2088w(z, new CancellationException("Future.cancel() was called."));
            } else if (z) {
                c2088w = C2088w.b;
            } else {
                c2088w = C2088w.c;
            }
            if (e.b(this, obj, c2088w)) {
                c(this);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String f() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    public final void g(B b) {
        b.a = null;
        while (true) {
            B b2 = this.c;
            if (b2 != B.c) {
                B b3 = null;
                while (b2 != null) {
                    B b4 = b2.b;
                    if (b2.a != null) {
                        b3 = b2;
                    } else if (b3 != null) {
                        b3.b = b4;
                        if (b3.a == null) {
                            break;
                        }
                    } else if (!e.c(this, b2, b4)) {
                        break;
                    }
                    b2 = b4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.a;
            if (obj != null) {
                return d(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                B b = this.c;
                B b2 = B.c;
                if (b != b2) {
                    B b3 = new B();
                    do {
                        AbstractC2024v abstractC2024v = e;
                        abstractC2024v.d(b3, b);
                        if (abstractC2024v.c(this, b, b3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return d(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    g(b3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(b3);
                        } else {
                            b = this.c;
                        }
                    } while (b != b2);
                }
                return d(this.a);
            }
            while (nanos > 0) {
                Object obj3 = this.a;
                if (obj3 != null) {
                    return d(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String c = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String a = AbstractC1960u.a(str, " (plus ");
                long j2 = -nanos;
                long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(convert);
                boolean z = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str2 = a + convert + " " + lowerCase;
                    if (z) {
                        str2 = AbstractC1960u.a(str2, ",");
                    }
                    a = AbstractC1960u.a(str2, " ");
                }
                if (z) {
                    a = a + nanos2 + " nanoseconds ";
                }
                str = AbstractC1960u.a(a, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(AbstractC1960u.a(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(AbstractC1960u.b(str, " for ", c));
        }
        throw new InterruptedException();
    }

    public boolean h(Throwable th) {
        th.getClass();
        if (e.b(this, null, new C2152x(th))) {
            c(this);
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.a instanceof C2088w;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof C2088w) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                str = f();
            } catch (RuntimeException e2) {
                str = "Exception thrown from implementation: " + e2.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return d(obj2);
            }
            B b = this.c;
            B b2 = B.c;
            if (b != b2) {
                B b3 = new B();
                do {
                    AbstractC2024v abstractC2024v = e;
                    abstractC2024v.d(b3, b);
                    if (abstractC2024v.c(this, b, b3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(b3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return d(obj);
                    }
                    b = this.c;
                } while (b != b2);
            }
            return d(this.a);
        }
        throw new InterruptedException();
    }
}
