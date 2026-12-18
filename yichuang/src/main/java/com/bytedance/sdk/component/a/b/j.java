package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.sdk.component.a.b.a_.b_.g;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: ConnectionPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class j {
    static final /* synthetic */ boolean c = true;
    private static final Executor d = new PThreadPoolExecutor(0, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.bytedance.sdk.component.a.b.a_.c_.a("OkHttp ConnectionPool", true));
    final com.bytedance.sdk.component.a.b.a_.b_.d a;
    boolean b;
    private final int e;
    private final long f;
    private final Runnable g;
    private final Deque<com.bytedance.sdk.component.a.b.a_.b_.c> h;

    public j() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public j(int i, long j, TimeUnit timeUnit) {
        this.g = new Runnable() { // from class: com.bytedance.sdk.component.a.b.j.1
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    long a = j.this.a(System.nanoTime());
                    if (a == -1) {
                        return;
                    }
                    if (a > 0) {
                        long j2 = a / 1000000;
                        long j3 = a - (1000000 * j2);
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
        this.a = new com.bytedance.sdk.component.a.b.a_.b_.d();
        this.e = i;
        this.f = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bytedance.sdk.component.a.b.a_.b_.c a(a aVar, com.bytedance.sdk.component.a.b.a_.b_.g gVar, ac acVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        Iterator<com.bytedance.sdk.component.a.b.a_.b_.c> it = this.h.iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.component.a.b.a_.b_.c cVar = (com.bytedance.sdk.component.a.b.a_.b_.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.a.b.a_.b_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar.a(aVar, acVar)) {
                gVar.a(cVar, true);
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Socket a(a aVar, com.bytedance.sdk.component.a.b.a_.b_.g gVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        Iterator<com.bytedance.sdk.component.a.b.a_.b_.c> it = this.h.iterator();
        while (it.hasNext()) {
            com.bytedance.sdk.component.a.b.a_.b_.c cVar = (com.bytedance.sdk.component.a.b.a_.b_.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.a.b.a_.b_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar.a(aVar, null) && cVar.d() && cVar != gVar.b()) {
                return gVar.a(cVar);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.bytedance.sdk.component.a.b.a_.b_.c cVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (!this.b) {
            this.b = true;
            d.execute(this.g);
        }
        this.h.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(com.bytedance.sdk.component.a.b.a_.b_.c cVar) {
        if (!c && !Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (cVar.a || this.e == 0) {
            this.h.remove(cVar);
            return true;
        }
        notifyAll();
        return false;
    }

    long a(long j) {
        synchronized (this) {
            Iterator<com.bytedance.sdk.component.a.b.a_.b_.c> it = this.h.iterator();
            com.bytedance.sdk.component.a.b.a_.b_.c cVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                com.bytedance.sdk.component.a.b.a_.b_.c cVar2 = (com.bytedance.sdk.component.a.b.a_.b_.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.sdk.component.a.b.a_.b_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (a(cVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - cVar2.e;
                    if (j3 > j2) {
                        cVar = cVar2;
                        j2 = j3;
                    }
                }
            }
            long j4 = this.f;
            if (j2 < j4 && i <= this.e) {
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
            com.bytedance.sdk.component.a.b.a_.c_.a(cVar.b());
            return 0L;
        }
    }

    private int a(com.bytedance.sdk.component.a.b.a_.b_.c cVar, long j) {
        List<Reference<com.bytedance.sdk.component.a.b.a_.b_.g>> list = cVar.d;
        int i = 0;
        while (i < list.size()) {
            Reference reference = (Reference) ZeusTransformUtils.preCheckCast(list.get(i), Reference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (reference.get() != null) {
                i++;
            } else {
                com.bytedance.sdk.component.a.b.a_.g.e.b().a("A connection to " + cVar.a().a().a() + " was leaked. Did you forget to close a response body?", ((g.a) ZeusTransformUtils.preCheckCast(reference, g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
                list.remove(i);
                cVar.a = true;
                if (list.isEmpty()) {
                    cVar.e = j - this.f;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
