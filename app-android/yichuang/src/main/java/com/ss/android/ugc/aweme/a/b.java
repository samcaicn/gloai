package com.ss.android.ugc.aweme.a;

import android.os.SystemClock;
import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DelegateRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements Comparable, Runnable {
    private Runnable a;
    private a b;
    private long c = SystemClock.uptimeMillis();

    /* renamed from: d, reason: collision with root package name */
    private Thread f191d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Runnable runnable, a aVar) {
        this.a = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        this.b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Runnable a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long b() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a c() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int i;
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            this.f191d = Thread.currentThread();
            Object obj = null;
            if (l.b(this.a) && (f.b().a() || f.b().b())) {
                obj = (Callable) ZeusTransformUtils.preCheckCast(l.d(this.a), Callable.class, "com.byted.broadcast.lite");
            }
            e.a().a(this);
            long j = uptimeMillis - this.c;
            if (j < f.a().d() || !f.b().a()) {
                str = "ThreadPool-DelegateRunnable";
                i = 3;
            } else {
                Log.w("ThreadPool-DelegateRunnable", String.format("Task<%s> target=%s dispatch time cost: %d ms", Thread.currentThread().getName(), this.a, Long.valueOf(j)));
                str = "ThreadPool-DelegateRunnable";
                i = 3;
                e.a().a(obj != null ? obj : this.a, this.b.a().name(), this.b.getPoolSize(), this.b.getQueue().size(), j);
            }
            this.a.run();
            long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
            if (uptimeMillis2 >= f.a().e() && f.b().b()) {
                Object[] objArr = new Object[i];
                objArr[0] = Thread.currentThread().getName();
                objArr[1] = this.a;
                objArr[2] = Long.valueOf(uptimeMillis2);
                Log.w(str, String.format("Task<%s> target=%s execute cost %d ms !!!", objArr));
                e a = e.a();
                if (obj == null) {
                    obj = this.a;
                }
                a.b(obj, this.b.a().name(), this.b.getPoolSize(), this.b.getQueue().size(), uptimeMillis2);
            }
        } finally {
            e.a().b(this);
        }
    }

    public Thread d() {
        return this.f191d;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (ZeusTransformUtils.instanceOf(this.a, Comparable.class) && ZeusTransformUtils.instanceOf(obj, b.class)) {
            return ((Comparable) ZeusTransformUtils.preCheckCast(this.a, Comparable.class, "com.byted.broadcast.lite")).compareTo(((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).a());
        }
        return 0;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean equals(Object obj) {
        return ZeusTransformUtils.instanceOf(obj, b.class) && this.a.equals(((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite")).a());
    }
}
