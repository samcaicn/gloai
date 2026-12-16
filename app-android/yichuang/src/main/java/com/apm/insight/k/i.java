package com.apm.insight.k;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.apm.insight.Npth;
import com.apm.insight.runtime.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<Object, ConcurrentLinkedQueue<com.apm.insight.entity.c>> f699a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private static final HashMap<Object, HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> f700b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static volatile i f701c;
    private volatile boolean e = false;
    private Runnable f = new Runnable() { // from class: com.apm.insight.k.i.1
        @Override // java.lang.Runnable
        public void run() {
            if (Npth.isStopUpload()) {
                return;
            }
            if (!i.f700b.isEmpty() && com.apm.insight.runtime.p.e()) {
                i.f();
            }
            i.this.c();
            i.this.d.a(i.this.f, 30000L);
        }
    };
    private final v d = com.apm.insight.runtime.q.b();

    private i() {
    }

    public static i a() {
        if (f701c == null) {
            synchronized (i.class) {
                if (f701c == null) {
                    f701c = new i();
                }
            }
        }
        return f701c;
    }

    public static void a(com.apm.insight.entity.c cVar) {
        a(com.apm.insight.f.a(), cVar);
    }

    public static void a(final Object obj, final com.apm.insight.entity.c cVar) {
        Handler a2 = com.apm.insight.runtime.q.b().a();
        if (a2 == null || a2.getLooper() != Looper.myLooper()) {
            com.apm.insight.runtime.q.b().a(new Runnable() { // from class: com.apm.insight.k.i.2
                @Override // java.lang.Runnable
                public void run() {
                    i.a(obj, cVar);
                }
            });
            return;
        }
        if (obj == null) {
            obj = com.apm.insight.f.a();
        }
        if (!com.apm.insight.runtime.p.e()) {
            com.apm.insight.l.q.a("EventUploadQueue", "enqueue before init.");
            c(obj, cVar);
            return;
        }
        if (!com.apm.insight.runtime.a.a(obj)) {
            a.b();
        }
        f();
        String str = null;
        try {
            str = cVar.h().getString("log_type");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (TextUtils.isEmpty(str) || !com.apm.insight.runtime.a.a(obj, str)) {
            com.apm.insight.l.q.a("EventUploadQueue", "logType " + str + " not sampled");
            return;
        }
        com.apm.insight.l.q.a("EventUploadQueue", "logType " + str + " enqueued");
        b(obj, cVar);
    }

    private static void b(Object obj, com.apm.insight.entity.c cVar) {
        ConcurrentHashMap<Object, ConcurrentLinkedQueue<com.apm.insight.entity.c>> concurrentHashMap;
        ConcurrentLinkedQueue<com.apm.insight.entity.c> concurrentLinkedQueue;
        synchronized (obj) {
            concurrentHashMap = f699a;
            concurrentLinkedQueue = (ConcurrentLinkedQueue) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(obj), ConcurrentLinkedQueue.class, "com.byted.broadcast.lite");
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                concurrentHashMap.put(obj, concurrentLinkedQueue);
            }
        }
        concurrentLinkedQueue.add(cVar);
        int size = concurrentHashMap.size();
        boolean z = size >= 30;
        com.apm.insight.l.q.b("[enqueue] size=" + size);
        if (z) {
            g();
        }
    }

    private static void c(Object obj, com.apm.insight.entity.c cVar) {
        ConcurrentLinkedQueue<com.apm.insight.entity.c> concurrentLinkedQueue;
        try {
            String string = cVar.h().getString("log_type");
            HashMap<Object, HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> hashMap = f700b;
            synchronized (hashMap) {
                HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>> hashMap2 = (HashMap) ZeusTransformUtils.preCheckCast(hashMap.get(string), HashMap.class, "com.byted.broadcast.lite");
                if (hashMap2 == null) {
                    hashMap2 = new HashMap<>();
                    hashMap.put(obj, hashMap2);
                }
                concurrentLinkedQueue = (ConcurrentLinkedQueue) ZeusTransformUtils.preCheckCast(hashMap2.get(string), ConcurrentLinkedQueue.class, "com.byted.broadcast.lite");
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                    hashMap2.put(string, concurrentLinkedQueue);
                }
            }
            concurrentLinkedQueue.add(cVar);
            if (concurrentLinkedQueue.size() > 100) {
                concurrentLinkedQueue.poll();
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f() {
        HashMap hashMap;
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> hashMap2 = f700b;
        synchronized (hashMap2) {
            hashMap = new HashMap(hashMap2);
            hashMap2.clear();
        }
        if (!com.apm.insight.runtime.a.b()) {
            com.apm.insight.l.q.a("EventUploadQueue", "ApmConfig not inited, clear cache.");
            return;
        }
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            Iterator it2 = ((HashMap) ZeusTransformUtils.preCheckCast(entry.getValue(), HashMap.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite");
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) ZeusTransformUtils.preCheckCast(entry2.getValue(), ConcurrentLinkedQueue.class, "com.byted.broadcast.lite");
                if (concurrentLinkedQueue == null || (com.apm.insight.runtime.a.b() && !com.apm.insight.runtime.a.a(entry.getKey(), str))) {
                    com.apm.insight.l.q.a("EventUploadQueue", "logType " + str + " not sampled");
                } else {
                    while (!concurrentLinkedQueue.isEmpty()) {
                        try {
                            com.apm.insight.entity.c cVar = (com.apm.insight.entity.c) ZeusTransformUtils.preCheckCast(concurrentLinkedQueue.poll(), com.apm.insight.entity.c.class, "com.byted.broadcast.lite");
                            if (cVar != null) {
                                b(entry.getKey(), cVar);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
    }

    private static void g() {
        if (com.apm.insight.runtime.p.e() && !Npth.isStopUpload()) {
            try {
                com.apm.insight.runtime.q.b().a(new Runnable() { // from class: com.apm.insight.k.i.3
                    @Override // java.lang.Runnable
                    public void run() {
                        i.a().c();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public void b() {
        if (f699a.isEmpty()) {
            this.d.a(this.f, 30000L);
        } else {
            this.d.a(this.f);
        }
    }

    public void c() {
        synchronized (this.d) {
            if (this.e) {
                return;
            }
            this.e = true;
            LinkedList linkedList = new LinkedList();
            Iterator<Map.Entry<Object, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> it = f699a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) ZeusTransformUtils.preCheckCast(entry.getValue(), ConcurrentLinkedQueue.class, "com.byted.broadcast.lite");
                Object key = entry.getKey();
                while (!concurrentLinkedQueue.isEmpty()) {
                    for (int i = 0; i < 30; i++) {
                        try {
                            if (concurrentLinkedQueue.isEmpty()) {
                                break;
                            }
                            linkedList.add(concurrentLinkedQueue.poll());
                        } catch (Throwable th) {
                            com.apm.insight.l.q.b(th);
                        }
                    }
                    if (linkedList.isEmpty()) {
                        break;
                    }
                    com.apm.insight.entity.a a2 = com.apm.insight.runtime.a.f.a().a(linkedList, com.apm.insight.entity.b.a(key));
                    if (a2 != null) {
                        com.apm.insight.l.q.a((Object) "upload events");
                        e.a().a(a2.h());
                    }
                    linkedList.clear();
                }
            }
            this.e = false;
        }
    }
}
