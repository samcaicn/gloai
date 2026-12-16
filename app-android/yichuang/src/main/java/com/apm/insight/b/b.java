package com.apm.insight.b;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.os.EnvironmentCompat;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import com.apm.insight.l.l;
import com.apm.insight.l.o;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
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

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    static volatile boolean f529a = true;
    private static volatile boolean f;
    private long A;
    private final Runnable B;
    private int C;
    private List<Pattern> D;
    private File E;

    /* renamed from: b, reason: collision with root package name */
    Pattern f530b;

    /* renamed from: c, reason: collision with root package name */
    private c f531c;
    private final Context d;
    private volatile boolean e;
    private long g;
    private File h;
    private boolean i;
    private JSONObject j;
    private JSONObject k;
    private String l;
    private String m;
    private String n;
    private String o;
    private JSONArray p;
    private JSONObject q;
    private int r;
    private long s;
    private JSONArray t;
    private JSONArray u;
    private JSONObject v;
    private boolean w;
    private final Object x;
    private volatile boolean y;
    private long z;

    public b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.g = -1L;
        this.h = null;
        this.i = true;
        this.l = EnvironmentCompat.MEDIA_UNKNOWN;
        this.m = EnvironmentCompat.MEDIA_UNKNOWN;
        this.n = EnvironmentCompat.MEDIA_UNKNOWN;
        this.o = "npth_inner_default";
        this.r = 0;
        this.s = -1L;
        this.x = new Object();
        this.z = -1L;
        this.A = 0L;
        this.B = new Runnable() { // from class: com.apm.insight.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    b.this.a(200, 25);
                } catch (Throwable th) {
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                }
            }
        };
        this.C = 0;
        this.D = null;
        this.f530b = null;
        this.E = null;
        this.d = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    private static String a(float f2) {
        return f2 <= 0.0f ? "0%" : f2 <= 0.1f ? "0% - 10%" : f2 <= 0.3f ? "10% - 30%" : f2 <= 0.6f ? "30% - 60%" : f2 <= 0.9f ? "60% - 90%" : "90% - 100%";
    }

    private static String a(float f2, float f3) {
        return f3 > 0.0f ? a(f2 / f3) : f2 > 0.0f ? "100%" : "0%";
    }

    private JSONObject a(String str, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray a2 = l.a(256, 128, jSONArray);
        if (a2.length() != jSONArray.length()) {
            this.r++;
        }
        try {
            jSONObject.put("thread_name", str);
            jSONObject.put("thread_stack", a2);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x022a, code lost:
    
        if (r3 != 5) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f0 A[LOOP:2: B:89:0x020f->B:116:0x02f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03bf A[EDGE_INSN: B:117:0x03bf->B:17:0x03bf BREAK  A[LOOP:2: B:89:0x020f->B:116:0x02f0], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0419 A[EDGE_INSN: B:20:0x0419->B:21:0x0419 BREAK  A[LOOP:0: B:2:0x0039->B:8:0x03fe], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x03fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r30, org.json.JSONObject r31) {
        /*
            Method dump skipped, instructions count: 1176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(java.lang.String, org.json.JSONObject):void");
    }

    private static void a(HashMap<String, Float> hashMap, JSONObject jSONObject, String str) {
        String str2;
        String a2;
        String str3 = "npth_anr_" + str;
        if (hashMap.isEmpty()) {
            str2 = str3 + "_total";
            a2 = "not found";
        } else {
            Iterator<Map.Entry<String, Float>> it = hashMap.entrySet().iterator();
            float f2 = 0.0f;
            float f3 = 0.0f;
            float f4 = 0.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str4 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                if (str4.endsWith("user")) {
                    f2 += ((Float) ZeusTransformUtils.preCheckCast(entry.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                } else if (str4.endsWith("kernel")) {
                    f3 += ((Float) ZeusTransformUtils.preCheckCast(entry.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                } else if (str4.endsWith("iowait")) {
                    f4 += ((Float) ZeusTransformUtils.preCheckCast(entry.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                } else if (str4.endsWith("irq")) {
                    f5 += ((Float) ZeusTransformUtils.preCheckCast(entry.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                } else if (str4.endsWith("softirq")) {
                    f6 += ((Float) ZeusTransformUtils.preCheckCast(entry.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
                }
            }
            float f7 = f2 + f3 + f4 + f5 + f6;
            jSONObject.put(str3 + "_total", b(f7));
            jSONObject.put(str3 + "_kernel_user_ratio", a(f3, f7));
            str2 = str3 + "_iowait_user_ratio";
            a2 = a(f4, f7);
        }
        jSONObject.put(str2, a2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0196, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015e A[Catch: all -> 0x0182, TRY_LEAVE, TryCatch #0 {all -> 0x0182, blocks: (B:93:0x0150, B:95:0x015e), top: B:92:0x0150 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(org.json.JSONArray r17) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(org.json.JSONArray):void");
    }

    private boolean a(long j) {
        if (this.y) {
            this.y = false;
            b(j);
        }
        return false;
    }

    private boolean a(String str) {
        if (this.D == null) {
            JSONArray c2 = com.apm.insight.runtime.a.c();
            if (c2 != null) {
                this.D = new LinkedList();
                this.o = c2.optString(0);
                for (int i = 1; i < c2.length(); i++) {
                    try {
                        this.D.add(Pattern.compile(c2.optString(i)));
                    } catch (Throwable unused) {
                    }
                }
            }
            if (this.D == null) {
                LinkedList linkedList = new LinkedList();
                this.D = linkedList;
                linkedList.add(Pattern.compile("^main$"));
                this.D.add(Pattern.compile("^default_npth_thread$"));
                this.D.add(Pattern.compile("^RenderThread$"));
                this.D.add(Pattern.compile("^Jit thread pool worker thread.*$"));
            }
        }
        Iterator<Pattern> it = this.D.iterator();
        while (it.hasNext()) {
            if (((Pattern) ZeusTransformUtils.preCheckCast(it.next(), Pattern.class, "com.byted.broadcast.lite")).matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }

    private static String b(float f2) {
        return a(f2 / 100.0f);
    }

    private void b(long j) {
        if (this.A != this.z) {
            try {
                this.s = System.currentTimeMillis();
                this.u = g.c();
                this.t = k.a(100, j);
                this.k = g.a(j);
                JSONObject jSONObject = new JSONObject();
                this.v = jSONObject;
                com.apm.insight.l.a.a(this.d, jSONObject);
                this.w = g();
                this.i = !Npth.hasCrash();
            } catch (Throwable unused) {
            }
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    this.g = this.s;
                    String b2 = o.b();
                    File file = new File(new File(o.f(this.d), b2), "trace_" + com.apm.insight.l.a.c(this.d).replace(':', '_') + ".txt");
                    file.getParentFile().mkdirs();
                    com.apm.insight.l.i.a(file, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                    s.a("anr_trace", b2);
                    NativeImpl.i(file.getAbsolutePath());
                    try {
                        JSONArray b3 = com.apm.insight.l.i.b(file.getAbsolutePath());
                        this.p = b3;
                        a(b3);
                    } catch (IOException unused2) {
                    } catch (Throwable th) {
                        com.apm.insight.b.a().a("NPTH_CATCH", th);
                    }
                }
                if (this.j == null) {
                    this.j = d.a(true);
                }
            } catch (Throwable th2) {
                com.apm.insight.b.a().a("NPTH_CATCH", th2);
            }
            com.apm.insight.l.f.a();
        } else {
            try {
                this.g = this.s;
                if (Build.VERSION.SDK_INT >= 21) {
                    String b4 = o.b();
                    File file2 = new File(new File(o.f(this.d), b4), "trace" + com.apm.insight.l.a.c(this.d).replace(':', '_') + ".txt");
                    file2.getParentFile().mkdirs();
                    com.apm.insight.l.i.a(file2, com.apm.insight.l.b.a().format(new Date(System.currentTimeMillis())) + "\n", false);
                    s.a("anr_trace", b4);
                    NativeImpl.i(file2.getAbsolutePath());
                    try {
                        JSONArray b5 = com.apm.insight.l.i.b(file2.getAbsolutePath());
                        this.p = b5;
                        a(b5);
                    } catch (IOException unused3) {
                    } catch (Throwable th3) {
                        com.apm.insight.b.a().a("NPTH_CATCH", th3);
                    }
                }
                if (this.j == null) {
                    this.j = d.a(true);
                }
            } catch (Throwable th4) {
                com.apm.insight.b.a().a("NPTH_CATCH", th4);
            }
        }
        long j2 = this.z;
        this.A = j2;
        this.z = -1L;
        if (j2 == -1) {
            this.A = (-1) - 1;
        }
    }

    private static void b(String str) {
        Iterator<ICrashCallback> it = p.a().e().iterator();
        while (it.hasNext()) {
            try {
                ((ICrashCallback) ZeusTransformUtils.preCheckCast(it.next(), ICrashCallback.class, "com.byted.broadcast.lite")).onCrash(CrashType.ANR, str, null);
            } catch (Throwable th) {
                com.apm.insight.b.a().a("NPTH_CATCH", th);
            }
        }
    }

    private int[] b(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            String optString = jSONArray.optString(i);
            int indexOf = (optString == null || optString.isEmpty()) ? -1 : optString.indexOf("utm=");
            if (indexOf > 0) {
                if (this.f530b == null) {
                    this.f530b = Pattern.compile("[^0-9]+");
                }
                String[] split = this.f530b.split(optString.substring(indexOf));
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

    private String c(long j) {
        long j2 = j - com.apm.insight.g.j();
        return j2 < 30000 ? "0 - 30s" : j2 < 60000 ? "30s - 1min" : j2 < 120000 ? "1min - 2min" : j2 < 300000 ? "2min - 5min" : j2 < 600000 ? "5min - 10min" : j2 < 1800000 ? "10min - 30min" : j2 < 3600000 ? "30min - 1h" : "1h - ";
    }

    private JSONObject c(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray a2 = l.a(256, 128, jSONArray);
        if (a2.length() != jSONArray.length()) {
            this.r++;
        }
        try {
            jSONObject.put("thread_number", 1);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < a2.length(); i++) {
                sb.append(a2.getString(i));
                sb.append('\n');
            }
            jSONObject.put("mainStackFromTrace", sb.toString());
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    private boolean g() {
        boolean z = !com.apm.insight.l.a.a(this.d);
        if (!z || com.apm.insight.runtime.a.b.d().e() > 2000) {
            return z;
        }
        return false;
    }

    private File h() {
        if (this.E == null) {
            this.E = new File(this.d.getFilesDir(), "has_anr_signal_" + com.apm.insight.l.a.c(this.d).replaceAll(":", "_"));
        }
        return this.E;
    }

    private boolean i() {
        return com.apm.insight.runtime.a.i();
    }

    public void a() {
        if (this.e) {
            return;
        }
        this.f531c = new c(this);
        this.g = com.apm.insight.g.j();
        this.e = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03e0 A[Catch: all -> 0x0489, TRY_ENTER, TryCatch #2 {all -> 0x0489, blocks: (B:45:0x017e, B:48:0x01fc, B:50:0x0201, B:53:0x020a, B:55:0x020e, B:57:0x0214, B:58:0x021c, B:79:0x03e0, B:80:0x0409, B:82:0x040d, B:93:0x045c, B:123:0x021a), top: B:44:0x017e }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0409 A[Catch: all -> 0x0489, TryCatch #2 {all -> 0x0489, blocks: (B:45:0x017e, B:48:0x01fc, B:50:0x0201, B:53:0x020a, B:55:0x020e, B:57:0x0214, B:58:0x021c, B:79:0x03e0, B:80:0x0409, B:82:0x040d, B:93:0x045c, B:123:0x021a), top: B:44:0x017e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean a(int r29, int r30) {
        /*
            Method dump skipped, instructions count: 1175
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.b.b.a(int, int):boolean");
    }

    public void b() {
        if (this.e) {
            this.e = false;
            c cVar = this.f531c;
            if (cVar != null) {
                cVar.b();
            }
            this.f531c = null;
        }
    }

    public void c() {
        c cVar = this.f531c;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void d() {
        if (f) {
            return;
        }
        synchronized (this.x) {
            if (f) {
                return;
            }
            this.B.run();
        }
    }

    public void e() {
        if (NativeImpl.g()) {
            try {
                com.apm.insight.l.i.a(h(), String.valueOf(this.C + 1), false);
            } catch (Throwable th) {
                com.apm.insight.b.a().a("NPTH_CATCH", th);
            }
        }
        this.z = SystemClock.uptimeMillis();
        this.y = true;
    }

    public void f() {
        File h = h();
        try {
            int intValue = Integer.decode(com.apm.insight.l.i.c(h.getAbsolutePath())).intValue();
            this.C = intValue;
            if (intValue >= 2) {
                NativeImpl.a(false);
            } else {
                NativeImpl.a(true);
            }
        } catch (IOException unused) {
            NativeImpl.a(true);
        } catch (Throwable unused2) {
            com.apm.insight.l.i.a(h);
        }
    }
}
