package com.ss.android.ugc.aweme.a;

import android.os.SystemClock;
import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* compiled from: TaskMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class e {
    private static ExecutorService a;
    private Object b;
    private Map<com.ss.android.ugc.aweme.a.b, Object> c;

    /* renamed from: d, reason: collision with root package name */
    private ReentrantLock f196d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TaskMonitor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        private static e a = new e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e a() {
        return a.a;
    }

    private e() {
        this.b = new Object();
        this.f196d = new ReentrantLock();
        this.c = new WeakHashMap();
        a = f.a(h.a(k.SCHEDULED).a(1).a("TaskMonitor").a());
        Log.d("ThreadPool-TaskMonitor", String.format("taskBlockedTimeOut=%d", Long.valueOf(f.a().f())));
        ((ScheduledExecutorService) ZeusTransformUtils.preCheckCast(a, ScheduledExecutorService.class, "com.byted.broadcast.lite")).scheduleAtFixedRate(new b(), f.a().f(), f.a().f(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Object obj, final String str, final int i, final int i2, final long j) {
        final WeakReference weakReference = new WeakReference(obj);
        a.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.a.e.1
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b2 = e.b((WeakReference<Object>) weakReference, str, i, i2, j);
                if (b2 != null) {
                    f.b().a(b2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Object obj, final String str, final int i, final int i2, final long j) {
        final WeakReference weakReference = new WeakReference(obj);
        a.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.a.e.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject b2 = e.b((WeakReference<Object>) weakReference, str, i, i2, j);
                if (b2 != null) {
                    f.b().b(b2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (f.b().d()) {
            a.execute(new Runnable(this, runnable2, threadPoolExecutor, new Exception()) { // from class: com.ss.android.ugc.aweme.a.e.3
                final /* synthetic */ Runnable a;
                final /* synthetic */ ThreadPoolExecutor b;
                final /* synthetic */ Exception c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ e f203d;

                {
                    Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                    this.f203d = this;
                    this.a = runnable3;
                    this.b = threadPoolExecutor;
                    this.c = r6;
                }

                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (ZeusTransformUtils.instanceOf(this.a, com.ss.android.ugc.aweme.a.b.class)) {
                            jSONObject.put("task_name", ((com.ss.android.ugc.aweme.a.b) ZeusTransformUtils.preCheckCast(this.a, com.ss.android.ugc.aweme.a.b.class, "com.byted.broadcast.lite")).a());
                        } else {
                            jSONObject.put("task_name", this.a);
                        }
                        if (ZeusTransformUtils.instanceOf(this.b, com.ss.android.ugc.aweme.a.a.class)) {
                            jSONObject.put("pool_type", ((com.ss.android.ugc.aweme.a.a) ZeusTransformUtils.preCheckCast(this.b, com.ss.android.ugc.aweme.a.a.class, "com.byted.broadcast.lite")).a().name());
                            jSONObject.put("pool_size", this.b.getPoolSize());
                            jSONObject.put("task_stack", l.a((Throwable) this.c));
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    f.b().d(jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject b(WeakReference<Object> weakReference, String str, int i, int i2, long j) {
        String a2;
        Object obj = weakReference.get();
        if (obj == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            a2 = l.a(obj);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (f.a(a2)) {
            return null;
        }
        jSONObject.put("task_name", a2);
        jSONObject.put("pool_type", str);
        jSONObject.put("pool_size", i);
        jSONObject.put("queue_size", i2);
        jSONObject.put("duration", j);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.ss.android.ugc.aweme.a.b bVar) {
        if (f.b().c()) {
            this.f196d.lock();
            try {
                this.c.put(bVar, this.b);
            } finally {
                this.f196d.unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(com.ss.android.ugc.aweme.a.b bVar) {
        if (f.b().c()) {
            this.f196d.lock();
            try {
                this.c.remove(bVar);
            } finally {
                this.f196d.unlock();
            }
        }
    }

    /* compiled from: TaskMonitor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.b().c()) {
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = new ArrayList();
                e.this.f196d.lock();
                try {
                    try {
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (e.this.c.size() <= 0) {
                        return;
                    }
                    Iterator it = e.this.c.entrySet().iterator();
                    while (it.hasNext()) {
                        com.ss.android.ugc.aweme.a.b bVar = (com.ss.android.ugc.aweme.a.b) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey(), com.ss.android.ugc.aweme.a.b.class, "com.byted.broadcast.lite");
                        if (uptimeMillis - bVar.b() >= f.a().f()) {
                            arrayList.add(bVar);
                            it.remove();
                        }
                    }
                    e.this.f196d.unlock();
                    Log.d("ThreadPool-TaskMonitor", "blockedTasks.size: " + arrayList.size());
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        com.ss.android.ugc.aweme.a.b bVar2 = (com.ss.android.ugc.aweme.a.b) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.android.ugc.aweme.a.b.class, "com.byted.broadcast.lite");
                        JSONObject jSONObject = new JSONObject();
                        try {
                            String a = l.a(bVar2.a());
                            if (!f.a(a)) {
                                jSONObject.put("task_name", a);
                                jSONObject.put("pool_type", bVar2.c().a().name());
                                jSONObject.put("pool_size", bVar2.c().getPoolSize());
                                jSONObject.put("queue_size", bVar2.c().getQueue().size());
                                jSONObject.put("duration", uptimeMillis - bVar2.b());
                                if (bVar2.d() != null) {
                                    jSONObject.put("task_stack", l.a(bVar2.d().getStackTrace()));
                                }
                                f.b().c(jSONObject);
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    arrayList.clear();
                } finally {
                    e.this.f196d.unlock();
                }
            }
        }
    }
}
