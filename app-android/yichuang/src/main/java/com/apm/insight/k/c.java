package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.entity.b;
import com.apm.insight.k.d;
import com.apm.insight.l.w;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.r;
import com.apm.insight.runtime.t;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c {
    private static volatile c d;

    /* renamed from: a, reason: collision with root package name */
    List<File> f665a;

    /* renamed from: b, reason: collision with root package name */
    List<File> f666b;

    /* renamed from: c, reason: collision with root package name */
    private Context f667c;
    private int e;
    private b f;
    private HashMap<String, b> g;
    private volatile boolean h;
    private Runnable i;
    private Runnable j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        File f676a;

        /* renamed from: b, reason: collision with root package name */
        long f677b;

        /* renamed from: c, reason: collision with root package name */
        long f678c;
        CrashType d;
        String e;

        a(File file, long j, CrashType crashType) {
            this.f677b = -1L;
            this.f678c = -1L;
            this.f676a = file;
            this.f677b = j;
            this.d = crashType;
            this.e = file.getName();
        }

        a(File file, CrashType crashType) {
            this.f677b = -1L;
            this.f678c = -1L;
            this.f676a = file;
            this.d = crashType;
            this.e = file.getName();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        String f679a;
        a d;
        a e;

        /* renamed from: b, reason: collision with root package name */
        List<a> f680b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        List<a> f681c = new ArrayList();
        boolean f = false;
        int g = 0;

        b(String str) {
            this.f679a = str;
        }
    }

    private c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f665a = new ArrayList();
        this.f666b = new ArrayList();
        this.e = -1;
        this.h = false;
        this.i = new Runnable() { // from class: com.apm.insight.k.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.g();
            }
        };
        this.j = new Runnable() { // from class: com.apm.insight.k.c.2
            @Override // java.lang.Runnable
            public void run() {
                c.this.e();
            }
        };
        this.f667c = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    private com.apm.insight.entity.e a(File file, CrashType crashType, String str, long j, long j2) {
        com.apm.insight.entity.e eVar;
        try {
            try {
                if (file.isFile()) {
                    com.apm.insight.l.i.a(file);
                    return null;
                }
                boolean z = crashType == CrashType.LAUNCH;
                if (crashType == null) {
                    try {
                        return com.apm.insight.l.i.d(new File(file, file.getName()).getAbsolutePath());
                    } catch (Throwable th) {
                        th = th;
                        eVar = null;
                        com.apm.insight.l.i.a(file);
                        com.apm.insight.b.a().a("NPTH_CATCH", th);
                        return eVar;
                    }
                }
                eVar = com.apm.insight.l.i.a(file, crashType);
                try {
                    JSONObject b2 = eVar.b();
                    if (eVar.b() == null) {
                        com.apm.insight.l.i.a(file);
                        return eVar;
                    }
                    if (crashType == CrashType.ANR) {
                        return eVar;
                    }
                    b2.put("crash_time", j);
                    b2.put("app_start_time", j2);
                    JSONObject optJSONObject = b2.optJSONObject("header");
                    if (optJSONObject == null) {
                        optJSONObject = Header.a(this.f667c, j).g();
                    } else if (z) {
                        b2.remove("header");
                    }
                    String optString = optJSONObject.optString("sdk_version_name", null);
                    if (optString == null) {
                        optString = "1.4.7";
                    }
                    com.apm.insight.entity.a.a(b2, "filters", "sdk_version", optString);
                    if (com.apm.insight.l.i.a(b2.optJSONArray("logcat"))) {
                        b2.put("logcat", com.apm.insight.runtime.l.b(str));
                    }
                    com.apm.insight.entity.a.a(b2, "filters", "has_dump", "true");
                    com.apm.insight.entity.a.a(b2, "filters", "has_logcat", String.valueOf(com.apm.insight.l.l.a(b2, "logcat") ? false : true));
                    com.apm.insight.entity.a.a(b2, "filters", "memory_leak", String.valueOf(com.apm.insight.entity.a.b(str)));
                    com.apm.insight.entity.a.a(b2, "filters", "fd_leak", String.valueOf(com.apm.insight.entity.a.c(str)));
                    com.apm.insight.entity.a.a(b2, "filters", "threads_leak", String.valueOf(com.apm.insight.entity.a.d(str)));
                    com.apm.insight.entity.a.a(b2, "filters", "is_64_devices", String.valueOf(Header.a()));
                    com.apm.insight.entity.a.a(b2, "filters", "is_64_runtime", String.valueOf(NativeImpl.e()));
                    com.apm.insight.entity.a.a(b2, "filters", "is_x86_devices", String.valueOf(Header.b()));
                    com.apm.insight.entity.a.a(b2, "filters", "has_meminfo_file", String.valueOf(com.apm.insight.entity.a.a(str)));
                    com.apm.insight.entity.a.a(b2, "filters", "is_root", String.valueOf(com.apm.insight.nativecrash.b.m()));
                    b2.put("launch_did", com.apm.insight.i.a.a(this.f667c));
                    b2.put("crash_uuid", file.getName());
                    b2.put("jiffy", r.a.a());
                    try {
                        long parseLong = Long.parseLong(com.apm.insight.runtime.b.a(j, str));
                        com.apm.insight.entity.a.a(b2, "filters", "lastAliveTime", Math.abs(parseLong - j) < 60000 ? "< 60s" : "> 60s");
                        b2.put("lastAliveTime", String.valueOf(parseLong));
                    } catch (Throwable unused) {
                        b2.put("lastAliveTime", EnvironmentCompat.MEDIA_UNKNOWN);
                        com.apm.insight.entity.a.a(b2, "filters", "lastAliveTime", EnvironmentCompat.MEDIA_UNKNOWN);
                    }
                    b2.put("has_dump", "true");
                    if (b2.opt("storage") == null) {
                        com.apm.insight.entity.a.a(b2, w.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                    }
                    if (Header.b(optJSONObject)) {
                        com.apm.insight.entity.a.a(b2, "filters", "unauthentic_version", "unauthentic_version");
                    }
                    com.apm.insight.entity.d.b(b2);
                    eVar.b().put("upload_scene", "launch_scan");
                    if (!z) {
                        b2.put("isJava", 1);
                        return eVar;
                    }
                    JSONObject jSONObject = new JSONObject();
                    b2.put("event_type", "start_crash");
                    b2.put("stack", b2.remove("data"));
                    jSONObject.put("data", new JSONArray().put(b2));
                    jSONObject.put("header", optJSONObject);
                    eVar.a(jSONObject);
                    return eVar;
                } catch (Throwable th2) {
                    th = th2;
                    com.apm.insight.l.i.a(file);
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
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

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    d = new c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                }
            }
        }
        return d;
    }

    private JSONObject a(com.apm.insight.nativecrash.b bVar) {
        JSONObject d2 = bVar.d();
        if (d2 != null && d2.length() != 0) {
            return d2;
        }
        if (com.apm.insight.g.d()) {
            bVar.l();
        }
        if (!bVar.c()) {
            bVar.k();
            return null;
        }
        if (!bVar.f()) {
            bVar.k();
            return null;
        }
        if (bVar.g()) {
            bVar.k();
            return null;
        }
        bVar.e();
        return bVar.j();
    }

    private void a(b bVar) {
        com.apm.insight.l.i.a(com.apm.insight.l.o.a(this.f667c, bVar.f679a));
        com.apm.insight.l.i.a(com.apm.insight.l.o.b(this.f667c, bVar.f679a));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(5:41|42|43|(1:45)(1:86)|46)|(2:81|(4:85|23|24|25))(3:50|51|52)|53|54|55|56|57|58|59|60|(1:62)|63|64|65|25) */
    /* JADX WARN: Can't wrap try/catch for region: R(19:41|42|43|(1:45)(1:86)|46|(2:81|(4:85|23|24|25))(3:50|51|52)|53|54|55|56|57|58|59|60|(1:62)|63|64|65|25) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0192, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0194, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x012b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00a1, code lost:
    
        if (com.apm.insight.k.f.a(r2.a(), r3.toString(), false).a() != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(final com.apm.insight.k.c.b r22, boolean r23, com.apm.insight.runtime.i r24) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.c.a(com.apm.insight.k.c$b, boolean, com.apm.insight.runtime.i):void");
    }

    private void a(File file, b bVar) {
    }

    private void a(HashMap<String, b> hashMap) {
        File[] listFiles = com.apm.insight.l.o.f(this.f667c).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file = listFiles[i];
            try {
                if (file.isDirectory() && file.getName().endsWith("G")) {
                    String name = file.getName();
                    b bVar = (b) ZeusTransformUtils.preCheckCast(hashMap.get(name), b.class, "com.byted.broadcast.lite");
                    if (bVar == null) {
                        bVar = new b(name);
                        hashMap.put(name, bVar);
                    }
                    JSONArray a2 = com.apm.insight.nativecrash.c.a(com.apm.insight.l.o.l(file), com.apm.insight.l.o.m(file));
                    bVar.g = a2.length();
                    if (bVar.g > 0) {
                        try {
                            com.apm.insight.l.i.a(com.apm.insight.l.o.n(file), a2, false);
                        } catch (Throwable unused) {
                        }
                    }
                } else {
                    com.apm.insight.l.i.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.b.a().a("NPTH_CATCH", th);
                com.apm.insight.l.i.a(file);
            }
        }
    }

    private void a(HashMap<String, b> hashMap, b bVar) {
        File[] listFiles = com.apm.insight.l.o.d(this.f667c).listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return;
        }
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file = listFiles[i];
            try {
                if (file.isDirectory() && file.getName().endsWith("G")) {
                    String name = file.getName();
                    b bVar2 = (b) ZeusTransformUtils.preCheckCast(hashMap.get(name), b.class, "com.byted.broadcast.lite");
                    if (bVar2 == null) {
                        bVar2 = new b(name);
                        hashMap.put(name, bVar2);
                    }
                    bVar2.f681c.add(new a(file, CrashType.NATIVE));
                } else {
                    com.apm.insight.l.i.a(file);
                }
            } catch (Throwable th) {
                com.apm.insight.b.a().a("NPTH_CATCH", th);
                com.apm.insight.l.i.a(file);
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
    private void a(java.util.HashMap<java.lang.String, com.apm.insight.k.c.b> r12, com.apm.insight.k.c.b r13, java.io.File r14, java.lang.String r15) {
        /*
            r11 = this;
            java.lang.String r0 = "G"
            boolean r0 = r15.endsWith(r0)
            if (r0 == 0) goto Ld7
            java.lang.String r0 = "_"
            java.lang.String[] r0 = r15.split(r0)
            int r1 = r0.length
            r2 = 5
            r3 = 0
            if (r1 >= r2) goto L1e
            java.util.List<com.apm.insight.k.c$a> r12 = r13.f680b
            com.apm.insight.k.c$a r13 = new com.apm.insight.k.c$a
            r13.<init>(r14, r3)
            r12.add(r13)
            return
        L1e:
            r1 = 0
            r2 = r0[r1]     // Catch: java.lang.Throwable -> Lad
            long r4 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> Lad
            r2 = 4
            r2 = r0[r2]     // Catch: java.lang.Throwable -> Lad
            long r6 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> Lad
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
            java.lang.Class<com.apm.insight.k.c$b> r0 = com.apm.insight.k.c.b.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r13 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, r0, r1)
            com.apm.insight.k.c$b r13 = (com.apm.insight.k.c.b) r13
            if (r13 != 0) goto L82
            com.apm.insight.k.c$b r13 = new com.apm.insight.k.c$b
            r13.<init>(r2)
            r12.put(r2, r13)
        L82:
            com.apm.insight.k.c$a r12 = new com.apm.insight.k.c$a
            r12.<init>(r14, r4, r3)
            r12.f678c = r6
            com.apm.insight.k.c$a r14 = r13.d
            if (r14 == 0) goto L97
            com.apm.insight.k.c$a r14 = r13.d
            long r0 = r14.f677b
            long r4 = r12.f677b
            int r14 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r14 <= 0) goto La7
        L97:
            if (r3 == 0) goto La7
            com.apm.insight.CrashType r14 = com.apm.insight.CrashType.ANR
            if (r3 == r14) goto La7
            java.lang.String r14 = "ignore"
            boolean r14 = r15.contains(r14)
            if (r14 != 0) goto La7
            r13.d = r12
        La7:
            java.util.List<com.apm.insight.k.c$a> r13 = r13.f680b
            r13.add(r12)
            goto Lda
        Lad:
            java.util.List<com.apm.insight.k.c$a> r12 = r13.f680b
            com.apm.insight.k.c$a r13 = new com.apm.insight.k.c$a
            r13.<init>(r14, r3)
            r12.add(r13)
            com.apm.insight.c r12 = com.apm.insight.b.a()
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "err format crashTime:"
            r14.append(r0)
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            java.lang.String r14 = "NPTH_CATCH"
            r12.a(r14, r13)
            return
        Ld7:
            com.apm.insight.l.i.a(r14)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.c.a(java.util.HashMap, com.apm.insight.k.c$b, java.io.File, java.lang.String):void");
    }

    private boolean a(File file) {
        String[] list = file.list();
        if (list == null) {
            return false;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str) && str.endsWith("")) {
                return true;
            }
        }
        return false;
    }

    private void b(final b bVar, boolean z, com.apm.insight.runtime.i iVar) {
        boolean z2;
        JSONObject a2;
        if (bVar.f681c.size() <= 1 && bVar.f681c.isEmpty()) {
            bVar.e = bVar.d;
            return;
        }
        boolean b2 = com.apm.insight.l.p.b(this.f667c);
        bVar.e = bVar.d;
        com.apm.insight.nativecrash.b bVar2 = new com.apm.insight.nativecrash.b(this.f667c);
        Iterator<a> it = bVar.f681c.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            final File file = aVar.f676a;
            try {
                bVar2.a(file);
                a2 = a(bVar2);
            } catch (Throwable th) {
                th = th;
                z2 = b2;
            }
            if (a2 != null && a2.length() != 0) {
                if (a2.length() != 0) {
                    if (z) {
                        z2 = b2;
                        if (iVar != null && !iVar.a("default")) {
                            bVar2.k();
                        }
                    } else {
                        long optLong = a2.optLong("crash_time");
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            z2 = b2;
                        }
                        if (bVar.e == null) {
                            bVar.e = aVar;
                            bVar.f = true;
                            if (iVar == null || iVar.a("default")) {
                                z2 = b2;
                            } else {
                                bVar2.k();
                            }
                        } else {
                            if (bVar.f) {
                                z2 = b2;
                            } else {
                                z2 = b2;
                                try {
                                } catch (Throwable th3) {
                                    th = th3;
                                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                                    com.apm.insight.l.i.a(file);
                                    b2 = z2;
                                }
                                if (optLong < bVar.e.f677b) {
                                    bVar.e = aVar;
                                    if (iVar == null || iVar.a("default")) {
                                        if (!a(file)) {
                                            a(file, bVar);
                                        }
                                        bVar.f = true;
                                    } else {
                                        bVar2.k();
                                        b2 = z2;
                                    }
                                }
                            }
                            com.apm.insight.entity.a.a(a2, "filters", "aid", String.valueOf(a2.optJSONObject("header").opt("aid")));
                        }
                    }
                    com.apm.insight.entity.a.a(a2, "filters", "start_uuid", bVar.f679a);
                    com.apm.insight.entity.a.a(a2, "filters", "crash_thread_name", a2.optString("crash_thread_name", EnvironmentCompat.MEDIA_UNKNOWN));
                    if (z2) {
                        try {
                            d.a aVar2 = new d.a(a2, CrashType.NATIVE);
                            JSONArray jSONArray = null;
                            File a3 = com.apm.insight.entity.b.a(file);
                            try {
                                if (a3.exists()) {
                                    jSONArray = new JSONArray(com.apm.insight.l.i.c(a3));
                                }
                            } catch (Throwable unused) {
                            }
                            if (jSONArray == null) {
                                jSONArray = t.a().b(aVar2.b() == -1 ? System.currentTimeMillis() : aVar2.b());
                            }
                            com.apm.insight.entity.b.a(a2, com.apm.insight.entity.b.a(aVar2.c(), aVar2.a(), jSONArray), new b.a() { // from class: com.apm.insight.k.c.4
                                @Override // com.apm.insight.entity.b.a
                                public void a(JSONObject jSONObject) {
                                    e.a().a(jSONObject, file, com.apm.insight.l.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.f667c, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar.f679a));
                                }
                            });
                            if (!bVar2.k()) {
                                bVar2.h();
                            }
                            com.apm.insight.runtime.h.a(com.apm.insight.l.o.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar.f679a), file.getName());
                        } catch (Throwable th4) {
                            th = th4;
                            com.apm.insight.b.a().a("NPTH_CATCH", th);
                            com.apm.insight.l.i.a(file);
                            b2 = z2;
                        }
                    }
                    d.a(CrashType.NATIVE, a2);
                } else {
                    z2 = b2;
                }
                b2 = z2;
            }
            z2 = b2;
            bVar2.k();
            b2 = z2;
        }
    }

    private void b(HashMap<String, b> hashMap, b bVar) {
        File[] listFiles = com.apm.insight.l.o.a(this.f667c).listFiles();
        if (listFiles == null) {
            return;
        }
        Arrays.sort(listFiles, Collections.reverseOrder());
        for (File file : listFiles) {
            try {
            } catch (Throwable th) {
                com.apm.insight.b.a().a("NPTH_CATCH", th);
            }
            if (!com.apm.insight.e.a.a().a(file.getAbsolutePath())) {
                if (!com.apm.insight.l.i.g(file) && !com.apm.insight.g.a.a().b(file.getName())) {
                    if (!file.isFile()) {
                        a(hashMap, bVar, file, file.getName());
                    }
                }
            }
            com.apm.insight.l.i.a(file);
        }
    }

    private void c(HashMap<String, b> hashMap, b bVar) {
        com.apm.insight.l.i.a(com.apm.insight.l.o.b(this.f667c));
    }

    private void d() {
        if (this.f != null) {
            return;
        }
        this.f = new b("old_uuid");
        HashMap<String, b> hashMap = new HashMap<>();
        this.g = hashMap;
        a(hashMap);
        b(this.g, this.f);
        c(this.g, this.f);
        a(this.g, this.f);
        b(this.f, true, null);
        a(this.f, true, null);
        this.f = null;
        if (this.g.isEmpty()) {
            f();
        } else {
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.h || this.g == null) {
            return;
        }
        if (!com.apm.insight.l.p.b(this.f667c)) {
            f();
        }
        boolean h = h();
        com.apm.insight.runtime.i iVar = new com.apm.insight.runtime.i(this.f667c);
        Iterator<b> it = this.g.values().iterator();
        while (it.hasNext()) {
            b((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite"), h, iVar);
        }
        Iterator<b> it2 = this.g.values().iterator();
        while (it2.hasNext()) {
            a((b) ZeusTransformUtils.preCheckCast(it2.next(), b.class, "com.byted.broadcast.lite"), h, iVar);
        }
        Iterator<b> it3 = this.g.values().iterator();
        while (it3.hasNext()) {
            a((b) ZeusTransformUtils.preCheckCast(it3.next(), b.class, "com.byted.broadcast.lite"));
        }
        com.apm.insight.l.i.a(com.apm.insight.l.o.l(this.f667c));
        iVar.a();
        com.apm.insight.runtime.b.a();
        f();
    }

    private void f() {
        this.h = true;
        this.g = null;
        NativeImpl.i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.h) {
            return;
        }
        if (!com.apm.insight.l.p.b(this.f667c) || (System.currentTimeMillis() - com.apm.insight.g.j() <= PushUIConfigWrapper.dismissTime && com.apm.insight.g.i().isApmExists() && !Npth.hasCrash())) {
            com.apm.insight.runtime.q.b().a(this.i, PushUIConfigWrapper.dismissTime);
        } else {
            e();
        }
    }

    private boolean h() {
        if (this.e == -1) {
            if (com.apm.insight.runtime.a.b() && com.apm.insight.runtime.a.g()) {
                this.e = 1;
            } else {
                this.e = 0;
            }
        }
        return this.e == 1;
    }

    private void i() {
        File[] listFiles = com.apm.insight.l.o.i(this.f667c).listFiles();
        if (listFiles == null) {
            return;
        }
        for (int i = 0; i < listFiles.length && i < 5; i++) {
            File file = listFiles[i];
            if (file.getName().endsWith(".atmp")) {
                com.apm.insight.a.a.a().a(file.getAbsolutePath());
            } else {
                try {
                    com.apm.insight.entity.e e = com.apm.insight.l.i.e(file.getAbsolutePath());
                    if (e != null) {
                        if (e.b() != null) {
                            e.b().put("upload_scene", "launch_scan");
                        }
                        if (f.a(f.d(), e.e(), e.d(), e.f(), e.g())) {
                            com.apm.insight.l.i.a(file);
                            com.apm.insight.l.i.a(e.c());
                        }
                    } else {
                        com.apm.insight.l.i.a(file);
                    }
                } catch (Throwable th) {
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                }
            }
        }
    }

    public void a(boolean z) {
        if (!Npth.isStopUpload() && z) {
            d();
            i();
            com.apm.insight.c.a.a();
        }
    }

    public void b() {
        try {
            if (!this.h && com.apm.insight.l.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                com.apm.insight.runtime.q.b().a(this.j);
            }
        } catch (Throwable unused) {
        }
    }

    public boolean c() {
        return this.h;
    }
}
