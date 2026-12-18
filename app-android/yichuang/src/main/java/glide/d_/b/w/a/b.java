package glide.d_.b.w.a;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import glide.d_.b.n;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static volatile b A = null;
    public static boolean u = true;
    public static boolean v = false;
    public static boolean w = false;
    public static int x = 1;
    public static boolean y = false;
    public static long z = -1;
    public Application a;
    public String g;
    public long h;
    public String i;
    public long j;
    public String k;
    public long l;
    public String m;
    public long n;
    public String o;
    public long p;
    public int t;
    public List<String> b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public List<Long> f981c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public List<String> f982d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public List<Long> f983e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public LinkedList<C0040b> f984f = new LinkedList<>();
    public boolean q = false;
    public long r = -1;
    public int s = 50;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            b.this.g = activity.getClass().getName();
            b.this.h = System.currentTimeMillis();
            boolean unused = b.v = bundle != null;
            boolean unused2 = b.w = true;
            b.this.b.add(b.this.g);
            b.this.f981c.add(Long.valueOf(b.this.h));
            b bVar = b.this;
            bVar.k(bVar.g, b.this.h, "onCreate");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            String name = activity.getClass().getName();
            int indexOf = b.this.b.indexOf(name);
            if (indexOf > -1 && indexOf < b.this.b.size()) {
                b.this.b.remove(indexOf);
                b.this.f981c.remove(indexOf);
            }
            b.this.f982d.add(name);
            long currentTimeMillis = System.currentTimeMillis();
            b.this.f983e.add(Long.valueOf(currentTimeMillis));
            b.this.k(name, currentTimeMillis, "onDestroy");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            b.this.m = activity.getClass().getName();
            b.this.n = System.currentTimeMillis();
            b.S(b.this);
            if (b.this.t != 0) {
                if (b.this.t < 0) {
                    b.this.t = 0;
                }
                b bVar = b.this;
                bVar.k(bVar.m, b.this.n, "onPause");
            }
            b.this.q = false;
            boolean unused = b.w = false;
            b.this.r = SystemClock.uptimeMillis();
            b bVar2 = b.this;
            bVar2.k(bVar2.m, b.this.n, "onPause");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            int i;
            b.this.k = activity.getClass().getName();
            b.this.l = System.currentTimeMillis();
            b.I(b.this);
            if (!b.this.q) {
                b.this.q = true;
                if (b.u) {
                    boolean unused = b.u = false;
                    int unused2 = b.x = 1;
                    long unused3 = b.z = b.this.l;
                }
                if (b.this.k.equals(b.this.m)) {
                    if (!b.w || b.v) {
                        i = b.w ? 4 : 3;
                    }
                    int unused4 = b.x = i;
                    long unused5 = b.z = b.this.l;
                }
            }
            b bVar = b.this;
            bVar.k(bVar.k, b.this.l, "onResume");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            b.this.i = activity.getClass().getName();
            b.this.j = System.currentTimeMillis();
            b bVar = b.this;
            bVar.k(bVar.i, b.this.j, "onStart");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            b.this.o = activity.getClass().getName();
            b.this.p = System.currentTimeMillis();
            b bVar = b.this;
            bVar.k(bVar.o, b.this.p, "onStop");
        }
    }

    /* renamed from: glide.d_.b.w.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class C0040b {
        public String a;
        public String b;

        /* renamed from: c, reason: collision with root package name */
        public long f985c;

        public C0040b(String str, String str2, long j) {
            this.b = str2;
            this.f985c = j;
            this.a = str;
        }

        public String toString() {
            return glide.d_.b.u.b.a().format(new Date(this.f985c)) + " : " + this.a + ' ' + this.b;
        }
    }

    public b(@NonNull Application application) {
        this.a = application;
        try {
            V();
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ int I(b bVar) {
        int i = bVar.t;
        bVar.t = i + 1;
        return i;
    }

    public static /* synthetic */ int S(b bVar) {
        int i = bVar.t;
        bVar.t = i - 1;
        return i;
    }

    public static void i() {
        y = true;
    }

    public static int n() {
        int i = x;
        return i == 1 ? y ? 2 : 1 : i;
    }

    public static long s() {
        return z;
    }

    public static b y() {
        if (A == null) {
            synchronized (b.class) {
                if (A == null) {
                    A = new b(n.y());
                }
            }
        }
        return A;
    }

    public long B() {
        return SystemClock.uptimeMillis() - this.r;
    }

    public boolean H() {
        return this.q;
    }

    public JSONObject J() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_create_activity", h(this.g, this.h));
            jSONObject.put("last_start_activity", h(this.i, this.j));
            jSONObject.put("last_resume_activity", h(this.k, this.l));
            jSONObject.put("last_pause_activity", h(this.m, this.n));
            jSONObject.put("last_stop_activity", h(this.o, this.p));
            jSONObject.put("alive_activities", X());
            jSONObject.put("finish_activities", Z());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @NonNull
    public String K() {
        return String.valueOf(this.k);
    }

    public JSONArray N() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = new ArrayList(this.f984f).iterator();
        while (it.hasNext()) {
            jSONArray.put(((C0040b) it.next()).toString());
        }
        return jSONArray;
    }

    public final void V() {
        Application application;
        if (Build.VERSION.SDK_INT < 14 || (application = this.a) == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new a());
    }

    public final JSONArray X() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.b;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.b.size(); i++) {
                try {
                    jSONArray.put(h(this.b.get(i), this.f981c.get(i).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public final JSONArray Z() {
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f982d;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.f982d.size(); i++) {
                try {
                    jSONArray.put(h(this.f982d.get(i), this.f983e.get(i).longValue()));
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public final C0040b e(String str, String str2, long j) {
        C0040b c0040b;
        if (this.f984f.size() >= this.s) {
            c0040b = this.f984f.poll();
            if (c0040b != null) {
                this.f984f.add(c0040b);
            }
        } else {
            c0040b = null;
        }
        if (c0040b != null) {
            return c0040b;
        }
        C0040b c0040b2 = new C0040b(str, str2, j);
        this.f984f.add(c0040b2);
        return c0040b2;
    }

    public final JSONObject h(String str, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", str);
            jSONObject.put("time", j);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public final void k(String str, long j, String str2) {
        try {
            C0040b e2 = e(str, str2, j);
            e2.b = str2;
            e2.a = str;
            e2.f985c = j;
        } catch (Throwable unused) {
        }
    }
}
