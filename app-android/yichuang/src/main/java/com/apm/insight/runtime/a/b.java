package com.apm.insight.runtime.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f813a = true;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f814b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f815c = false;
    private static int d = 1;
    private static boolean e = false;
    private static long f = -1;
    private static volatile b z;
    private int A;
    private int B;
    private Application g;
    private Context h;
    private List<String> i;
    private List<Long> j;
    private List<String> k;
    private List<Long> l;
    private LinkedList<a> m;
    private String n;
    private long o;
    private String p;
    private long q;
    private String r;
    private long s;
    private String t;
    private long u;
    private String v;
    private long w;
    private boolean x;
    private long y;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        String f817a;

        /* renamed from: b, reason: collision with root package name */
        String f818b;

        /* renamed from: c, reason: collision with root package name */
        long f819c;

        a(String str, String str2, long j) {
            this.f818b = str2;
            this.f819c = j;
            this.f817a = str;
        }

        public String toString() {
            return com.apm.insight.l.b.a().format(new Date(this.f819c)) + " : " + this.f817a + ' ' + this.f818b;
        }
    }

    private b(Application application) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new LinkedList<>();
        this.x = false;
        this.y = -1L;
        this.A = 50;
        this.h = ZeusTransformUtils.wrapperContext(application2, "com.byted.broadcast.lite");
        this.g = application2;
        try {
            m();
        } catch (Throwable unused) {
        }
    }

    private a a(String str, String str2, long j) {
        a aVar;
        if (this.m.size() >= this.A) {
            aVar = (a) ZeusTransformUtils.preCheckCast(this.m.poll(), a.class, "com.byted.broadcast.lite");
            if (aVar != null) {
                this.m.add(aVar);
            }
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(str, str2, j);
        this.m.add(aVar2);
        return aVar2;
    }

    private JSONObject a(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static void a() {
        e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j, String str2) {
        try {
            a a2 = a(str, str2, j);
            a2.f818b = str2;
            a2.f817a = str;
            a2.f819c = j;
        } catch (Throwable unused) {
        }
    }

    public static int b() {
        int i = d;
        return i == 1 ? e ? 2 : 1 : i;
    }

    public static long c() {
        return f;
    }

    public static b d() {
        if (z == null) {
            synchronized (b.class) {
                if (z == null) {
                    z = new b((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.h(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
                }
            }
        }
        return z;
    }

    static /* synthetic */ int g(b bVar) {
        int i = bVar.B;
        bVar.B = i + 1;
        return i;
    }

    static /* synthetic */ int l(b bVar) {
        int i = bVar.B;
        bVar.B = i - 1;
        return i;
    }

    private void m() {
        if (Build.VERSION.SDK_INT < 14 || this.g == null) {
            return;
        }
        this.g.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.apm.insight.runtime.a.b.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                b.this.n = ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getClass().getName();
                b.this.o = System.currentTimeMillis();
                boolean unused = b.f814b = bundle != null;
                boolean unused2 = b.f815c = true;
                b.this.i.add(b.this.n);
                b.this.j.add(Long.valueOf(b.this.o));
                b bVar = b.this;
                bVar.a(bVar.n, b.this.o, "onCreate");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                String name = ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getClass().getName();
                int indexOf = b.this.i.indexOf(name);
                if (indexOf > -1 && indexOf < b.this.i.size()) {
                    b.this.i.remove(indexOf);
                    b.this.j.remove(indexOf);
                }
                b.this.k.add(name);
                long currentTimeMillis = System.currentTimeMillis();
                b.this.l.add(Long.valueOf(currentTimeMillis));
                b.this.a(name, currentTimeMillis, "onDestroy");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                b.this.t = activity2.getClass().getName();
                b.this.u = System.currentTimeMillis();
                b.l(b.this);
                if (b.this.B != 0) {
                    if (b.this.B < 0) {
                        b.this.B = 0;
                    }
                    b bVar = b.this;
                    bVar.a(bVar.t, b.this.u, "onPause");
                }
                b.this.x = false;
                boolean unused = b.f815c = false;
                b.this.y = SystemClock.uptimeMillis();
                b bVar2 = b.this;
                bVar2.a(bVar2.t, b.this.u, "onPause");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                int i;
                b.this.r = ((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite")).getClass().getName();
                b.this.s = System.currentTimeMillis();
                b.g(b.this);
                if (!b.this.x) {
                    b.this.x = true;
                    if (b.f813a) {
                        boolean unused = b.f813a = false;
                        int unused2 = b.d = 1;
                        long unused3 = b.f = b.this.s;
                    }
                    if (b.this.r.equals(b.this.t)) {
                        if (!b.f815c || b.f814b) {
                            i = b.f815c ? 4 : 3;
                        }
                        int unused4 = b.d = i;
                        long unused5 = b.f = b.this.s;
                    }
                }
                b bVar = b.this;
                bVar.a(bVar.r, b.this.s, "onResume");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                b.this.p = activity2.getClass().getName();
                b.this.q = System.currentTimeMillis();
                b bVar = b.this;
                bVar.a(bVar.p, b.this.q, "onStart");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                b.this.v = activity2.getClass().getName();
                b.this.w = System.currentTimeMillis();
                b bVar = b.this;
                bVar.a(bVar.v, b.this.w, "onStop");
            }
        });
    }

    private JSONArray n() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.i;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.i.size(); i++) {
                try {
                    jSONArray.put(a((String) ZeusTransformUtils.preCheckCast(this.i.get(i), String.class, "com.byted.broadcast.lite"), ((Long) ZeusTransformUtils.preCheckCast(this.j.get(i), Long.class, "com.byted.broadcast.lite")).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    private JSONArray o() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.k;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.k.size(); i++) {
                try {
                    jSONArray.put(a((String) ZeusTransformUtils.preCheckCast(this.k.get(i), String.class, "com.byted.broadcast.lite"), ((Long) ZeusTransformUtils.preCheckCast(this.l.get(i), Long.class, "com.byted.broadcast.lite")).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public long e() {
        return SystemClock.uptimeMillis() - this.y;
    }

    public boolean f() {
        return this.x;
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", a(this.n, this.o));
            jSONObject.put("last_start_activity", a(this.p, this.q));
            jSONObject.put("last_resume_activity", a(this.r, this.s));
            jSONObject.put("last_pause_activity", a(this.t, this.u));
            jSONObject.put("last_stop_activity", a(this.v, this.w));
            jSONObject.put("alive_activities", n());
            jSONObject.put("finish_activities", o());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String h() {
        return String.valueOf(this.r);
    }

    public JSONArray i() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.m).iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).toString());
        }
        return jSONArray;
    }
}
