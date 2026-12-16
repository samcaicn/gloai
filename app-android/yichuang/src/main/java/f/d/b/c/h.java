package f.d.b.c;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.onekeyshare.BuildConfig;
import f.d.b.w.w;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h {
    public static int r = 2;
    public static boolean s;
    public int a;
    public volatile int b;

    /* renamed from: c, reason: collision with root package name */
    public int f866c;

    /* renamed from: d, reason: collision with root package name */
    public int f867d;

    /* renamed from: e, reason: collision with root package name */
    public C0030h f868e;

    /* renamed from: f, reason: collision with root package name */
    public e f869f;
    public long g;
    public long h;
    public int i;
    public long j;
    public String k;
    public String l;
    public f.d.b.c.e m;
    public volatile boolean n;
    public final w o;
    public volatile boolean p;
    public Runnable q;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements Runnable {
        public long b;
        public long a = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f870c = -1;

        /* renamed from: d, reason: collision with root package name */
        public int f871d = 0;

        /* renamed from: e, reason: collision with root package name */
        public int f872e = 0;

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long uptimeMillis = SystemClock.uptimeMillis();
            d a = h.this.f869f.a();
            if (this.f870c == h.this.b) {
                this.f871d++;
            } else {
                this.f871d = 0;
                this.f872e = 0;
                this.b = uptimeMillis;
            }
            this.f870c = h.this.b;
            int i = this.f871d;
            if (i > 0 && i - this.f872e >= h.r && this.a != 0 && uptimeMillis - this.b > 700 && h.this.p) {
                a.f878f = Looper.getMainLooper().getThread().getStackTrace();
                this.f872e = this.f871d;
            }
            a.f876d = h.this.p;
            a.f875c = (uptimeMillis - this.a) - 300;
            a.a = uptimeMillis;
            long uptimeMillis2 = SystemClock.uptimeMillis();
            this.a = uptimeMillis2;
            a.b = uptimeMillis2 - uptimeMillis;
            a.f877e = h.this.b;
            h.this.o.f(h.this.q, 300L);
            h.this.f869f.b(a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c extends f.d.b.c.e {
        public c() {
        }

        @Override // f.d.b.c.e
        public void a(String str) {
            h.this.p = true;
            h.this.l = str;
            super.a(str);
            h.this.j(true, f.d.b.c.e.b);
        }

        @Override // f.d.b.c.e
        public boolean b() {
            return true;
        }

        @Override // f.d.b.c.e
        public void c(String str) {
            super.c(str);
            h.u(h.this);
            h.this.j(false, f.d.b.c.e.b);
            h hVar = h.this;
            hVar.k = hVar.l;
            h.this.l = "no message running";
            h.this.p = false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class d {
        public long a;
        public long b;

        /* renamed from: c, reason: collision with root package name */
        public long f875c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f876d;

        /* renamed from: e, reason: collision with root package name */
        public int f877e;

        /* renamed from: f, reason: collision with root package name */
        public StackTraceElement[] f878f;

        public d() {
        }

        public /* synthetic */ d(a aVar) {
            this();
        }

        public void a() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class e {
        public final int a;
        public int b = 0;

        /* renamed from: c, reason: collision with root package name */
        public d f879c;

        /* renamed from: d, reason: collision with root package name */
        public final List<d> f880d;

        public e(int i) {
            this.a = i;
            this.f880d = new ArrayList(i);
        }

        public d a() {
            d dVar = this.f879c;
            a aVar = null;
            if (dVar == null) {
                return new d(aVar);
            }
            this.f879c = null;
            return dVar;
        }

        public void b(d dVar) {
            int i;
            int size = this.f880d.size();
            int i2 = this.a;
            if (size < i2) {
                this.f880d.add(dVar);
                i = this.f880d.size();
            } else {
                int i3 = this.b % i2;
                this.b = i3;
                d dVar2 = this.f880d.set(i3, dVar);
                dVar2.a();
                this.f879c = dVar2;
                i = this.b + 1;
            }
            this.b = i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class f {
        public long a;
        public long b;

        /* renamed from: c, reason: collision with root package name */
        public long f881c;

        /* renamed from: d, reason: collision with root package name */
        public long f882d;

        /* renamed from: e, reason: collision with root package name */
        public long f883e;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class g {
        public long a;
        public long b;

        /* renamed from: c, reason: collision with root package name */
        public long f884c;

        /* renamed from: d, reason: collision with root package name */
        public int f885d;

        /* renamed from: e, reason: collision with root package name */
        public int f886e;

        /* renamed from: f, reason: collision with root package name */
        public long f887f;
        public long g;
        public String h;
        public String i;
        public String j;
        public f k;

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("msg", h.e(this.h));
                jSONObject.put("cpuDuration", this.g);
                jSONObject.put("duration", this.f887f);
                jSONObject.put("type", this.f885d);
                jSONObject.put("count", this.f886e);
                jSONObject.put("messageCount", this.f886e);
                jSONObject.put("lastDuration", this.b - this.f884c);
                jSONObject.put("start", this.a);
                jSONObject.put("end", this.b);
                b(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return jSONObject;
        }

        public final void b(JSONObject jSONObject) {
            jSONObject.put("block_uuid", this.j);
            jSONObject.put("sblock_uuid", this.j);
            jSONObject.put("belong_frame", this.k != null);
            f fVar = this.k;
            if (fVar != null) {
                jSONObject.put("vsyncDelayTime", this.f884c - (fVar.a / 1000000));
                jSONObject.put("doFrameTime", (this.k.b / 1000000) - this.f884c);
                f fVar2 = this.k;
                jSONObject.put("inputHandlingTime", (fVar2.f881c / 1000000) - (fVar2.b / 1000000));
                f fVar3 = this.k;
                jSONObject.put("animationsTime", (fVar3.f882d / 1000000) - (fVar3.f881c / 1000000));
                f fVar4 = this.k;
                jSONObject.put("performTraversalsTime", (fVar4.f883e / 1000000) - (fVar4.f882d / 1000000));
                jSONObject.put("drawTime", this.b - (this.k.f883e / 1000000));
            }
        }

        public void c() {
            this.f885d = -1;
            this.f886e = -1;
            this.f887f = -1L;
            this.h = null;
            this.j = null;
        }
    }

    /* renamed from: f.d.b.c.h$h, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class C0030h {
        public int a;
        public int b;

        /* renamed from: c, reason: collision with root package name */
        public g f888c;

        /* renamed from: d, reason: collision with root package name */
        public List<g> f889d = new ArrayList();

        public C0030h(int i) {
            this.a = i;
        }

        public g a(int i) {
            g gVar = this.f888c;
            if (gVar != null) {
                gVar.f885d = i;
                this.f888c = null;
                return gVar;
            }
            g gVar2 = new g();
            gVar2.f885d = i;
            return gVar2;
        }

        public List<g> b() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (this.f889d.size() == this.a) {
                for (int i2 = this.b; i2 < this.f889d.size(); i2++) {
                    arrayList.add(this.f889d.get(i2));
                }
                while (i < this.b - 1) {
                    arrayList.add(this.f889d.get(i));
                    i++;
                }
            } else {
                while (i < this.f889d.size()) {
                    arrayList.add(this.f889d.get(i));
                    i++;
                }
            }
            return arrayList;
        }

        public void c(g gVar) {
            int i;
            int size = this.f889d.size();
            int i2 = this.a;
            if (size < i2) {
                this.f889d.add(gVar);
                i = this.f889d.size();
            } else {
                int i3 = this.b % i2;
                this.b = i3;
                g gVar2 = this.f889d.set(i3, gVar);
                gVar2.c();
                this.f888c = gVar2;
                i = this.b + 1;
            }
            this.b = i;
        }
    }

    public h(int i) {
        this(i, false);
    }

    public h(int i, boolean z) {
        this.a = 0;
        this.b = 0;
        this.f866c = 100;
        this.f867d = 200;
        this.g = -1L;
        this.h = -1L;
        this.i = -1;
        this.j = -1L;
        this.n = false;
        this.p = false;
        this.q = new b();
        if (!z && !s) {
            this.o = null;
            return;
        }
        w wVar = new w("looper_monitor");
        this.o = wVar;
        wVar.i();
        this.f869f = new e(300);
        wVar.f(this.q, 300L);
    }

    public static long a(int i) {
        if (i < 0) {
            return 0L;
        }
        try {
            return f.d.b.w.h.a(i);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String e(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] split = str.split(":");
            String str3 = split.length == 2 ? split[1] : BuildConfig.FLAVOR;
            if (str.contains("{") && str.contains("}")) {
                str2 = str.split("\\{")[0];
                try {
                    str = str2 + str.split("\\}")[1];
                } catch (Throwable unused) {
                    return str2;
                }
            } else {
                str2 = str;
            }
            if (str.contains("@")) {
                String[] split2 = str.split("@");
                if (split2.length > 1) {
                    str = split2[0];
                }
            }
            if (str.contains("(") && str.contains(")") && !str.endsWith(" null")) {
                String[] split3 = str.split("\\(");
                if (split3.length > 1) {
                    str = split3[1];
                }
                str = str.replace(")", BuildConfig.FLAVOR);
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", BuildConfig.FLAVOR);
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    public static /* synthetic */ int u(h hVar) {
        int i = hVar.a;
        hVar.a = i + 1;
        return i;
    }

    public g c(long j) {
        g gVar = new g();
        gVar.h = this.l;
        gVar.f887f = j - this.h;
        gVar.g = a(this.i) - this.j;
        gVar.f886e = this.a;
        return gVar;
    }

    public void f() {
        if (this.n) {
            return;
        }
        this.n = true;
        t();
        this.f868e = new C0030h(this.f866c);
        this.m = new c();
        i.a();
        i.b(this.m);
        k.b(k.c());
    }

    public final void g(int i, long j, String str) {
        h(i, j, str, true);
    }

    public final void h(int i, long j, String str, boolean z) {
        g a2 = this.f868e.a(i);
        a2.f887f = j - this.g;
        if (z) {
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            a2.g = currentThreadTimeMillis - this.j;
            this.j = currentThreadTimeMillis;
        } else {
            a2.g = -1L;
        }
        a2.f886e = this.a;
        a2.h = str;
        a2.i = this.k;
        a2.a = this.g;
        a2.b = j;
        a2.f884c = this.h;
        this.f868e.c(a2);
        this.a = 0;
        this.g = j;
    }

    public final void j(boolean z, long j) {
        h hVar;
        int i;
        String str;
        boolean z2;
        int i2 = this.b + 1;
        this.b = i2;
        this.b = i2 & Platform.CUSTOMER_ACTION_MASK;
        if (this.g < 0) {
            this.g = j;
        }
        if (this.h < 0) {
            this.h = j;
        }
        if (this.i < 0) {
            this.i = Process.myTid();
            this.j = SystemClock.currentThreadTimeMillis();
        }
        long j2 = j - this.g;
        int i3 = this.f867d;
        if (j2 > i3) {
            long j3 = this.h;
            if (j - j3 > i3) {
                if (z) {
                    if (this.a == 0) {
                        g(1, j, "no message running");
                    } else {
                        g(9, j3, this.k);
                        i = 1;
                        z2 = false;
                        str = "no message running";
                    }
                } else if (this.a == 0) {
                    i = 8;
                    str = this.l;
                    z2 = true;
                } else {
                    hVar = this;
                    hVar.h(9, j3, this.k, false);
                    i = 8;
                    str = this.l;
                    z2 = true;
                    hVar.h(i, j, str, z2);
                }
                hVar = this;
                hVar.h(i, j, str, z2);
            } else {
                g(9, j, this.l);
            }
        }
        this.h = j;
    }

    public void n() {
        f();
    }

    public JSONArray o() {
        List<g> b2;
        JSONArray jSONArray = new JSONArray();
        try {
            b2 = this.f868e.b();
        } catch (Throwable unused) {
        }
        if (b2 == null) {
            return jSONArray;
        }
        int i = 0;
        for (g gVar : b2) {
            if (gVar != null) {
                i++;
                jSONArray.put(gVar.a().put("id", i));
            }
        }
        return jSONArray;
    }

    public final void t() {
        this.f866c = 100;
        this.f867d = 300;
    }
}
