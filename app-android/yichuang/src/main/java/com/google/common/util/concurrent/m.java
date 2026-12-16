package com.google.common.util.concurrent;

import WV.AbstractC0385Ow;
import WV.AbstractC1960u;
import WV.C0102Dy;
import WV.EnumC0295Lj;
import WV.InterfaceFutureC1704pz;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class m extends AbstractC0385Ow implements InterfaceFutureC1704pz {
    static final boolean a;
    static final C0102Dy b;
    private static final a c;
    private static final Object d;
    private volatile e listeners;
    private volatile Object value;
    private volatile l waiters;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.Dy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.common.util.concurrent.a] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    static {
        boolean z;
        ?? r1;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        a = z;
        b = new Object();
        Object e = null;
        try {
            try {
                r1 = new Object();
            } catch (Error | Exception e2) {
                e = e2;
                r1 = new Object();
            }
        } catch (Error | Exception unused2) {
            r1 = new Object();
        }
        c = r1;
        if (e != null) {
            b.getClass();
        }
        d = new Object();
    }

    public static void m(m mVar, boolean z) {
        e eVar = null;
        while (true) {
            mVar.getClass();
            for (l e = c.e(mVar, l.a); e != null; e = e.next) {
                Thread thread = e.thread;
                if (thread != null) {
                    e.thread = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z) {
                mVar.q();
                z = false;
            }
            mVar.k();
            e eVar2 = eVar;
            e d2 = c.d(mVar, e.c);
            e eVar3 = eVar2;
            while (d2 != null) {
                e eVar4 = d2.next;
                d2.next = eVar3;
                eVar3 = d2;
                d2 = eVar4;
            }
            while (eVar3 != null) {
                eVar = eVar3.next;
                Runnable runnable = eVar3.a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    mVar = fVar.a;
                    if (mVar.value == fVar) {
                        if (c.b(mVar, fVar, o(fVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = eVar3.b;
                    Objects.requireNonNull(executor);
                    try {
                        executor.execute(runnable);
                    } catch (Exception unused) {
                        b.getClass();
                        String.valueOf(runnable);
                        String.valueOf(executor);
                    }
                }
                eVar3 = eVar;
            }
            return;
        }
    }

    public static Object n(Object obj) {
        if (!(obj instanceof c)) {
            if (!(obj instanceof d)) {
                if (obj == d) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((d) obj).a);
        }
        Throwable th = ((c) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(th);
        throw cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object o(InterfaceFutureC1704pz interfaceFutureC1704pz) {
        Throwable b2;
        if (interfaceFutureC1704pz instanceof h) {
            Object obj = ((m) interfaceFutureC1704pz).value;
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.a) {
                    obj = cVar.b != null ? new c(false, cVar.b) : c.d;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        }
        if ((interfaceFutureC1704pz instanceof AbstractC0385Ow) && (b2 = ((AbstractC0385Ow) interfaceFutureC1704pz).b()) != null) {
            return new d(b2);
        }
        boolean isCancelled = interfaceFutureC1704pz.isCancelled();
        if ((!a) & isCancelled) {
            c cVar2 = c.d;
            Objects.requireNonNull(cVar2);
            return cVar2;
        }
        try {
            Object p = p(interfaceFutureC1704pz);
            if (isCancelled) {
                return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC1704pz))));
            }
            if (p == null) {
                return d;
            }
            return p;
        } catch (Error | Exception e) {
            return new d(e);
        } catch (CancellationException e2) {
            if (!isCancelled) {
                return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC1704pz)), e2));
            }
            return new c(false, e2);
        } catch (ExecutionException e3) {
            if (isCancelled) {
                return new c(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC1704pz)), e3));
            }
            return new d(e3.getCause());
        }
    }

    public static Object p(InterfaceFutureC1704pz interfaceFutureC1704pz) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = interfaceFutureC1704pz.get();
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
    public void a(Runnable runnable, Executor executor) {
        e eVar;
        if (!isDone() && (eVar = this.listeners) != e.c) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.next = eVar;
                if (!c.a(this, eVar, eVar2)) {
                    eVar = this.listeners;
                } else {
                    return;
                }
            } while (eVar != e.c);
        }
        try {
            executor.execute(runnable);
        } catch (Exception unused) {
            b.getClass();
            String.valueOf(runnable);
            String.valueOf(executor);
        }
    }

    @Override // WV.AbstractC0385Ow
    public final Throwable b() {
        if (this instanceof h) {
            Object obj = this.value;
            if (obj instanceof d) {
                return ((d) obj).a;
            }
            return null;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        boolean z2;
        c cVar;
        boolean z3;
        Object obj = this.value;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | (obj instanceof f))) {
            return false;
        }
        if (a) {
            cVar = new c(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                cVar = c.c;
            } else {
                cVar = c.d;
            }
            Objects.requireNonNull(cVar);
        }
        boolean z4 = false;
        while (true) {
            if (c.b(this, obj, cVar)) {
                m(this, z);
                if (!(obj instanceof f)) {
                    break;
                }
                InterfaceFutureC1704pz interfaceFutureC1704pz = ((f) obj).b;
                if (interfaceFutureC1704pz instanceof h) {
                    this = (m) interfaceFutureC1704pz;
                    obj = this.value;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof f)) {
                        break;
                    }
                    z4 = true;
                } else {
                    interfaceFutureC1704pz.cancel(z);
                    break;
                }
            } else {
                obj = this.value;
                if (!(obj instanceof f)) {
                    return z4;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.value;
            if ((obj != null) & (!(obj instanceof f))) {
                return n(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                l lVar = this.waiters;
                if (lVar != l.a) {
                    l lVar2 = new l();
                    do {
                        c.f(lVar2, lVar);
                        if (c.c(this, lVar, lVar2)) {
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.value;
                                    if ((obj2 != null) & (!(obj2 instanceof f))) {
                                        return n(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    t(lVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            t(lVar2);
                        } else {
                            lVar = this.waiters;
                        }
                    } while (lVar != l.a);
                }
                Object obj3 = this.value;
                Objects.requireNonNull(obj3);
                return n(obj3);
            }
            while (nanos > 0) {
                Object obj4 = this.value;
                if ((obj4 != null) & (!(obj4 instanceof f))) {
                    return n(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String mVar = toString();
            String obj5 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj5.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String a2 = AbstractC1960u.a(str, " (plus ");
                long j2 = -nanos;
                long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
                long nanos2 = j2 - timeUnit.toNanos(convert);
                boolean z = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str2 = a2 + convert + " " + lowerCase;
                    if (z) {
                        str2 = AbstractC1960u.a(str2, ",");
                    }
                    a2 = AbstractC1960u.a(str2, " ");
                }
                if (z) {
                    a2 = a2 + nanos2 + " nanoseconds ";
                }
                str = AbstractC1960u.a(a2, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(AbstractC1960u.a(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(AbstractC1960u.b(str, " for ", mVar));
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.value instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        boolean z;
        if (this.value != null) {
            z = true;
        } else {
            z = false;
        }
        return (!(r2 instanceof f)) & z;
    }

    public final void j(StringBuilder sb) {
        try {
            Object p = p(this);
            sb.append("SUCCESS, result=[");
            l(sb, p);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final void l(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public final void r(Future future) {
        boolean z;
        if (future != null) {
            z = true;
        } else {
            z = false;
        }
        if (z & isCancelled()) {
            future.cancel(x());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String s() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    public final void t(l lVar) {
        lVar.thread = null;
        while (true) {
            l lVar2 = this.waiters;
            if (lVar2 != l.a) {
                l lVar3 = null;
                while (lVar2 != null) {
                    l lVar4 = lVar2.next;
                    if (lVar2.thread != null) {
                        lVar3 = lVar2;
                    } else if (lVar3 != null) {
                        lVar3.next = lVar4;
                        if (lVar3.thread == null) {
                            break;
                        }
                    } else if (!c.c(this, lVar2, lVar4)) {
                        break;
                    }
                    lVar2 = lVar4;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009b, code lost:
    
        if (r3.isEmpty() != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "com.google.common.util.concurrent."
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L21
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            goto L2c
        L21:
            java.lang.Class r1 = r6.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
        L2c:
            r1 = 64
            r0.append(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = "[status="
            r0.append(r1)
            boolean r1 = r6.isCancelled()
            java.lang.String r2 = "]"
            if (r1 == 0) goto L50
            java.lang.String r6 = "CANCELLED"
            r0.append(r6)
            goto Lc9
        L50:
            boolean r1 = r6.isDone()
            if (r1 == 0) goto L5b
            r6.j(r0)
            goto Lc9
        L5b:
            int r1 = r0.length()
            java.lang.String r3 = "PENDING"
            r0.append(r3)
            java.lang.Object r3 = r6.value
            boolean r4 = r3 instanceof com.google.common.util.concurrent.f
            java.lang.String r5 = "Exception thrown from implementation: "
            if (r4 == 0) goto L91
            java.lang.String r4 = ", setFuture=["
            r0.append(r4)
            com.google.common.util.concurrent.f r3 = (com.google.common.util.concurrent.f) r3
            WV.pz r3 = r3.b
            if (r3 != r6) goto L7f
            java.lang.String r3 = "this future"
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L8d
        L7d:
            r3 = move-exception
            goto L83
        L7f:
            r0.append(r3)     // Catch: java.lang.Throwable -> L7d
            goto L8d
        L83:
            r0.append(r5)
            java.lang.Class r3 = r3.getClass()
            r0.append(r3)
        L8d:
            r0.append(r2)
            goto Lb9
        L91:
            java.lang.String r3 = r6.s()     // Catch: java.lang.Throwable -> L9f
            if (r3 == 0) goto L9d
            boolean r4 = r3.isEmpty()     // Catch: java.lang.Throwable -> L9f
            if (r4 == 0) goto Lac
        L9d:
            r3 = 0
            goto Lac
        L9f:
            r3 = move-exception
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r5.concat(r3)
        Lac:
            if (r3 == 0) goto Lb9
            java.lang.String r4 = ", info=["
            r0.append(r4)
            r0.append(r3)
            r0.append(r2)
        Lb9:
            boolean r3 = r6.isDone()
            if (r3 == 0) goto Lc9
            int r3 = r0.length()
            r0.delete(r1, r3)
            r6.j(r0)
        Lc9:
            r0.append(r2)
            java.lang.String r6 = r0.toString()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.m.toString():java.lang.String");
    }

    public boolean u(Object obj) {
        if (obj == null) {
            obj = d;
        }
        if (!c.b(this, null, obj)) {
            return false;
        }
        m(this, false);
        return true;
    }

    public boolean v(Throwable th) {
        if (!c.b(this, null, new d(th))) {
            return false;
        }
        m(this, false);
        return true;
    }

    public boolean w(InterfaceFutureC1704pz interfaceFutureC1704pz) {
        d dVar;
        Object obj = this.value;
        if (obj == null) {
            if (interfaceFutureC1704pz.isDone()) {
                if (c.b(this, null, o(interfaceFutureC1704pz))) {
                    m(this, false);
                    return true;
                }
                return false;
            }
            f fVar = new f(this, interfaceFutureC1704pz);
            if (c.b(this, null, fVar)) {
                try {
                    interfaceFutureC1704pz.a(fVar, EnumC0295Lj.a);
                    return true;
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Error | Exception unused) {
                        dVar = d.b;
                    }
                    c.b(this, fVar, dVar);
                    return true;
                }
            }
            obj = this.value;
        }
        if (obj instanceof c) {
            interfaceFutureC1704pz.cancel(((c) obj).a);
        }
        return false;
    }

    public final boolean x() {
        Object obj = this.value;
        if ((obj instanceof c) && ((c) obj).a) {
            return true;
        }
        return false;
    }

    public void k() {
    }

    public void q() {
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.value;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return n(obj2);
            }
            l lVar = this.waiters;
            if (lVar != l.a) {
                l lVar2 = new l();
                do {
                    c.f(lVar2, lVar);
                    if (c.c(this, lVar, lVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.value;
                            } else {
                                t(lVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return n(obj);
                    }
                    lVar = this.waiters;
                } while (lVar != l.a);
            }
            Object obj3 = this.value;
            Objects.requireNonNull(obj3);
            return n(obj3);
        }
        throw new InterruptedException();
    }
}
