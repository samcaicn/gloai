package glide;

import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.z_;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: Dispatcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class n {
    private int a;
    private int b;

    @Nullable
    private Runnable c;

    /* renamed from: d, reason: collision with root package name */
    @Nullable
    private ExecutorService f1579d;

    /* renamed from: e, reason: collision with root package name */
    private final Deque<z.a> f1580e;

    /* renamed from: f, reason: collision with root package name */
    private final Deque<z.a> f1581f;

    /* renamed from: g, reason: collision with root package name */
    private final Deque<z> f1582g;

    public n(ExecutorService executorService) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        this.a = 64;
        this.b = 5;
        this.f1580e = new ArrayDeque();
        this.f1581f = new ArrayDeque();
        this.f1582g = new ArrayDeque();
        this.f1579d = executorService2;
    }

    public n() {
        this.a = 64;
        this.b = 5;
        this.f1580e = new ArrayDeque();
        this.f1581f = new ArrayDeque();
        this.f1582g = new ArrayDeque();
    }

    public synchronized ExecutorService a() {
        if (this.f1579d == null) {
            this.f1579d = new PThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), glide.a_.c_.a("OkHttp Dispatcher", false));
        }
        return this.f1579d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(z.a aVar) {
        if (this.f1581f.size() < this.a && c(aVar) < this.b) {
            this.f1581f.add(aVar);
            a().execute(aVar);
        } else {
            this.f1580e.add(aVar);
        }
    }

    public synchronized void b() {
        Iterator<z.a> it = this.f1580e.iterator();
        while (it.hasNext()) {
            ((z.a) ZeusTransformUtils.preCheckCast(it.next(), z.a.class, "com.byted.broadcast.lite")).b().c();
        }
        Iterator<z.a> it2 = this.f1581f.iterator();
        while (it2.hasNext()) {
            ((z.a) ZeusTransformUtils.preCheckCast(it2.next(), z.a.class, "com.byted.broadcast.lite")).b().c();
        }
        Iterator<z> it3 = this.f1582g.iterator();
        while (it3.hasNext()) {
            ((z) ZeusTransformUtils.preCheckCast(it3.next(), z.class, "com.byted.broadcast.lite")).c();
        }
    }

    private void f() {
        if (this.f1581f.size() < this.a && !this.f1580e.isEmpty()) {
            Iterator<z.a> it = this.f1580e.iterator();
            while (it.hasNext()) {
                z.a aVar = (z.a) ZeusTransformUtils.preCheckCast(it.next(), z.a.class, "com.byted.broadcast.lite");
                if (c(aVar) < this.b) {
                    it.remove();
                    this.f1581f.add(aVar);
                    a().execute(aVar);
                }
                if (this.f1581f.size() >= this.a) {
                    return;
                }
            }
        }
    }

    private int c(z.a aVar) {
        Iterator<z.a> it = this.f1581f.iterator();
        int i = 0;
        while (it.hasNext()) {
            z.a aVar2 = (z.a) ZeusTransformUtils.preCheckCast(it.next(), z.a.class, "com.byted.broadcast.lite");
            if (!aVar2.b().f1614d && aVar2.a().equals(aVar.a())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(z zVar) {
        this.f1582g.add(zVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(z.a aVar) {
        a(this.f1581f, aVar, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(z zVar) {
        a(this.f1582g, zVar, false);
    }

    private <T> void a(Deque<T> deque, T t, boolean z) {
        int e2;
        Runnable runnable;
        Deque deque2 = (Deque) ZeusTransformUtils.wrapperContextForParams(deque, Deque.class, "com.byted.broadcast.lite");
        synchronized (this) {
            if (!deque2.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            if (z) {
                f();
            }
            e2 = e();
            runnable = this.c;
        }
        if (e2 != 0 || runnable == null) {
            return;
        }
        runnable.run();
    }

    public synchronized List<e> c() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<z.a> it = this.f1580e.iterator();
        while (it.hasNext()) {
            arrayList.add(((z.a) ZeusTransformUtils.preCheckCast(it.next(), z.a.class, "com.byted.broadcast.lite")).b());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized List<e> d() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f1582g);
        Iterator<z.a> it = this.f1581f.iterator();
        while (it.hasNext()) {
            arrayList.add(((z.a) ZeusTransformUtils.preCheckCast(it.next(), z.a.class, "com.byted.broadcast.lite")).b());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int e() {
        return this.f1581f.size() + this.f1582g.size();
    }
}
