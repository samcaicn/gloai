package com.ss.avframework.utils;

import com.ss.avframework.utils.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: SafeHandlerThreadPoolExecutor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g {

    /* renamed from: f, reason: collision with root package name */
    private static JSONObject f912f;
    private static final List<f> a = new ArrayList();
    private static boolean b = false;
    private static boolean c = false;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f910d = true;

    /* renamed from: e, reason: collision with root package name */
    private static long f911e = 0;

    /* renamed from: g, reason: collision with root package name */
    private static AtomicInteger f913g = new AtomicInteger(0);

    private static f a(String str, boolean z) {
        f fVar;
        List<f> list = a;
        synchronized (list) {
            Iterator<f> it = list.iterator();
            fVar = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                f fVar2 = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite");
                if (fVar2 != null && ((z && ZeusTransformUtils.instanceOf(fVar2, com.ss.avframework.opengl.b.class)) || (!z && !ZeusTransformUtils.instanceOf(fVar2, com.ss.avframework.opengl.b.class)))) {
                    if (!fVar2.d() && fVar2.isAlive() && (fVar = fVar2.c()) != null) {
                        fVar.a(str);
                        AVLog.e("SafeHandlerThreadPoolExecutor", "Get Thread from ThreadPool, name:" + str + ", isGL:" + z);
                        break;
                    }
                }
            }
        }
        if (fVar == null) {
            fVar = z ? new com.ss.avframework.opengl.b(str) : new f(str);
            fVar.start();
            fVar.a(f911e);
            fVar.c();
            AVLog.e("SafeHandlerThreadPoolExecutor", "Create new Thread, name:" + str + ", isGL:" + z);
            List<f> list2 = a;
            synchronized (list2) {
                list2.add(fVar);
            }
        }
        AVLog.e("SafeHandlerThreadPoolExecutor", "lock thread with refCnt:" + f913g.incrementAndGet());
        a(fVar, str);
        return fVar;
    }

    private static void a(f fVar, String str) {
        final JSONArray optJSONArray;
        JSONObject jSONObject = f912f;
        if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray(str)) == null) {
            return;
        }
        fVar.a(new f.a() { // from class: com.ss.avframework.utils.g.1
            @Override // com.ss.avframework.utils.f.a
            public boolean a(String str2, Throwable th) {
                try {
                    String message = th.getMessage();
                    if (message != null) {
                        int length = optJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            if (message.contains(optJSONArray.get(i).toString())) {
                                return true;
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                return false;
            }
        });
    }

    public static void a() {
        if (f913g.get() != 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Checking Memory Leak.Pool size: ");
        List<f> list = a;
        sb.append(list.size());
        AVLog.e("SafeHandlerThreadPoolExecutor", sb.toString());
        synchronized (list) {
            Iterator<f> it = list.iterator();
            while (it.hasNext()) {
                final f fVar = (f) ZeusTransformUtils.preCheckCast(it.next(), f.class, "com.byted.broadcast.lite");
                if (fVar.a() && !fVar.d()) {
                    fVar.e().postDelayed(new Runnable() { // from class: com.ss.avframework.utils.g.2
                        @Override // java.lang.Runnable
                        public void run() {
                            f.this.b();
                        }
                    }, 500L);
                }
            }
            a.clear();
        }
    }

    public static f a(String str) {
        if (!b || c) {
            return new f(str);
        }
        return a(str, false);
    }

    public static com.ss.avframework.opengl.b b(String str) {
        if (!b || c) {
            return new com.ss.avframework.opengl.b(str);
        }
        return (com.ss.avframework.opengl.b) ZeusTransformUtils.preCheckCast(a(str, true), com.ss.avframework.opengl.b.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(final f fVar) {
        if (fVar.d()) {
            fVar.a(new Runnable() { // from class: com.ss.avframework.utils.g.3
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (g.a) {
                        g.a.remove(f.this);
                    }
                }
            });
            AVLog.e("SafeHandlerThreadPoolExecutor", "unlockThread " + fVar.getName() + " with refCnt:" + f913g.decrementAndGet());
            if (f910d) {
                a();
            }
        }
    }

    public static void a(final f fVar) {
        if (fVar == null) {
            return;
        }
        if (!b || c) {
            fVar.b();
        } else if (fVar.a()) {
            fVar.b(new Runnable() { // from class: com.ss.avframework.utils.g.4
                @Override // java.lang.Runnable
                public void run() {
                    g.c(f.this);
                }
            });
        }
    }

    public static void a(boolean z, boolean z2, long j, JSONObject jSONObject, boolean z3) {
        b = z;
        c = z2;
        f911e = j;
        f912f = jSONObject;
        f910d = z3;
    }

    public static boolean b() {
        return c;
    }
}
