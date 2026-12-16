package com.apm.insight.b;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import com.apm.insight.runtime.v;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f553b = false;
    private static int t = 2;

    /* renamed from: a, reason: collision with root package name */
    c f554a;

    /* renamed from: c, reason: collision with root package name */
    private int f555c;
    private volatile int d;
    private int e;
    private int f;
    private f g;
    private b h;
    private long i;
    private long j;
    private int k;
    private long l;
    private String m;
    private String n;
    private com.apm.insight.b.e o;
    private volatile boolean p;
    private boolean q;
    private final v r;
    private volatile boolean s;
    private Runnable u;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        long f560a;

        /* renamed from: b, reason: collision with root package name */
        long f561b;

        /* renamed from: c, reason: collision with root package name */
        long f562c;
        boolean d;
        int e;
        StackTraceElement[] f;

        private a() {
        }

        void a() {
            this.f560a = -1L;
            this.f561b = -1L;
            this.f562c = -1L;
            this.e = -1;
            this.f = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f563a;

        /* renamed from: b, reason: collision with root package name */
        a f564b;

        /* renamed from: c, reason: collision with root package name */
        final List<a> f565c;
        private int d = 0;

        public b(int i) {
            this.f563a = i;
            this.f565c = new ArrayList(i);
        }

        a a() {
            a aVar = this.f564b;
            if (aVar == null) {
                return new a();
            }
            this.f564b = null;
            return aVar;
        }

        void a(a aVar) {
            int i;
            int size = this.f565c.size();
            int i2 = this.f563a;
            if (size < i2) {
                this.f565c.add(aVar);
                i = this.f565c.size();
            } else {
                int i3 = this.d % i2;
                this.d = i3;
                a aVar2 = (a) ZeusTransformUtils.preCheckCast(this.f565c.set(i3, aVar), a.class, "com.byted.broadcast.lite");
                aVar2.a();
                this.f564b = aVar2;
                i = this.d + 1;
            }
            this.d = i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        long f566a;

        /* renamed from: b, reason: collision with root package name */
        long f567b;

        /* renamed from: c, reason: collision with root package name */
        long f568c;
        long d;
        long e;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public long f569a;

        /* renamed from: b, reason: collision with root package name */
        long f570b;

        /* renamed from: c, reason: collision with root package name */
        long f571c;
        int d;
        int e;
        long f;
        long g;
        String h;
        public String i;
        String j;
        d k;

        private void a(JSONObject jSONObject) {
            jSONObject.put("block_uuid", this.j);
            jSONObject.put("sblock_uuid", this.j);
            jSONObject.put("belong_frame", this.k != null);
            d dVar = this.k;
            if (dVar != null) {
                jSONObject.put("vsyncDelayTime", this.f571c - (dVar.f566a / 1000000));
                jSONObject.put("doFrameTime", (this.k.f567b / 1000000) - this.f571c);
                jSONObject.put("inputHandlingTime", (this.k.f568c / 1000000) - (this.k.f567b / 1000000));
                jSONObject.put("animationsTime", (this.k.d / 1000000) - (this.k.f568c / 1000000));
                jSONObject.put("performTraversalsTime", (this.k.e / 1000000) - (this.k.d / 1000000));
                jSONObject.put("drawTime", this.f570b - (this.k.e / 1000000));
            }
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, h.a(this.h));
                jSONObject.put("cpuDuration", this.g);
                jSONObject.put("duration", this.f);
                jSONObject.put("type", this.d);
                jSONObject.put("count", this.e);
                jSONObject.put("messageCount", this.e);
                jSONObject.put("lastDuration", this.f570b - this.f571c);
                jSONObject.put("start", this.f569a);
                jSONObject.put("end", this.f570b);
                a(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return jSONObject;
        }

        void b() {
            this.d = -1;
            this.e = -1;
            this.f = -1L;
            this.h = null;
            this.j = null;
            this.k = null;
            this.i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        int f572a;

        /* renamed from: b, reason: collision with root package name */
        int f573b;

        /* renamed from: c, reason: collision with root package name */
        e f574c;
        List<e> d = new ArrayList();

        f(int i) {
            this.f572a = i;
        }

        e a(int i) {
            e eVar = this.f574c;
            if (eVar == null) {
                e eVar2 = new e();
                eVar2.d = i;
                return eVar2;
            }
            eVar.d = i;
            e eVar3 = this.f574c;
            this.f574c = null;
            return eVar3;
        }

        List<e> a() {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (this.d.size() == this.f572a) {
                for (int i2 = this.f573b; i2 < this.d.size(); i2++) {
                    arrayList.add((e) ZeusTransformUtils.preCheckCast(this.d.get(i2), e.class, "com.byted.broadcast.lite"));
                }
                while (i < this.f573b - 1) {
                    arrayList.add((e) ZeusTransformUtils.preCheckCast(this.d.get(i), e.class, "com.byted.broadcast.lite"));
                    i++;
                }
            } else {
                while (i < this.d.size()) {
                    arrayList.add(this.d.get(i));
                    i++;
                }
            }
            return arrayList;
        }

        void a(e eVar) {
            int i;
            int size = this.d.size();
            int i2 = this.f572a;
            if (size < i2) {
                this.d.add(eVar);
                i = this.d.size();
            } else {
                int i3 = this.f573b % i2;
                this.f573b = i3;
                e eVar2 = (e) ZeusTransformUtils.preCheckCast(this.d.set(i3, eVar), e.class, "com.byted.broadcast.lite");
                eVar2.b();
                this.f574c = eVar2;
                i = this.f573b + 1;
            }
            this.f573b = i;
        }
    }

    public h(int i) {
        this(i, false);
    }

    public h(int i, boolean z) {
        this.f555c = 0;
        this.d = 0;
        this.e = 100;
        this.f = 200;
        this.i = -1L;
        this.j = -1L;
        this.k = -1;
        this.l = -1L;
        this.p = false;
        this.q = false;
        this.s = false;
        this.u = new Runnable() { // from class: com.apm.insight.b.h.2

            /* renamed from: c, reason: collision with root package name */
            private long f559c;

            /* renamed from: b, reason: collision with root package name */
            private long f558b = 0;
            private int d = -1;
            private int e = 0;
            private int f = 0;

            @Override // java.lang.Runnable
            public void run() {
                long uptimeMillis = SystemClock.uptimeMillis();
                a a2 = h.this.h.a();
                if (this.d == h.this.d) {
                    this.e++;
                } else {
                    this.e = 0;
                    this.f = 0;
                    this.f559c = uptimeMillis;
                }
                this.d = h.this.d;
                int i2 = this.e;
                if (i2 > 0 && i2 - this.f >= h.t && this.f558b != 0 && uptimeMillis - this.f559c > 700 && h.this.s) {
                    a2.f = Looper.getMainLooper().getThread().getStackTrace();
                    this.f = this.e;
                }
                a2.d = h.this.s;
                a2.f562c = (uptimeMillis - this.f558b) - 300;
                a2.f560a = uptimeMillis;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                this.f558b = uptimeMillis2;
                a2.f561b = uptimeMillis2 - uptimeMillis;
                a2.e = h.this.d;
                h.this.r.a(h.this.u, 300L);
                h.this.h.a(a2);
            }
        };
        this.f554a = new c() { // from class: com.apm.insight.b.h.1
        };
        if (!z && !f553b) {
            this.r = null;
            return;
        }
        v vVar = new v("looper_monitor");
        this.r = vVar;
        vVar.b();
        this.h = new b(300);
        vVar.a(this.u, 300L);
    }

    private static long a(int i) {
        if (i < 0) {
            return 0L;
        }
        try {
            return com.apm.insight.runtime.g.a(i);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static String a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "unknown message";
        }
        try {
            String[] split = str.split(":");
            String str3 = split.length == 2 ? split[1] : "";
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
                str = str.replace(")", "");
            }
            if (str.startsWith(" ")) {
                str = str.replace(" ", "");
            }
            return str + str3;
        } catch (Throwable unused2) {
            return str;
        }
    }

    private void a(int i, long j, String str) {
        a(i, j, str, true);
    }

    private void a(int i, long j, String str, boolean z) {
        this.q = true;
        e a2 = this.g.a(i);
        a2.f = j - this.i;
        if (z) {
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            a2.g = currentThreadTimeMillis - this.l;
            this.l = currentThreadTimeMillis;
        } else {
            a2.g = -1L;
        }
        a2.e = this.f555c;
        a2.h = str;
        a2.i = this.m;
        a2.f569a = this.i;
        a2.f570b = j;
        a2.f571c = this.j;
        this.g.a(a2);
        this.f555c = 0;
        this.i = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z, long j) {
        h hVar;
        int i;
        String str;
        boolean z2;
        int i2 = this.d + 1;
        this.d = i2;
        this.d = i2 & SupportMenu.USER_MASK;
        this.q = false;
        if (this.i < 0) {
            this.i = j;
        }
        if (this.j < 0) {
            this.j = j;
        }
        if (this.k < 0) {
            this.k = Process.myTid();
            this.l = SystemClock.currentThreadTimeMillis();
        }
        long j2 = j - this.i;
        int i3 = this.f;
        if (j2 > i3) {
            long j3 = this.j;
            if (j - j3 > i3) {
                if (z) {
                    if (this.f555c == 0) {
                        a(1, j, "no message running");
                    } else {
                        a(9, j3, this.m);
                        i = 1;
                        z2 = false;
                        str = "no message running";
                    }
                } else if (this.f555c == 0) {
                    i = 8;
                    str = this.n;
                    z2 = true;
                } else {
                    hVar = this;
                    hVar.a(9, j3, this.m, false);
                    i = 8;
                    str = this.n;
                    z2 = true;
                    hVar.a(i, j, str, z2);
                }
                hVar = this;
                hVar.a(i, j, str, z2);
            } else {
                a(9, j, this.n);
            }
        }
        this.j = j;
    }

    private void e() {
        this.e = 100;
        this.f = 300;
    }

    static /* synthetic */ int f(h hVar) {
        int i = hVar.f555c;
        hVar.f555c = i + 1;
        return i;
    }

    public e a(long j) {
        e eVar = new e();
        eVar.h = this.n;
        eVar.i = this.m;
        eVar.f = j - this.j;
        eVar.g = a(this.k) - this.l;
        eVar.e = this.f555c;
        return eVar;
    }

    public void a() {
        if (this.p) {
            return;
        }
        this.p = true;
        e();
        this.g = new f(this.e);
        this.o = new com.apm.insight.b.e() { // from class: com.apm.insight.b.h.3
            @Override // com.apm.insight.b.e
            public void a(String str) {
                h.this.s = true;
                h.this.n = str;
                super.a(str);
                h.this.a(true, com.apm.insight.b.e.f544a);
            }

            @Override // com.apm.insight.b.e
            public boolean a() {
                return true;
            }

            @Override // com.apm.insight.b.e
            public void b(String str) {
                super.b(str);
                h.f(h.this);
                h.this.a(false, com.apm.insight.b.e.f544a);
                h hVar = h.this;
                hVar.m = hVar.n;
                h.this.n = "no message running";
                h.this.s = false;
            }
        };
        i.a();
        i.a(this.o);
        k.a(k.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        a();
    }

    public JSONArray c() {
        List<e> a2;
        JSONArray jSONArray = new JSONArray();
        try {
            a2 = this.g.a();
        } catch (Throwable unused) {
        }
        if (a2 == null) {
            return jSONArray;
        }
        int i = 0;
        Iterator<e> it = a2.iterator();
        while (it.hasNext()) {
            e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, "com.byted.broadcast.lite");
            if (eVar != null) {
                i++;
                jSONArray.put(eVar.a().put("id", i));
            }
        }
        return jSONArray;
    }
}
