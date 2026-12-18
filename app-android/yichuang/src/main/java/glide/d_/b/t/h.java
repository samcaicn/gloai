package glide.d_.b.t;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.Npth;
import glide.d_.b.w.q;
import glide.d_.b.w.r;
import glide.d_.b.w.w;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap<Object, ConcurrentLinkedQueue<glide.d_.b.k.c>> f956d = new ConcurrentHashMap<>();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap<Object, HashMap<String, ConcurrentLinkedQueue<glide.d_.b.k.c>>> f957e = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    public static volatile h f958f;
    public volatile boolean b = false;

    /* renamed from: c, reason: collision with root package name */
    public Runnable f959c = new a();
    public final w a = r.b();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Npth.isStopUpload()) {
                return;
            }
            if (!h.f957e.isEmpty() && q.F()) {
                h.l();
            }
            h.this.h();
            h.this.a.f(h.this.f959c, 30000L);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class b implements Runnable {
        public final /* synthetic */ Object a;
        public final /* synthetic */ glide.d_.b.k.c b;

        public b(Object obj, glide.d_.b.k.c cVar) {
            this.a = obj;
            this.b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.d(this.a, this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            h.a().h();
        }
    }

    public static h a() {
        if (f958f == null) {
            synchronized (h.class) {
                if (f958f == null) {
                    f958f = new h();
                }
            }
        }
        return f958f;
    }

    public static void c(@NonNull glide.d_.b.k.c cVar) {
        d(glide.d_.b.l.b(), cVar);
    }

    public static void d(@Nullable Object obj, @NonNull glide.d_.b.k.c cVar) {
        Handler a2 = r.b().a();
        if (a2 == null || a2.getLooper() != Looper.myLooper()) {
            r.b().e(new b(obj, cVar));
            return;
        }
        if (obj == null) {
            obj = glide.d_.b.l.b();
        }
        if (!q.F()) {
            glide.d_.b.u.p.c("EventUploadQueue", "enqueue before init.");
            i(obj, cVar);
            return;
        }
        if (!glide.d_.b.w.b.g(obj)) {
            glide.d_.b.t.a.b();
        }
        l();
        String str = null;
        try {
            str = cVar.I().getString("log_type");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (TextUtils.isEmpty(str) || !glide.d_.b.w.b.h(obj, str)) {
            glide.d_.b.u.p.c("EventUploadQueue", "logType " + str + " not sampled");
            return;
        }
        glide.d_.b.u.p.c("EventUploadQueue", "logType " + str + " enqueued");
        g(obj, cVar);
    }

    public static void g(Object obj, glide.d_.b.k.c cVar) {
        ConcurrentHashMap<Object, ConcurrentLinkedQueue<glide.d_.b.k.c>> concurrentHashMap;
        ConcurrentLinkedQueue<glide.d_.b.k.c> concurrentLinkedQueue;
        synchronized (obj) {
            concurrentHashMap = f956d;
            concurrentLinkedQueue = concurrentHashMap.get(obj);
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                concurrentHashMap.put(obj, concurrentLinkedQueue);
            }
        }
        concurrentLinkedQueue.add(cVar);
        int size = concurrentHashMap.size();
        boolean z = size >= 30;
        glide.d_.b.u.p.g("[enqueue] size=" + size);
        if (z) {
            m();
        }
    }

    public static void i(Object obj, glide.d_.b.k.c cVar) {
        ConcurrentLinkedQueue<glide.d_.b.k.c> concurrentLinkedQueue;
        try {
            String string = cVar.I().getString("log_type");
            HashMap<Object, HashMap<String, ConcurrentLinkedQueue<glide.d_.b.k.c>>> hashMap = f957e;
            synchronized (hashMap) {
                HashMap<String, ConcurrentLinkedQueue<glide.d_.b.k.c>> hashMap2 = hashMap.get(string);
                if (hashMap2 == null) {
                    hashMap2 = new HashMap<>();
                    hashMap.put(obj, hashMap2);
                }
                concurrentLinkedQueue = hashMap2.get(string);
                if (concurrentLinkedQueue == null) {
                    concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                    hashMap2.put(string, concurrentLinkedQueue);
                }
            }
            concurrentLinkedQueue.add(cVar);
            if (concurrentLinkedQueue.size() > 100) {
                concurrentLinkedQueue.poll();
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public static void l() {
        HashMap hashMap;
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<glide.d_.b.k.c>>> hashMap2 = f957e;
        synchronized (hashMap2) {
            hashMap = new HashMap(hashMap2);
            hashMap2.clear();
        }
        if (!glide.d_.b.w.b.j()) {
            glide.d_.b.u.p.c("EventUploadQueue", "ApmConfig not inited, clear cache.");
            return;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                String str = (String) entry2.getKey();
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) entry2.getValue();
                if (concurrentLinkedQueue == null || (glide.d_.b.w.b.j() && !glide.d_.b.w.b.h(entry.getKey(), str))) {
                    glide.d_.b.u.p.c("EventUploadQueue", "logType " + str + " not sampled");
                } else {
                    while (!concurrentLinkedQueue.isEmpty()) {
                        try {
                            glide.d_.b.k.c cVar = (glide.d_.b.k.c) concurrentLinkedQueue.poll();
                            if (cVar != null) {
                                g(entry.getKey(), cVar);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }
            }
        }
    }

    public static void m() {
        if (q.F() && !Npth.isStopUpload()) {
            try {
                r.b().e(new c());
            } catch (Throwable unused) {
            }
        }
    }

    public void f() {
        if (f956d.isEmpty()) {
            this.a.f(this.f959c, 30000L);
        } else {
            this.a.e(this.f959c);
        }
    }

    public void h() {
        synchronized (this.a) {
            if (this.b) {
                return;
            }
            this.b = true;
            LinkedList linkedList = new LinkedList();
            for (Map.Entry<Object, ConcurrentLinkedQueue<glide.d_.b.k.c>> entry : f956d.entrySet()) {
                ConcurrentLinkedQueue<glide.d_.b.k.c> value = entry.getValue();
                Object key = entry.getKey();
                while (!value.isEmpty()) {
                    for (int i = 0; i < 30; i++) {
                        try {
                            if (value.isEmpty()) {
                                break;
                            }
                            linkedList.add(value.poll());
                        } catch (Throwable th) {
                            glide.d_.b.u.p.h(th);
                        }
                    }
                    if (linkedList.isEmpty()) {
                        break;
                    }
                    glide.d_.b.k.a c2 = glide.d_.b.w.a.f.e().c(linkedList, glide.d_.b.k.b.c(key));
                    if (c2 != null) {
                        glide.d_.b.u.p.a("upload events");
                        e.a().b(c2.I());
                    }
                    linkedList.clear();
                }
            }
            this.b = false;
        }
    }
}
