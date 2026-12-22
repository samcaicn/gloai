package f;

import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.ss.ttm.player.C;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.a_.b_.g;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: ConnectionPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class j {
    static final /* synthetic */ boolean c = true;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f1566d = new PThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), f.a_.c_.a("OkHttp ConnectionPool", true));
    final f.a_.b_.d a;
    boolean b;

    /* renamed from: e, reason: collision with root package name */
    private final int f1567e;

    /* renamed from: f, reason: collision with root package name */
    private final long f1568f;

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f1569g;
    private final Deque<f.a_.b_.c> h;

    public j() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public j(int i, long j, TimeUnit timeUnit) {
        this.f1569g = new Runnable() { // from class: f.j_.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long a = j.this.a(System.nanoTime());
                    if (a == -1) {
                        return;
                    }
                    if (a > 0) {
                        long j2 = a / C.MICROS_PER_SECOND;
                        long j3 = a - (C.MICROS_PER_SECOND * j2);
                        synchronized (j.this) {
                            try {
                                j.this.wait(j2, (int) j3);
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        };
        this.h = new ArrayDeque();
        this.a = new f.a_.b_.d();
        this.f1567e = i;
        this.f1568f = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public f.a_.b_.c a(a aVar, f.a_.b_.g gVar, ae aeVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        Iterator<f.a_.b_.c> it = this.h.iterator();
        while (it.hasNext()) {
            f.a_.b_.c cVar = (f.a_.b_.c) ZeusTransformUtils.preCheckCast(it.next(), f.a_.b_.c.class, "com.byted.broadcast.lite");
            if (cVar.a(aVar, aeVar)) {
                gVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public Socket a(a aVar, f.a_.b_.g gVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        Iterator<f.a_.b_.c> it = this.h.iterator();
        while (it.hasNext()) {
            f.a_.b_.c cVar = (f.a_.b_.c) ZeusTransformUtils.preCheckCast(it.next(), f.a_.b_.c.class, "com.byted.broadcast.lite");
            if (cVar.a(aVar, null) && cVar.e() && cVar != gVar.c()) {
                return gVar.a(cVar);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(f.a_.b_.c cVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.b) {
            this.b = true;
            f1566d.execute(this.f1569g);
        }
        this.h.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(f.a_.b_.c cVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (cVar.a || this.f1567e == 0) {
            this.h.remove(cVar);
            return true;
        }
        notifyAll();
        return false;
    }

    long a(long j) {
        synchronized (this) {
            Iterator<f.a_.b_.c> it = this.h.iterator();
            f.a_.b_.c cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                f.a_.b_.c cVar2 = (f.a_.b_.c) ZeusTransformUtils.preCheckCast(it.next(), f.a_.b_.c.class, "com.byted.broadcast.lite");
                if (a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.f1410e;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            long j4 = this.f1568f;
            if (j2 < j4 && i <= this.f1567e) {
                if (i > 0) {
                    return j4 - j2;
                }
                if (i2 > 0) {
                    return j4;
                }
                this.b = false;
                return -1L;
            }
            this.h.remove(cVar);
            f.a_.c_.a(cVar.b());
            return 0L;
        }
    }

    private int a(f.a_.b_.c cVar, long j) {
        List<Reference<f.a_.b_.g>> list = cVar.f1409d;
        int i = 0;
        while (i < list.size()) {
            Reference reference = (Reference) ZeusTransformUtils.preCheckCast(list.get(i), Reference.class, "com.byted.broadcast.lite");
            if (reference.get() != null) {
                i++;
            } else {
                f.a_.g.f.c().a("A connection to " + cVar.a().a().a() + " was leaked. Did you forget to close a response body?", ((g.a) ZeusTransformUtils.preCheckCast(reference, g.a.class, "com.byted.broadcast.lite")).a);
                list.remove(i);
                cVar.a = true;
                if (list.isEmpty()) {
                    cVar.f1410e = j - this.f1568f;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
