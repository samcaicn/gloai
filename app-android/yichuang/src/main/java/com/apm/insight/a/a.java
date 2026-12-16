package com.apm.insight.a;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.apm.insight.Npth;
import com.apm.insight.entity.e;
import com.apm.insight.f;
import com.apm.insight.g;
import com.apm.insight.l.i;
import com.apm.insight.l.k;
import com.apm.insight.l.l;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.log.ILog;
import com.apm.insight.log.VLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements ICrashCallback {

    /* renamed from: c, reason: collision with root package name */
    private static volatile a f520c;

    /* renamed from: a, reason: collision with root package name */
    private volatile b f521a = new b() { // from class: com.apm.insight.a.a.1
        @Override // com.apm.insight.a.b
        public void a(String str) {
            try {
                try {
                    ILog vLog = VLog.getInstance(str);
                    if (vLog != null) {
                        vLog.asyncFlush();
                    } else if (TextUtils.equals(f.f(), str)) {
                        VLog.flush();
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                if (TextUtils.equals(f.f(), str)) {
                    VLog.flush();
                }
            }
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private volatile c f522b = new c() { // from class: com.apm.insight.a.a.2
        @Override // com.apm.insight.a.c
        public List<String> a(String str, String str2, long j) {
            try {
                try {
                    ILog vLog = VLog.getInstance(str);
                    int e = com.apm.insight.runtime.a.e(str);
                    if (vLog != null) {
                        return vLog.getFiles((j / 1000) - e, j / 1000);
                    }
                    if (TextUtils.equals(f.f(), str)) {
                        return VLog.getLogFiles(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName().equals(str2), (j / 1000) - e, j / 1000, 2);
                    }
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            } catch (Throwable unused2) {
                if (TextUtils.equals(f.f(), str)) {
                    return VLog.getLogFiles(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName().equals(str2), (j / 1000) - 3600, j / 1000, 2);
                }
                return null;
            }
        }
    };
    private volatile boolean d = false;

    private a() {
        Npth.registerCrashCallback(this, CrashType.ALL);
    }

    public static a a() {
        if (f520c == null) {
            synchronized (a.class) {
                if (f520c == null) {
                    f520c = new a();
                }
            }
        }
        return f520c;
    }

    public static e a(String str, List<String> list, String str2) {
        String c2;
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        e eVar = new e();
        if (TextUtils.isEmpty(str)) {
            Map<String, Object> a2 = g.a().a();
            if (a2 != null) {
                eVar.d(String.valueOf(a2.get("aid")));
                c2 = g.c().a();
            }
            eVar.e(str2);
            eVar.a(list2);
            return eVar;
        }
        eVar.d(str);
        c2 = c(str);
        eVar.c(c2);
        eVar.e(str2);
        eVar.a(list2);
        return eVar;
    }

    private void a(String str, CrashType crashType, long j, String str2, String str3) {
        try {
            if (this.f521a != null) {
                try {
                    this.f521a.a(str);
                } catch (Throwable th) {
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                }
            }
            File file = new File(o.i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), crashType.getName() + "_" + str + "_" + str2 + ".atmp");
            if (file.exists()) {
                return;
            }
            file.getParentFile().mkdirs();
            Properties properties = new Properties();
            properties.setProperty("aid", str);
            properties.setProperty("process_name", str3);
            properties.setProperty("crash_time", String.valueOf(j));
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    properties.store(fileOutputStream2, "");
                    fileOutputStream2.close();
                    k.a(fileOutputStream2);
                } catch (Throwable unused) {
                    fileOutputStream = fileOutputStream2;
                    k.a(fileOutputStream);
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th2) {
            com.apm.insight.b.a().a("NPTH_CATCH", th2);
        }
    }

    public static boolean a(e eVar) {
        return (TextUtils.isEmpty(eVar.e()) || TextUtils.isEmpty(eVar.d()) || TextUtils.isEmpty(eVar.f()) || eVar.g() == null || eVar.g().size() == 0) ? false : true;
    }

    private boolean a(String str, final CrashType crashType, long j, String str2, String str3, String str4, c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || !com.apm.insight.runtime.a.d(str)) {
            return true;
        }
        b(str);
        if (cVar2 == null) {
            return false;
        }
        List<String> a2 = cVar2.a(str, str2, j);
        if (a2 != null && a2.size() > 0 && str2 != null) {
            try {
                final e a3 = a(str, a2, str2);
                if (!a(a3)) {
                    return true;
                }
                final String a4 = i.a(o.i((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), o.c(), a3.d(), a3.e(), a3.f(), a3.g());
                if (!TextUtils.isEmpty(str4)) {
                    i.a(str4);
                }
                try {
                    Runnable runnable = new Runnable() { // from class: com.apm.insight.a.a.3
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean a5 = com.apm.insight.k.e.a().a(a3.e(), a3.d(), a3.f(), a3.g());
                            q.a((Object) ("upload ALog " + a3.g()));
                            if (a5) {
                                i.a(a4);
                            }
                        }
                    };
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        try {
                            com.apm.insight.runtime.q.b().a(runnable);
                        } catch (Throwable unused) {
                        }
                    } else {
                        runnable.run();
                    }
                } catch (Throwable th) {
                    th = th;
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return true;
    }

    private void b(String str) {
        if (this.f521a != null) {
            try {
                this.f521a.a(str);
            } catch (Throwable th) {
                com.apm.insight.b.a().a("NPTH_CATCH", th);
            }
        }
    }

    private static String c(String str) {
        com.apm.applog.a a2;
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (TextUtils.equals(f.f(), str)) {
                Object a3 = f.a();
                if (ZeusTransformUtils.instanceOf(a3, MonitorCrash.class)) {
                    str2 = ((MonitorCrash) ZeusTransformUtils.preCheckCast(a3, MonitorCrash.class, "com.byted.broadcast.lite")).config().getDeviceId();
                }
            } else {
                MonitorCrash a4 = f.a(str);
                if (a4 != null) {
                    str2 = a4.config().getDeviceId();
                }
            }
            return (!TextUtils.isEmpty(str2) || (a2 = com.apm.applog.a.a(str)) == null) ? str2 : a2.j();
        } catch (Throwable unused) {
            return null;
        }
    }

    public void a(CrashType crashType, long j, String str, JSONArray jSONArray) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String b2 = l.b(jSONArray.optJSONObject(i), "header", "aid");
                if (com.apm.insight.runtime.a.d(b2)) {
                    a(b2, crashType, j, str, com.apm.insight.l.a.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                }
            }
        }
    }

    public void a(String str) {
        FileInputStream fileInputStream;
        Properties properties = new Properties();
        CrashType crashType = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                properties.load(fileInputStream);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            fileInputStream = null;
        }
        k.a(fileInputStream);
        try {
            long longValue = Long.decode(properties.getProperty("crash_time")).longValue();
            String name = new File(str).getName();
            if (name.startsWith(CrashType.LAUNCH.getName())) {
                crashType = CrashType.LAUNCH;
            } else if (name.startsWith(CrashType.JAVA.getName())) {
                crashType = CrashType.JAVA;
            } else if (name.startsWith(CrashType.ANR.getName())) {
                crashType = CrashType.ANR;
            } else if (name.startsWith(CrashType.DART.getName())) {
                crashType = CrashType.DART;
            } else if (name.startsWith(CrashType.NATIVE.getName())) {
                crashType = CrashType.NATIVE;
            }
            CrashType crashType2 = crashType;
            String property = properties.getProperty("process_name");
            String substring = name.substring(name.lastIndexOf(95) + 1, name.length() - 5);
            String property2 = properties.getProperty("aid");
            if (TextUtils.isEmpty(property2)) {
                property2 = f.f();
            }
            if (a(property2, crashType2, longValue, property, substring, str, this.f522b)) {
                i.a(str);
            }
        } catch (Throwable unused3) {
            i.a(str);
        }
    }

    public void b() {
        if (this.f521a != null) {
            try {
                Map<String, MonitorCrash> b2 = f.b();
                if (b2 != null) {
                    Iterator<String> it = b2.keySet().iterator();
                    while (it.hasNext()) {
                        this.f521a.a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
                    }
                }
            } catch (Throwable th) {
                com.apm.insight.b.a().a("NPTH_CATCH", th);
            }
        }
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(CrashType crashType, String str, Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }
}
