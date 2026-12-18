package glide.d_.b.a;

import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.apm.insight.Npth;
import com.apm.insight.log.ILog;
import com.apm.insight.log.VLog;
import glide.d_.b.d;
import glide.d_.b.k.e;
import glide.d_.b.l;
import glide.d_.b.n;
import glide.d_.b.u.i;
import glide.d_.b.u.k;
import glide.d_.b.u.p;
import glide.d_.b.w.r;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements ICrashCallback {

    /* renamed from: c, reason: collision with root package name */
    public static volatile a f851c;
    public volatile glide.d_.b.a.b a = new C0028a(this);
    public volatile glide.d_.b.a.c b = new b(this);

    /* renamed from: glide.d_.b.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0028a implements glide.d_.b.a.b {
        public C0028a(a aVar) {
        }

        @Override // glide.d_.b.a.b
        public void a(String str) {
            try {
                try {
                    ILog vLog = VLog.getInstance(str);
                    if (vLog != null) {
                        vLog.asyncFlush();
                    } else if (TextUtils.equals(l.u(), str)) {
                        VLog.flush();
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                if (TextUtils.equals(l.u(), str)) {
                    VLog.flush();
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b implements glide.d_.b.a.c {
        public b(a aVar) {
        }

        @Override // glide.d_.b.a.c
        public List<String> a(String str, String str2, long j) {
            try {
                try {
                    ILog vLog = VLog.getInstance(str);
                    int p = glide.d_.b.w.b.p(str);
                    if (vLog != null) {
                        return vLog.getFiles((j / 1000) - p, j / 1000);
                    }
                    if (TextUtils.equals(l.u(), str)) {
                        return VLog.getLogFiles(n.x().getPackageName().equals(str2), (j / 1000) - p, j / 1000, 2);
                    }
                    return null;
                } catch (Throwable unused) {
                    if (TextUtils.equals(l.u(), str)) {
                        return VLog.getLogFiles(n.x().getPackageName().equals(str2), (j / 1000) - 3600, j / 1000, 2);
                    }
                    return null;
                }
            } catch (Throwable unused2) {
                return null;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ e a;
        public final /* synthetic */ CrashType b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f852c;

        public c(a aVar, e eVar, CrashType crashType, String str) {
            this.a = eVar;
            this.b = crashType;
            this.f852c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean e2 = glide.d_.b.t.e.a().e(this.a.l(), this.a.j(), this.a.n(), this.a.o());
            p.a("upload ALog " + this.a.o());
            if (e2) {
                i.t(this.f852c);
            }
        }
    }

    public a() {
        Npth.registerCrashCallback(this, CrashType.ALL);
    }

    public static a a() {
        if (f851c == null) {
            synchronized (a.class) {
                if (f851c == null) {
                    f851c = new a();
                }
            }
        }
        return f851c;
    }

    public static e b(String str, List<String> list, String str2) {
        String j;
        e eVar = new e();
        if (TextUtils.isEmpty(str)) {
            Map<String, Object> b2 = n.b().b();
            if (b2 != null) {
                eVar.k(String.valueOf(b2.get("aid")));
                j = n.q().a();
            }
            eVar.m(str2);
            eVar.c(list);
            return eVar;
        }
        eVar.k(str);
        j = j(str);
        eVar.i(j);
        eVar.m(str2);
        eVar.c(list);
        return eVar;
    }

    public static boolean f(e eVar) {
        return (TextUtils.isEmpty(eVar.l()) || TextUtils.isEmpty(eVar.j()) || TextUtils.isEmpty(eVar.n()) || eVar.o() == null || eVar.o().size() == 0) ? false : true;
    }

    public static String j(String str) {
        glide.d_.a.a i;
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (TextUtils.equals(l.u(), str)) {
                Object b2 = l.b();
                if (b2 instanceof MonitorCrash) {
                    str2 = ((MonitorCrash) b2).config().getDeviceId();
                }
            } else {
                MonitorCrash a = l.a(str);
                if (a != null) {
                    str2 = a.config().getDeviceId();
                }
            }
            return (!TextUtils.isEmpty(str2) || (i = glide.d_.a.a.i(str)) == null) ? str2 : i.f();
        } catch (Throwable unused) {
            return null;
        }
    }

    public void c(CrashType crashType, long j, String str, JSONArray jSONArray) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String i2 = glide.d_.b.u.l.i(jSONArray.optJSONObject(i), "header", "aid");
                if (glide.d_.b.w.b.o(i2)) {
                    e(i2, crashType, j, str, glide.d_.b.u.a.j(n.x()));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(java.lang.String r13) {
        /*
            r12 = this;
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lf
            r2.<init>(r13)     // Catch: java.lang.Throwable -> Lf
            r0.load(r2)     // Catch: java.lang.Throwable -> L10
            goto L10
        Lf:
            r2 = r1
        L10:
            glide.d_.b.u.k.a(r2)
            java.lang.String r2 = "crash_time"
            java.lang.String r2 = r0.getProperty(r2)     // Catch: java.lang.Throwable -> La4
            java.lang.Long r2 = java.lang.Long.decode(r2)     // Catch: java.lang.Throwable -> La4
            long r6 = r2.longValue()     // Catch: java.lang.Throwable -> La4
            java.io.File r2 = new java.io.File
            r2.<init>(r13)
            java.lang.String r2 = r2.getName()
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.LAUNCH
            java.lang.String r4 = r3.getName()
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L38
        L36:
            r5 = r3
            goto L6d
        L38:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.JAVA
            java.lang.String r4 = r3.getName()
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L45
            goto L36
        L45:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.ANR
            java.lang.String r4 = r3.getName()
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L52
            goto L36
        L52:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.DART
            java.lang.String r4 = r3.getName()
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L5f
            goto L36
        L5f:
            com.apm.insight.CrashType r3 = com.apm.insight.CrashType.NATIVE
            java.lang.String r4 = r3.getName()
            boolean r4 = r2.startsWith(r4)
            if (r4 == 0) goto L6c
            goto L36
        L6c:
            r5 = r1
        L6d:
            java.lang.String r1 = "process_name"
            java.lang.String r8 = r0.getProperty(r1)
            r1 = 95
            int r1 = r2.lastIndexOf(r1)
            int r1 = r1 + 1
            int r3 = r2.length()
            int r3 = r3 + (-5)
            java.lang.String r9 = r2.substring(r1, r3)
            java.lang.String r1 = "aid"
            java.lang.String r0 = r0.getProperty(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L95
            java.lang.String r0 = glide.d_.b.l.u()
        L95:
            r4 = r0
            glide.d_.b.a.c r11 = r12.b
            r3 = r12
            r10 = r13
            boolean r0 = r3.g(r4, r5, r6, r8, r9, r10, r11)
            if (r0 == 0) goto La3
            glide.d_.b.u.i.t(r13)
        La3:
            return
        La4:
            glide.d_.b.u.i.t(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.d_.b.a.a.d(java.lang.String):void");
    }

    public final void e(String str, CrashType crashType, long j, String str2, String str3) {
        try {
            if (this.a != null) {
                try {
                    this.a.a(str);
                } catch (Throwable th) {
                    d.a().c("NPTH_CATCH", th);
                }
            }
            File file = new File(glide.d_.b.u.n.E(n.x()), crashType.getName() + "_" + str + "_" + str2 + ".atmp");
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
                    properties.store(fileOutputStream2, BuildConfig.FLAVOR);
                    fileOutputStream2.close();
                    k.a(fileOutputStream2);
                } catch (Throwable unused) {
                    fileOutputStream = fileOutputStream2;
                    k.a(fileOutputStream);
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th2) {
            d.a().c("NPTH_CATCH", th2);
        }
    }

    public final boolean g(String str, CrashType crashType, long j, String str2, String str3, String str4, glide.d_.b.a.c cVar) {
        if (TextUtils.isEmpty(str) || !glide.d_.b.w.b.o(str)) {
            return true;
        }
        i(str);
        if (cVar == null) {
            return false;
        }
        List<String> a = cVar.a(str, str2, j);
        if (a != null && a.size() > 0 && str2 != null) {
            try {
                e b2 = b(str, a, str2);
                if (!f(b2)) {
                    return true;
                }
                String e2 = i.e(glide.d_.b.u.n.E(n.x()), glide.d_.b.u.n.o(), b2.j(), b2.l(), b2.n(), b2.o());
                if (!TextUtils.isEmpty(str4)) {
                    i.t(str4);
                }
                c cVar2 = new c(this, b2, crashType, e2);
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    try {
                        r.b().e(cVar2);
                    } catch (Throwable unused) {
                    }
                } else {
                    cVar2.run();
                }
            } catch (Throwable th) {
                d.a().c("NPTH_CATCH", th);
            }
        }
        return true;
    }

    public void h() {
        if (this.a != null) {
            try {
                Map<String, MonitorCrash> m = l.m();
                if (m != null) {
                    Iterator<String> it = m.keySet().iterator();
                    while (it.hasNext()) {
                        this.a.a(it.next());
                    }
                }
            } catch (Throwable th) {
                d.a().c("NPTH_CATCH", th);
            }
        }
    }

    public final void i(String str) {
        if (this.a != null) {
            try {
                this.a.a(str);
            } catch (Throwable th) {
                d.a().c("NPTH_CATCH", th);
            }
        }
    }

    @Override // com.apm.insight.ICrashCallback
    public void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
        crashType.equals(CrashType.NATIVE);
    }
}
