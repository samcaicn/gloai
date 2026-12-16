package f.d.b.t;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import cn.sharesdk.framework.InnerShareParams;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeImpl;
import f.d.b.k.b;
import f.d.b.t.d;
import f.d.b.u.v;
import f.d.b.w.r;
import f.d.b.w.s;
import f.d.b.w.u;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c {
    public static volatile c h;
    public Context a;
    public int b;

    /* renamed from: c, reason: collision with root package name */
    public f f942c;

    /* renamed from: d, reason: collision with root package name */
    public HashMap<String, f> f943d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f944e;

    /* renamed from: f, reason: collision with root package name */
    public Runnable f945f;
    public Runnable g;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.w();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.u();
        }
    }

    /* renamed from: f.d.b.t.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0036c implements b.a {
        public final /* synthetic */ f.d.b.k.e a;
        public final /* synthetic */ File b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ f f946c;

        public C0036c(f.d.b.k.e eVar, File file, f fVar) {
            this.a = eVar;
            this.b = file;
            this.f946c = fVar;
        }

        @Override // f.d.b.k.b.a
        public void a(JSONObject jSONObject) {
            com.apm.insight.k.f.f(this.a.a(), jSONObject.toString(), new File(this.b, "logZip"), f.d.b.u.n.c(c.this.a, this.f946c.a));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class d implements b.a {
        public final /* synthetic */ File a;
        public final /* synthetic */ f b;

        public d(File file, f fVar) {
            this.a = file;
            this.b = fVar;
        }

        @Override // f.d.b.k.b.a
        public void a(JSONObject jSONObject) {
            f.d.b.t.e.a().f(jSONObject, this.a, f.d.b.u.n.c(c.this.a, this.b.a));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class e {
        public File a;
        public long b;

        /* renamed from: c, reason: collision with root package name */
        public long f949c;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        public CrashType f950d;

        /* renamed from: e, reason: collision with root package name */
        public String f951e;

        public e(File file, long j, @Nullable CrashType crashType) {
            this.b = -1L;
            this.f949c = -1L;
            this.a = file;
            this.b = j;
            this.f950d = crashType;
            this.f951e = file.getName();
        }

        public e(File file, @Nullable CrashType crashType) {
            this.b = -1L;
            this.f949c = -1L;
            this.a = file;
            this.f950d = crashType;
            this.f951e = file.getName();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class f {
        public String a;

        /* renamed from: d, reason: collision with root package name */
        public e f953d;

        /* renamed from: e, reason: collision with root package name */
        public e f954e;
        public List<e> b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        public List<e> f952c = new ArrayList();

        /* renamed from: f, reason: collision with root package name */
        public boolean f955f = false;
        public int g = 0;

        public f(String str) {
            this.a = str;
        }
    }

    public c(Context context) {
        new ArrayList();
        new ArrayList();
        this.b = -1;
        this.f944e = false;
        this.f945f = new a();
        this.g = new b();
        this.a = context;
    }

    public static c b() {
        if (h == null) {
            synchronized (c.class) {
                if (h == null) {
                    h = new c(f.d.b.n.x());
                }
            }
        }
        return h;
    }

    @Nullable
    public final f.d.b.k.e a(File file, CrashType crashType, String str, long j, long j2) {
        f.d.b.k.e eVar;
        try {
            try {
                if (file.isFile()) {
                    f.d.b.u.i.s(file);
                    return null;
                }
                boolean z = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        return f.d.b.u.i.D(new File(file, file.getName()).getAbsolutePath());
                    } catch (Throwable th) {
                        th = th;
                        eVar = null;
                        f.d.b.u.i.s(file);
                        f.d.b.d.a().c("NPTH_CATCH", th);
                        return eVar;
                    }
                }
                f.d.b.k.e b2 = f.d.b.u.i.b(file, crashType);
                try {
                    JSONObject f2 = b2.f();
                    if (b2.f() == null) {
                        f.d.b.u.i.s(file);
                    } else {
                        if (crashType == CrashType.ANR) {
                            return b2;
                        }
                        f2.put("crash_time", j);
                        f2.put("app_start_time", j2);
                        JSONObject optJSONObject = f2.optJSONObject("header");
                        if (optJSONObject == null) {
                            optJSONObject = Header.b(this.a, j).s();
                        } else if (z) {
                            f2.remove("header");
                        }
                        String optString = optJSONObject.optString("sdk_version_name", null);
                        if (optString == null) {
                            optString = "1.4.7";
                        }
                        f.d.b.k.a.m(f2, "filters", "sdk_version", optString);
                        if (f.d.b.u.i.u(f2.optJSONArray("logcat"))) {
                            f2.put("logcat", f.d.b.w.m.c(str));
                        }
                        f.d.b.k.a.m(f2, "filters", "has_dump", "true");
                        f.d.b.k.a.m(f2, "filters", "has_logcat", String.valueOf(!f.d.b.u.l.h(f2, "logcat")));
                        f.d.b.k.a.m(f2, "filters", "memory_leak", String.valueOf(f.d.b.k.a.x(str)));
                        f.d.b.k.a.m(f2, "filters", "fd_leak", String.valueOf(f.d.b.k.a.B(str)));
                        f.d.b.k.a.m(f2, "filters", "threads_leak", String.valueOf(f.d.b.k.a.D(str)));
                        f.d.b.k.a.m(f2, "filters", "is_64_devices", String.valueOf(Header.f()));
                        f.d.b.k.a.m(f2, "filters", "is_64_runtime", String.valueOf(NativeImpl.u()));
                        f.d.b.k.a.m(f2, "filters", "is_x86_devices", String.valueOf(Header.i()));
                        f.d.b.k.a.m(f2, "filters", "has_meminfo_file", String.valueOf(f.d.b.k.a.r(str)));
                        f.d.b.k.a.m(f2, "filters", "is_root", String.valueOf(f.d.b.v.b.y()));
                        f2.put("launch_did", f.d.b.q.a.a(this.a));
                        f2.put("crash_uuid", file.getName());
                        f2.put("jiffy", s.a.a());
                        try {
                            long parseLong = Long.parseLong(f.d.b.w.c.a(j, str));
                            f.d.b.k.a.m(f2, "filters", "lastAliveTime", Math.abs(parseLong - j) < 60000 ? "< 60s" : "> 60s");
                            f2.put("lastAliveTime", String.valueOf(parseLong));
                        } catch (Throwable unused) {
                            f2.put("lastAliveTime", "unknown");
                            f.d.b.k.a.m(f2, "filters", "lastAliveTime", "unknown");
                        }
                        f2.put("has_dump", "true");
                        if (f2.opt("storage") == null) {
                            f.d.b.k.a.p(f2, v.b(f.d.b.n.x()));
                        }
                        if (Header.j(optJSONObject)) {
                            f.d.b.k.a.m(f2, "filters", "unauthentic_version", "unauthentic_version");
                        }
                        f.d.b.k.d.c(f2);
                        b2.f().put("upload_scene", "launch_scan");
                        if (z) {
                            JSONObject jSONObject = new JSONObject();
                            f2.put("event_type", "start_crash");
                            f2.put(InnerShareParams.STACK, f2.remove("data"));
                            jSONObject.put("data", new JSONArray().put(f2));
                            jSONObject.put("header", optJSONObject);
                            b2.d(jSONObject);
                        } else {
                            f2.put("isJava", 1);
                        }
                    }
                    return b2;
                } catch (Throwable th2) {
                    th = th2;
                    eVar = b2;
                    f.d.b.u.i.s(file);
                    f.d.b.d.a().c("NPTH_CATCH", th);
                    return eVar;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            eVar = null;
        }
    }

    public final JSONObject c(f.d.b.v.b bVar) {
        JSONObject k = bVar.k();
        if (k != null && k.length() != 0) {
            return k;
        }
        if (f.d.b.n.t()) {
            bVar.x();
        }
        if (!bVar.j()) {
            bVar.w();
            return null;
        }
        if (!bVar.p()) {
            bVar.w();
            return null;
        }
        if (bVar.r()) {
            bVar.w();
            return null;
        }
        bVar.m();
        return bVar.v();
    }

    public final void d(f fVar) {
        f.d.b.u.i.s(f.d.b.u.n.c(this.a, fVar.a));
        f.d.b.u.i.s(f.d.b.u.n.h(this.a, fVar.a));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(5:37|38|39|(1:41)(1:70)|42)|(1:(3:68|69|20))(2:46|47)|48|49|50|51|(1:53)|54|55|20) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0163, code lost:
    
        r0 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(f.d.b.t.c.f r21, boolean r22, @androidx.annotation.Nullable f.d.b.w.j r23) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.b.t.c.e(f.d.b.t.c$f, boolean, f.d.b.w.j):void");
    }

    public final void g(File file, f fVar) {
    }

    public final void h(HashMap<String, f> hashMap) {
        File[] listFiles = f.d.b.u.n.w(this.a).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file = listFiles[i];
            try {
                if (file.isDirectory() && file.getName().endsWith("G")) {
                    String name = file.getName();
                    f fVar = hashMap.get(name);
                    if (fVar == null) {
                        fVar = new f(name);
                        hashMap.put(name, fVar);
                    }
                    JSONArray b2 = f.d.b.v.c.b(f.d.b.u.n.L(file), f.d.b.u.n.M(file));
                    int length = b2.length();
                    fVar.g = length;
                    if (length > 0) {
                        try {
                            f.d.b.u.i.m(f.d.b.u.n.N(file), b2, false);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    f.d.b.u.i.s(file);
                }
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
                f.d.b.u.i.s(file);
            }
        }
    }

    public final void i(HashMap<String, f> hashMap, f fVar) {
        File[] listFiles = f.d.b.u.n.p(this.a).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file = listFiles[i];
            try {
                if (file.isDirectory() && file.getName().endsWith("G")) {
                    String name = file.getName();
                    f fVar2 = hashMap.get(name);
                    if (fVar2 == null) {
                        fVar2 = new f(name);
                        hashMap.put(name, fVar2);
                    }
                    fVar2.f952c.add(new e(file, CrashType.NATIVE));
                } else {
                    f.d.b.u.i.s(file);
                }
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
                f.d.b.u.i.s(file);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005b, code lost:
    
        if (r0.equals("launch") == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(java.util.HashMap<java.lang.String, f.d.b.t.c.f> r12, f.d.b.t.c.f r13, java.io.File r14, java.lang.String r15) {
        /*
            r11 = this;
            java.lang.String r0 = "G"
            boolean r0 = r15.endsWith(r0)
            if (r0 == 0) goto Lcd
            java.lang.String r0 = "_"
            java.lang.String[] r0 = r15.split(r0)
            int r1 = r0.length
            r2 = 5
            r3 = 0
            if (r1 >= r2) goto L1e
            java.util.List<f.d.b.t.c$e> r12 = r13.b
            f.d.b.t.c$e r13 = new f.d.b.t.c$e
            r13.<init>(r14, r3)
            r12.add(r13)
            return
        L1e:
            r1 = 0
            r2 = r0[r1]     // Catch: java.lang.Throwable -> La3
            long r4 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> La3
            r2 = 4
            r2 = r0[r2]     // Catch: java.lang.Throwable -> La3
            long r6 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> La3
            r13 = 2
            r2 = r0[r13]
            r8 = 1
            r0 = r0[r8]
            r0.hashCode()
            r9 = -1
            int r10 = r0.hashCode()
            switch(r10) {
                case -1109843021: goto L55;
                case 96741: goto L4a;
                case 3254818: goto L3f;
                default: goto L3d;
            }
        L3d:
            r1 = -1
            goto L5e
        L3f:
            java.lang.String r1 = "java"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L48
            goto L3d
        L48:
            r1 = 2
            goto L5e
        L4a:
            java.lang.String r13 = "anr"
            boolean r13 = r0.equals(r13)
            if (r13 != 0) goto L53
            goto L3d
        L53:
            r1 = 1
            goto L5e
        L55:
            java.lang.String r13 = "launch"
            boolean r13 = r0.equals(r13)
            if (r13 != 0) goto L5e
            goto L3d
        L5e:
            switch(r1) {
                case 0: goto L68;
                case 1: goto L65;
                case 2: goto L62;
                default: goto L61;
            }
        L61:
            goto L6a
        L62:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.JAVA
            goto L6a
        L65:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.ANR
            goto L6a
        L68:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.LAUNCH
        L6a:
            java.lang.Object r13 = r12.get(r2)
            f.d.b.t.c$f r13 = (f.d.b.t.c.f) r13
            if (r13 != 0) goto L7a
            f.d.b.t.c$f r13 = new f.d.b.t.c$f
            r13.<init>(r2)
            r12.put(r2, r13)
        L7a:
            f.d.b.t.c$e r12 = new f.d.b.t.c$e
            r12.<init>(r14, r4, r3)
            r12.f949c = r6
            f.d.b.t.c$e r14 = r13.f953d
            if (r14 == 0) goto L8d
            long r0 = r14.b
            long r4 = r12.b
            int r14 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r14 <= 0) goto L9d
        L8d:
            if (r3 == 0) goto L9d
            com.apm.insight.CrashType r14 = com.apm.insight.CrashType.ANR
            if (r3 == r14) goto L9d
            java.lang.String r14 = "ignore"
            boolean r14 = r15.contains(r14)
            if (r14 != 0) goto L9d
            r13.f953d = r12
        L9d:
            java.util.List<f.d.b.t.c$e> r13 = r13.b
            r13.add(r12)
            goto Ld0
        La3:
            java.util.List<f.d.b.t.c$e> r12 = r13.b
            f.d.b.t.c$e r13 = new f.d.b.t.c$e
            r13.<init>(r14, r3)
            r12.add(r13)
            f.d.b.f r12 = f.d.b.d.a()
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "err format crashTime:"
            r14.append(r0)
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            java.lang.String r14 = "NPTH_CATCH"
            r12.c(r14, r13)
            return
        Lcd:
            f.d.b.u.i.s(r14)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.b.t.c.j(java.util.HashMap, f.d.b.t.c$f, java.io.File, java.lang.String):void");
    }

    public void k(boolean z) {
        if (!Npth.isStopUpload() && z) {
            t();
            y();
            f.d.b.e.a.a();
        }
    }

    public final boolean l(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith(BuildConfig.FLAVOR)) {
                return true;
            }
        }
        return false;
    }

    public void m() {
        try {
            if (!this.f944e && f.d.b.u.a.i(f.d.b.n.x())) {
                r.b().e(this.g);
            }
        } catch (Throwable unused) {
        }
    }

    public final void n(f fVar, boolean z, @Nullable f.d.b.w.j jVar) {
        Iterator<e> it;
        boolean z2;
        JSONObject c2;
        e eVar;
        if (fVar.f952c.size() <= 1 && fVar.f952c.isEmpty()) {
            fVar.f954e = fVar.f953d;
            return;
        }
        boolean c3 = f.d.b.u.o.c(this.a);
        fVar.f954e = fVar.f953d;
        f.d.b.v.b bVar = new f.d.b.v.b(this.a);
        Iterator<e> it2 = fVar.f952c.iterator();
        while (it2.hasNext()) {
            e next = it2.next();
            File file = next.a;
            try {
                bVar.e(file);
                c2 = c(bVar);
            } catch (Throwable th) {
                th = th;
                it = it2;
            }
            if (c2 != null && c2.length() != 0) {
                if (c2.length() != 0) {
                    if (z) {
                        it = it2;
                        z2 = c3;
                        if (jVar != null && !jVar.c("default")) {
                            bVar.w();
                        }
                    } else {
                        long optLong = c2.optLong("crash_time");
                        try {
                            eVar = fVar.f954e;
                        } catch (Throwable th2) {
                            th = th2;
                            it = it2;
                            z2 = c3;
                            f.d.b.d.a().c("NPTH_CATCH", th);
                            f.d.b.u.i.s(file);
                            c3 = z2;
                            it2 = it;
                        }
                        if (eVar == null) {
                            fVar.f954e = next;
                            fVar.f955f = true;
                            if (jVar == null || jVar.c("default")) {
                                it = it2;
                                z2 = c3;
                            } else {
                                bVar.w();
                            }
                        } else {
                            it = it2;
                            try {
                            } catch (Throwable th3) {
                                th = th3;
                                z2 = c3;
                            }
                            if (fVar.f955f) {
                                z2 = c3;
                            } else {
                                z2 = c3;
                                try {
                                } catch (Throwable th4) {
                                    th = th4;
                                    f.d.b.d.a().c("NPTH_CATCH", th);
                                    f.d.b.u.i.s(file);
                                    c3 = z2;
                                    it2 = it;
                                }
                                if (optLong < eVar.b) {
                                    fVar.f954e = next;
                                    if (jVar == null || jVar.c("default")) {
                                        if (!l(file)) {
                                            g(file, fVar);
                                        }
                                        fVar.f955f = true;
                                    } else {
                                        bVar.w();
                                        c3 = z2;
                                        it2 = it;
                                    }
                                }
                            }
                            f.d.b.k.a.m(c2, "filters", "aid", String.valueOf(c2.optJSONObject("header").opt("aid")));
                        }
                    }
                    f.d.b.k.a.m(c2, "filters", "start_uuid", fVar.a);
                    f.d.b.k.a.m(c2, "filters", "crash_thread_name", c2.optString("crash_thread_name", "unknown"));
                    if (z2) {
                        try {
                            d.b bVar2 = new d.b(c2, CrashType.NATIVE);
                            JSONArray jSONArray = null;
                            File a2 = f.d.b.k.b.a(file);
                            try {
                                if (a2.exists()) {
                                    jSONArray = new JSONArray(f.d.b.u.i.z(a2));
                                }
                            } catch (Throwable unused) {
                            }
                            if (jSONArray == null) {
                                jSONArray = u.b().h(bVar2.b() == -1 ? System.currentTimeMillis() : bVar2.b());
                            }
                            f.d.b.k.b.j(c2, f.d.b.k.b.f(bVar2.c(), bVar2.a(), jSONArray), new d(file, fVar));
                            if (!bVar.w()) {
                                bVar.s();
                            }
                            f.d.b.w.i.b(f.d.b.u.n.h(f.d.b.n.x(), fVar.a), file.getName());
                        } catch (Throwable th5) {
                            th = th5;
                            f.d.b.d.a().c("NPTH_CATCH", th);
                            f.d.b.u.i.s(file);
                            c3 = z2;
                            it2 = it;
                        }
                    }
                    f.d.b.t.d.b(CrashType.NATIVE, c2);
                } else {
                    it = it2;
                    z2 = c3;
                }
                c3 = z2;
                it2 = it;
            }
            it = it2;
            z2 = c3;
            bVar.w();
            c3 = z2;
            it2 = it;
        }
    }

    public final void p(HashMap<String, f> hashMap, f fVar) {
        File[] listFiles = f.d.b.u.n.b(this.a).listFiles();
        if (listFiles == null) {
            return;
        }
        Arrays.sort(listFiles, Collections.reverseOrder());
        for (File file : listFiles) {
            try {
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
            if (!f.d.b.i.b.a().d(file.getAbsolutePath())) {
                if (!f.d.b.u.i.H(file) && !f.d.b.m.a.c().q(file.getName())) {
                    if (!file.isFile()) {
                        j(hashMap, fVar, file, file.getName());
                    }
                }
            }
            f.d.b.u.i.s(file);
        }
    }

    public final void r(HashMap<String, f> hashMap, f fVar) {
        f.d.b.u.i.s(f.d.b.u.n.g(this.a));
    }

    public boolean s() {
        return this.f944e;
    }

    public final void t() {
        if (this.f942c != null) {
            return;
        }
        this.f942c = new f("old_uuid");
        HashMap<String, f> hashMap = new HashMap<>();
        this.f943d = hashMap;
        h(hashMap);
        p(this.f943d, this.f942c);
        r(this.f943d, this.f942c);
        i(this.f943d, this.f942c);
        n(this.f942c, true, null);
        e(this.f942c, true, null);
        this.f942c = null;
        if (this.f943d.isEmpty()) {
            v();
        } else {
            w();
        }
    }

    public final void u() {
        if (this.f944e || this.f943d == null) {
            return;
        }
        if (!f.d.b.u.o.c(this.a)) {
            v();
        }
        boolean x = x();
        f.d.b.w.j jVar = new f.d.b.w.j(this.a);
        Iterator<f> it = this.f943d.values().iterator();
        while (it.hasNext()) {
            n(it.next(), x, jVar);
        }
        Iterator<f> it2 = this.f943d.values().iterator();
        while (it2.hasNext()) {
            e(it2.next(), x, jVar);
        }
        Iterator<f> it3 = this.f943d.values().iterator();
        while (it3.hasNext()) {
            d(it3.next());
        }
        f.d.b.u.i.s(f.d.b.u.n.K(this.a));
        jVar.a();
        f.d.b.w.c.b();
        v();
    }

    public final void v() {
        this.f944e = true;
        this.f943d = null;
        NativeImpl.B();
    }

    public final void w() {
        if (this.f944e) {
            return;
        }
        if (!f.d.b.u.o.c(this.a) || (System.currentTimeMillis() - f.d.b.n.A() <= 5000 && f.d.b.n.z().isApmExists() && !Npth.hasCrash())) {
            r.b().f(this.f945f, 5000L);
        } else {
            u();
        }
    }

    public final boolean x() {
        if (this.b == -1) {
            if (f.d.b.w.b.j() && f.d.b.w.b.s()) {
                this.b = 1;
            } else {
                this.b = 0;
            }
        }
        return this.b == 1;
    }

    public final void y() {
        File[] listFiles = f.d.b.u.n.E(this.a).listFiles();
        if (listFiles == null) {
            return;
        }
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file = listFiles[i];
            if (file.getName().endsWith(".atmp")) {
                f.d.b.a.a.a().d(file.getAbsolutePath());
            } else {
                try {
                    f.d.b.k.e E = f.d.b.u.i.E(file.getAbsolutePath());
                    if (E != null) {
                        if (E.f() != null) {
                            E.f().put("upload_scene", "launch_scan");
                        }
                        if (com.apm.insight.k.f.k(com.apm.insight.k.f.w(), E.l(), E.j(), E.n(), E.o())) {
                            f.d.b.u.i.s(file);
                            f.d.b.u.i.t(E.h());
                        }
                    } else {
                        f.d.b.u.i.s(file);
                    }
                } catch (Throwable th) {
                    f.d.b.d.a().c("NPTH_CATCH", th);
                }
            }
        }
    }
}
