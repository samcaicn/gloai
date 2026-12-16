package f.d.b.c;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.nativecrash.NativeImpl;
import f.d.b.k.b;
import f.d.b.n;
import f.d.b.u.l;
import f.d.b.w.q;
import f.d.b.w.t;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static volatile boolean D = false;
    public static volatile boolean E = true;
    public c a;
    public final Context b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f855c;
    public JSONObject g;
    public JSONObject h;
    public JSONArray m;
    public JSONObject n;
    public JSONArray q;
    public JSONArray r;
    public JSONObject s;
    public boolean t;
    public volatile boolean v;

    /* renamed from: d, reason: collision with root package name */
    public long f856d = -1;

    /* renamed from: e, reason: collision with root package name */
    public File f857e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f858f = true;
    public String i = "unknown";
    public String j = "unknown";
    public String k = "unknown";
    public String l = "npth_inner_default";
    public int o = 0;
    public long p = -1;
    public final Object u = new Object();
    public long w = -1;
    public long x = 0;
    public final Runnable y = new a();
    public int z = 0;
    public List<Pattern> A = null;
    public Pattern B = null;
    public File C = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.h(200, 25);
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
        }
    }

    /* renamed from: f.d.b.c.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0029b implements b.a {
        public final /* synthetic */ long a;

        public C0029b(long j) {
            this.a = j;
        }

        @Override // f.d.b.k.b.a
        public void a(JSONObject jSONObject) {
            f.d.b.t.e.a().c(jSONObject, this.a, b.this.f858f);
        }
    }

    public b(Context context) {
        this.b = context;
    }

    public static String a(float f2) {
        return f2 <= 0.0f ? "0%" : f2 <= 0.1f ? "0% - 10%" : f2 <= 0.3f ? "10% - 30%" : f2 <= 0.6f ? "30% - 60%" : f2 <= 0.9f ? "60% - 90%" : "90% - 100%";
    }

    public static String b(float f2, float f3) {
        return f3 > 0.0f ? a(f2 / f3) : f2 > 0.0f ? "100%" : "0%";
    }

    public static void f(HashMap<String, Float> hashMap, JSONObject jSONObject, String str) {
        String str2;
        String b;
        String str3 = "npth_anr_" + str;
        if (hashMap.isEmpty()) {
            str2 = str3 + "_total";
            b = "not found";
        } else {
            float f2 = 0.0f;
            float f3 = 0.0f;
            float f4 = 0.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            for (Map.Entry<String, Float> entry : hashMap.entrySet()) {
                String key = entry.getKey();
                if (key.endsWith("user")) {
                    f2 += entry.getValue().floatValue();
                } else if (key.endsWith("kernel")) {
                    f3 += entry.getValue().floatValue();
                } else if (key.endsWith("iowait")) {
                    f4 += entry.getValue().floatValue();
                } else if (key.endsWith("irq")) {
                    f5 += entry.getValue().floatValue();
                } else if (key.endsWith("softirq")) {
                    f6 += entry.getValue().floatValue();
                }
            }
            float f7 = f2 + f3 + f4 + f5 + f6;
            jSONObject.put(str3 + "_total", l(f7));
            jSONObject.put(str3 + "_kernel_user_ratio", b(f3, f7));
            str2 = str3 + "_iowait_user_ratio";
            b = b(f4, f7);
        }
        jSONObject.put(str2, b);
    }

    public static String l(float f2) {
        return a(f2 / 100.0f);
    }

    public static void o(String str) {
        Iterator<ICrashCallback> it = q.a().j().iterator();
        while (it.hasNext()) {
            try {
                it.next().onCrash(CrashType.ANR, str, null);
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
        }
    }

    public final JSONObject c(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray b = l.b(256, 128, jSONArray);
        if (b.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public void d() {
        if (this.f855c) {
            return;
        }
        this.a = new c(this);
        this.f856d = n.A();
        this.f855c = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0225, code lost:
    
        if (r3 != 5) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e9 A[LOOP:2: B:89:0x020b->B:116:0x02e9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03b5 A[EDGE_INSN: B:117:0x03b5->B:17:0x03b5 BREAK  A[LOOP:2: B:89:0x020b->B:116:0x02e9], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x040e A[EDGE_INSN: B:20:0x040e->B:21:0x040e BREAK  A[LOOP:0: B:2:0x0038->B:8:0x03f3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(java.lang.String r30, org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 1166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.b.c.b.e(java.lang.String, org.json.JSONObject):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0195, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015d A[Catch: all -> 0x0181, TRY_LEAVE, TryCatch #0 {all -> 0x0181, blocks: (B:93:0x014f, B:95:0x015d), top: B:92:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(org.json.JSONArray r17) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.b.c.b.g(org.json.JSONArray):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03cc A[Catch: all -> 0x0474, TRY_ENTER, TryCatch #9 {all -> 0x0474, blocks: (B:45:0x0172, B:48:0x01ef, B:50:0x01f4, B:53:0x01fd, B:55:0x0201, B:57:0x0207, B:58:0x020f, B:79:0x03cc, B:80:0x03f5, B:82:0x03f9, B:93:0x0447, B:123:0x020d), top: B:44:0x0172 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03f5 A[Catch: all -> 0x0474, TryCatch #9 {all -> 0x0474, blocks: (B:45:0x0172, B:48:0x01ef, B:50:0x01f4, B:53:0x01fd, B:55:0x0201, B:57:0x0207, B:58:0x020f, B:79:0x03cc, B:80:0x03f5, B:82:0x03f9, B:93:0x0447, B:123:0x020d), top: B:44:0x0172 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean h(int r29, int r30) {
        /*
            Method dump skipped, instructions count: 1154
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.b.c.b.h(int, int):boolean");
    }

    public final boolean i(long j) {
        if (this.v) {
            this.v = false;
            n(j);
        }
        return false;
    }

    public final boolean k(String str) {
        if (this.A == null) {
            JSONArray l = f.d.b.w.b.l();
            if (l != null) {
                this.A = new LinkedList();
                this.l = l.optString(0);
                for (int i = 1; i < l.length(); i++) {
                    try {
                        this.A.add(Pattern.compile(l.optString(i)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.A == null) {
                LinkedList linkedList = new LinkedList();
                this.A = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.A.add(Pattern.compile("^default_npth_thread$"));
                this.A.add(Pattern.compile("^RenderThread$"));
                this.A.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.A.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    public void m() {
        if (this.f855c) {
            this.f855c = false;
            c cVar = this.a;
            if (cVar != null) {
                cVar.e();
            }
            this.a = null;
        }
    }

    public final void n(long j) {
        int i = Build.VERSION.SDK_INT;
        if (this.x != this.w) {
            try {
                this.p = System.currentTimeMillis();
                this.r = g.e();
                this.q = k.d(100, j);
                this.h = g.b(j);
                JSONObject jSONObject = new JSONObject();
                this.s = jSONObject;
                f.d.b.u.a.c(this.b, jSONObject);
                this.t = w();
                this.f858f = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            if (i >= 21) {
                try {
                    this.f856d = this.p;
                    String k = f.d.b.u.n.k();
                    File file = new File(new File(f.d.b.u.n.w(this.b), k), "trace_" + f.d.b.u.a.j(this.b).replace(':', '_') + ".txt");
                    file.getParentFile().mkdirs();
                    f.d.b.u.i.k(file, f.d.b.u.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                    t.d("anr_trace", k);
                    NativeImpl.C(file.getAbsolutePath());
                    try {
                        JSONArray v = f.d.b.u.i.v(file.getAbsolutePath());
                        this.m = v;
                        g(v);
                    } catch (IOException unused2) {
                    } catch (Throwable th) {
                        f.d.b.d.a().c("NPTH_CATCH", th);
                    }
                } catch (Throwable th2) {
                    f.d.b.d.a().c("NPTH_CATCH", th2);
                }
            }
            if (this.g == null) {
                this.g = d.c(true);
            }
            f.d.b.u.f.b();
        } else {
            try {
                this.f856d = this.p;
                if (i >= 21) {
                    String k2 = f.d.b.u.n.k();
                    File file2 = new File(new File(f.d.b.u.n.w(this.b), k2), "trace" + f.d.b.u.a.j(this.b).replace(':', '_') + ".txt");
                    file2.getParentFile().mkdirs();
                    f.d.b.u.i.k(file2, f.d.b.u.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                    t.d("anr_trace", k2);
                    NativeImpl.C(file2.getAbsolutePath());
                    try {
                        JSONArray v2 = f.d.b.u.i.v(file2.getAbsolutePath());
                        this.m = v2;
                        g(v2);
                    } catch (IOException unused3) {
                    } catch (Throwable th3) {
                        f.d.b.d.a().c("NPTH_CATCH", th3);
                    }
                }
                if (this.g == null) {
                    this.g = d.c(true);
                }
            } catch (Throwable th4) {
                f.d.b.d.a().c("NPTH_CATCH", th4);
            }
        }
        long j2 = this.w;
        this.x = j2;
        this.w = -1L;
        if (j2 == -1) {
            this.x = (-1) - 1;
        }
    }

    @Nullable
    public final int[] p(@NonNull JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            String optString = jSONArray.optString(i);
            int indexOf = (optString == null || optString.isEmpty()) ? -1 : optString.indexOf("utm=");
            if (indexOf > 0) {
                if (this.B == null) {
                    this.B = Pattern.compile("[^0-9]+");
                }
                String[] split = this.B.split(optString.substring(indexOf));
                if (split == null || split.length < 2) {
                    return null;
                }
                int intValue = Integer.decode(split[1]).intValue();
                int intValue2 = Integer.decode(split[2]).intValue();
                return new int[]{intValue, intValue2, intValue + intValue2};
            }
        }
        return null;
    }

    public final String q(long j) {
        long A = j - n.A();
        return A < 30000 ? "0 - 30s" : A < 60000 ? "30s - 1min" : A < 120000 ? "1min - 2min" : A < 300000 ? "2min - 5min" : A < 600000 ? "5min - 10min" : A < 1800000 ? "10min - 30min" : A < 3600000 ? "30min - 1h" : "1h - ";
    }

    public final JSONObject r(@NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray b = l.b(256, 128, jSONArray);
        if (b.length() != jSONArray.length()) {
            this.o++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < b.length(); i++) {
                sb.append(b.getString(i));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public void s() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.b();
        }
    }

    public void t() {
        if (D) {
            return;
        }
        synchronized (this.u) {
            if (D) {
                return;
            }
            this.y.run();
        }
    }

    public void u() {
        if (NativeImpl.y()) {
            try {
                f.d.b.u.i.k(x(), String.valueOf(this.z + 1), false);
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
        }
        this.w = SystemClock.uptimeMillis();
        this.v = true;
    }

    public void v() {
        File x = x();
        try {
            int intValue = Integer.decode(f.d.b.u.i.A(x.getAbsolutePath())).intValue();
            this.z = intValue;
            if (intValue >= 2) {
                NativeImpl.g(false);
            } else {
                NativeImpl.g(true);
            }
        } catch (IOException unused) {
            NativeImpl.g(true);
        } catch (Throwable unused2) {
            f.d.b.u.i.s(x);
        }
    }

    public final boolean w() {
        boolean z = !f.d.b.u.a.g(this.b);
        if (!z || f.d.b.w.a.b.y().B() > 2000) {
            return z;
        }
        return false;
    }

    public final File x() {
        if (this.C == null) {
            this.C = new File(this.b.getFilesDir(), "has_anr_signal_" + f.d.b.u.a.j(this.b).replaceAll(":", "_"));
        }
        return this.C;
    }

    public final boolean y() {
        return f.d.b.w.b.u();
    }
}
