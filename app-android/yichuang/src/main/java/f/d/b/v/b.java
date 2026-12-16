package f.d.b.v;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashFilter;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeCrashCollector;
import com.apm.insight.nativecrash.NativeImpl;
import f.d.b.u.i;
import f.d.b.u.k;
import f.d.b.u.n;
import f.d.b.u.r;
import f.d.b.u.v;
import f.d.b.w.s;
import f.d.b.w.u;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static Boolean f970d;
    public final Context a;
    public JSONObject b = null;

    /* renamed from: c, reason: collision with root package name */
    public C0038b f971c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a {
        public static String b(File file) {
            BufferedReader bufferedReader;
            String readLine;
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    readLine = bufferedReader.readLine();
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    try {
                        f.d.b.d.a().c("NPTH_CATCH", th);
                        return BuildConfig.FLAVOR;
                    } finally {
                        k.a(bufferedReader2);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (readLine == null) {
                k.a(bufferedReader);
                return BuildConfig.FLAVOR;
            }
            if (!readLine.startsWith("[FATAL:jni_android.cc") || !readLine.contains("Please include Java exception stack in crash report ttwebview:")) {
                k.a(bufferedReader);
                return BuildConfig.FLAVOR;
            }
            StringBuilder sb = new StringBuilder();
            int indexOf = readLine.indexOf(" ttwebview:");
            sb.append("Caused by: ");
            sb.append("Please include Java exception stack in crash report");
            sb.append("\n");
            sb.append(readLine.substring(indexOf + 11));
            while (true) {
                sb.append("\n");
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null) {
                    String sb2 = sb.toString();
                    k.a(bufferedReader);
                    return sb2;
                }
                sb.append(readLine2);
            }
        }
    }

    /* renamed from: f.d.b.v.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class C0038b {
        public final f.d.b.v.d a;
        public final f.d.b.v.a b;

        /* renamed from: c, reason: collision with root package name */
        public final File f972c;

        public C0038b(b bVar, File file) {
            this.f972c = file;
            n.c(f.d.b.n.x(), file.getName());
            f.d.b.v.a aVar = new f.d.b.v.a(file);
            this.b = aVar;
            f.d.b.v.d dVar = new f.d.b.v.d(file);
            this.a = dVar;
            if (aVar.a() && dVar.a() == null) {
                dVar.b(file);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x001c A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:15:0x0008, B:17:0x000e, B:5:0x001c), top: B:14:0x0008 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long a() {
            /*
                r3 = this;
                f.d.b.v.a r0 = r3.b
                java.util.Map r0 = r0.c()
                if (r0 == 0) goto L19
                boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L17
                if (r1 != 0) goto L19
                java.lang.String r1 = "start_time"
                java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L17
                java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L17
                goto L1a
            L17:
                r0 = move-exception
                goto L21
            L19:
                r0 = 0
            L1a:
                if (r0 == 0) goto L2a
                long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.Throwable -> L17
                return r0
            L21:
                f.d.b.f r1 = f.d.b.d.a()
                java.lang.String r2 = "NPTH_CATCH"
                r1.c(r2, r0)
            L2a:
                long r0 = java.lang.System.currentTimeMillis()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: f.d.b.v.b.C0038b.a():long");
        }

        public File d() {
            return this.f972c;
        }

        public boolean f() {
            return this.b.a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class c extends e {
        public c(b bVar) {
            super(bVar);
            this.b = "Total FD Count:";
            this.a = n.F(bVar.f971c.d());
            this.f973c = ":";
            this.f974d = -2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class d extends e {
        public d(b bVar) {
            super(bVar);
            this.b = "VmSize:";
            this.a = n.J(bVar.f971c.d());
            this.f973c = "\\s+";
            this.f974d = -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class e {
        public File a;
        public String b;

        /* renamed from: c, reason: collision with root package name */
        public String f973c;

        /* renamed from: d, reason: collision with root package name */
        public int f974d;

        public e(b bVar) {
        }

        public int a() {
            Throwable th;
            int i;
            if (!this.a.exists() || !this.a.isFile()) {
                return -1;
            }
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(this.a));
                int i2 = -1;
                do {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        i2 = b(readLine);
                    } catch (Throwable th2) {
                        th = th2;
                        i = i2;
                        bufferedReader = bufferedReader2;
                        try {
                            f.d.b.d.a().c("NPTH_CATCH", th);
                            return i;
                        } finally {
                            if (bufferedReader != null) {
                                k.a(bufferedReader);
                            }
                        }
                    }
                } while (i2 == -1);
                k.a(bufferedReader2);
                return i2;
            } catch (Throwable th3) {
                th = th3;
                i = -1;
            }
        }

        public int b(String str) {
            int i = this.f974d;
            if (!str.startsWith(this.b)) {
                return i;
            }
            try {
                i = Integer.parseInt(str.split(this.f973c)[1].trim());
            } catch (NumberFormatException e2) {
                f.d.b.d.a().c("NPTH_CATCH", e2);
            }
            if (i < 0) {
                return -2;
            }
            return i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class f extends e {
        public f(b bVar) {
            super(bVar);
            this.b = "Total Threads Count:";
            this.a = n.G(bVar.f971c.d());
            this.f973c = ":";
            this.f974d = -2;
        }
    }

    public b(Context context) {
        this.a = context;
    }

    public static long u() {
        if (NativeImpl.u()) {
            return Long.MAX_VALUE;
        }
        return Header.f() ? 3891200L : 2867200L;
    }

    public static boolean y() {
        Boolean bool = f970d;
        if (bool != null) {
            return bool.booleanValue();
        }
        String[] strArr = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        for (int i = 0; i < 11; i++) {
            try {
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
            if (new File(strArr[i]).exists()) {
                f970d = Boolean.TRUE;
                return true;
            }
            continue;
        }
        f970d = Boolean.FALSE;
        return false;
    }

    public final int A() {
        return new c(this).a();
    }

    public final int B() {
        return new f(this).a();
    }

    public final int C() {
        return new d(this).a();
    }

    public final String b(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            if (str.length() < 16) {
                sb.append(str);
            } else {
                sb.append(str.charAt(6));
                sb.append(str.charAt(7));
                sb.append(str.charAt(4));
                sb.append(str.charAt(5));
                sb.append(str.charAt(2));
                sb.append(str.charAt(3));
                sb.append(str.charAt(0));
                sb.append(str.charAt(1));
                sb.append(str.charAt(10));
                sb.append(str.charAt(11));
                sb.append(str.charAt(8));
                sb.append(str.charAt(9));
                sb.append(str.charAt(14));
                sb.append(str.charAt(15));
                sb.append(str.charAt(12));
                sb.append(str.charAt(13));
                if (str.length() >= 32) {
                    sb.append((CharSequence) str, 16, 32);
                    sb.append('0');
                }
            }
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
        }
        return sb.toString().toUpperCase();
    }

    public Map<String, String> c() {
        C0038b c0038b = this.f971c;
        if (c0038b != null) {
            return c0038b.b.c();
        }
        return null;
    }

    public final void d(f.d.b.k.a aVar) {
        aVar.e(z());
        aVar.l("is_native_crash", 1);
        aVar.l("repack_time", Long.valueOf(System.currentTimeMillis()));
        aVar.l("crash_uuid", this.f971c.d().getName());
        aVar.l("jiffy", Long.valueOf(s.a.a()));
    }

    public void e(File file) {
        this.f971c = new C0038b(this, file);
    }

    public final void f(Map<String, String> map) {
        map.put("has_fds_file", n.F(this.f971c.d()).exists() ? "true" : "false");
        File D = n.D(this.f971c.d());
        map.put("has_logcat_file", (!D.exists() || D.length() <= 128) ? "false" : "true");
        map.put("has_maps_file", n.q(this.f971c.d()).exists() ? "true" : "false");
        map.put("has_tombstone_file", n.i(this.f971c.d()).exists() ? "true" : "false");
        map.put("has_meminfo_file", n.J(this.f971c.d()).exists() ? "true" : "false");
        map.put("has_threads_file", n.G(this.f971c.d()).exists() ? "true" : "false");
    }

    @Nullable
    public String g() {
        C0038b c0038b = this.f971c;
        if (c0038b == null) {
            return null;
        }
        String e2 = c0038b.a.e();
        return (e2 == null || e2.isEmpty()) ? this.f971c.b.b() : e2;
    }

    public final void h(f.d.b.k.a aVar) {
        f.d.b.k.d.c(aVar.I());
        HashMap hashMap = new HashMap();
        if (y()) {
            hashMap.put("is_root", "true");
            aVar.l("is_root", "true");
        } else {
            hashMap.put("is_root", "false");
            aVar.l("is_root", "false");
        }
        f(hashMap);
        int A = A();
        if (A > 0) {
            if (A > 960) {
                hashMap.put("fd_leak", "true");
            } else {
                hashMap.put("fd_leak", "false");
            }
            aVar.l("fd_count", Integer.valueOf(A));
        }
        int B = B();
        if (B > 0) {
            if (B > 350) {
                hashMap.put("threads_leak", "true");
            } else {
                hashMap.put("threads_leak", "false");
            }
            aVar.l("threads_count", Integer.valueOf(B));
        }
        int C = C();
        if (C > 0) {
            if (C > u()) {
                hashMap.put("memory_leak", "true");
            } else {
                hashMap.put("memory_leak", "false");
            }
            aVar.l("memory_size", Integer.valueOf(C));
        }
        hashMap.put("sdk_version", "1.4.7");
        hashMap.put("has_java_stack", String.valueOf(aVar.I().opt("java_data") != null));
        JSONArray b = f.d.b.v.c.b(n.L(this.f971c.f972c), n.M(this.f971c.f972c));
        hashMap.put("leak_threads_count", String.valueOf(b.length()));
        if (b.length() > 0) {
            try {
                i.m(n.N(this.f971c.f972c), b, false);
            } catch (Throwable unused) {
            }
        }
        aVar.v();
        aVar.z();
        aVar.y(hashMap);
    }

    public final void i(f.d.b.k.a aVar) {
        Map<String, String> c2 = this.f971c.a.c();
        if (c2.isEmpty()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : c2.keySet()) {
            String b = b(c2.get(str));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lib_name", str);
                jSONObject.put("lib_uuid", b);
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                f.d.b.d.a().c("NPTH_CATCH", e2);
            }
        }
        aVar.l("crash_lib_uuid", jSONArray);
    }

    public boolean j() {
        C0038b c0038b = this.f971c;
        if (c0038b != null) {
            return c0038b.f();
        }
        return false;
    }

    public JSONObject k() {
        File x = n.x(this.f971c.d());
        if (!x.exists()) {
            return null;
        }
        try {
            String A = i.A(x.getAbsolutePath());
            if (A != null && !A.isEmpty()) {
                return new JSONObject(A);
            }
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
        }
        return null;
    }

    public final void l(f.d.b.k.a aVar) {
        File u = n.u(this.f971c.d());
        if (!u.exists() && this.b == null) {
            aVar.u(v.b(f.d.b.n.x()));
            aVar.g("has_callback", "false");
            return;
        }
        try {
            JSONObject jSONObject = this.b;
            if (jSONObject == null) {
                jSONObject = new JSONObject(i.A(u.getAbsolutePath()));
            }
            aVar.A(jSONObject);
            aVar.g("has_callback", "true");
            if (aVar.I().opt("storage") == null) {
                aVar.u(v.b(f.d.b.n.x()));
            }
            r.a(aVar, aVar.J(), CrashType.NATIVE);
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
        }
        long j = -1;
        long optLong = aVar.I().optLong("crash_time", -1L);
        long optLong2 = aVar.I().optLong("java_end", -1L);
        if (optLong2 != -1 && optLong != -1) {
            j = optLong2 - optLong;
        }
        try {
            aVar.s("total_cost", String.valueOf(j));
            aVar.g("total_cost", String.valueOf(j / 1000));
        } catch (Throwable unused) {
        }
    }

    public void m() {
        try {
            File u = n.u(this.f971c.d());
            File file = new File(u.getAbsolutePath() + ".tmp'");
            if (file.exists()) {
                file.delete();
            }
            int i = 0;
            if (u.exists()) {
                while (i < NativeCrashCollector.a()) {
                    File file2 = new File(u.getAbsolutePath() + '.' + i);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    i++;
                }
                return;
            }
            f.d.b.k.a aVar = new f.d.b.k.a();
            for (int i2 = 0; i2 < NativeCrashCollector.a(); i2++) {
                File file3 = new File(u.getAbsolutePath() + '.' + i2);
                if (file3.exists()) {
                    try {
                        String A = i.A(file3.getAbsolutePath());
                        if (!TextUtils.isEmpty(A)) {
                            JSONObject jSONObject = new JSONObject(A);
                            if (jSONObject.length() > 0) {
                                aVar.A(jSONObject);
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
            }
            JSONObject I = aVar.I();
            try {
                if (I.length() != 0 && I.opt("storage") == null) {
                    f.d.b.k.a.p(I, v.b(f.d.b.n.x()));
                }
            } catch (Throwable unused2) {
            }
            if (I.length() != 0) {
                this.b = I;
                i.x(file, I, false);
                if (file.renameTo(u)) {
                    while (i < NativeCrashCollector.a()) {
                        File file4 = new File(u.getAbsolutePath() + '.' + i);
                        if (file4.exists()) {
                            file4.delete();
                        }
                        i++;
                    }
                }
            }
        } catch (IOException e2) {
            f.d.b.d.a().c("NPTH_CATCH", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0055, B:13:0x005b), top: B:10:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n(f.d.b.k.a r5) {
        /*
            r4 = this;
            f.d.b.v.b$b r0 = r4.f971c
            java.io.File r0 = r0.d()
            java.io.File r0 = f.d.b.u.n.A(r0)
            boolean r1 = r0.exists()
            java.lang.String r2 = "NPTH_CATCH"
            if (r1 == 0) goto L23
            java.lang.String r0 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L1b
            java.lang.String r0 = f.d.b.u.u.a(r0)     // Catch: java.lang.Throwable -> L1b
            goto L25
        L1b:
            r0 = move-exception
            f.d.b.f r1 = f.d.b.d.a()
            r1.c(r2, r0)
        L23:
            java.lang.String r0 = ""
        L25:
            f.d.b.v.b$b r1 = r4.f971c
            java.io.File r1 = r1.d()
            java.io.File r1 = f.d.b.u.n.O(r1)
            boolean r3 = r1.exists()
            if (r3 == 0) goto L55
            java.lang.String r1 = f.d.b.v.b.a.a(r1)
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L54
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            java.lang.String r0 = "\n"
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            goto L55
        L54:
            r0 = r1
        L55:
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L61
            if (r1 != 0) goto L69
            java.lang.String r1 = "java_data"
            r5.l(r1, r0)     // Catch: java.lang.Throwable -> L61
            goto L69
        L61:
            r5 = move-exception
            f.d.b.f r0 = f.d.b.d.a()
            r0.c(r2, r5)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.b.v.b.n(f.d.b.k.a):void");
    }

    public final void o(f.d.b.k.a aVar) {
        File d2 = n.d(this.f971c.d());
        if (d2.exists()) {
            try {
                aVar.l("native_log", i.w(i.h(d2.getAbsolutePath(), "\n"), "\n"));
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
        }
    }

    public boolean p() {
        ICrashFilter g = f.d.b.n.n().g();
        if (g == null) {
            return true;
        }
        try {
            return g.onNativeCrashFilter(g(), BuildConfig.FLAVOR);
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
            return true;
        }
    }

    public final void q(f.d.b.k.a aVar) {
        File D = n.D(this.f971c.d());
        if (!D.exists()) {
            NativeImpl.f(D.getAbsolutePath(), String.valueOf(f.d.b.n.z().getLogcatDumpCount()), String.valueOf(f.d.b.n.z().getLogcatLevel()));
        }
        BufferedReader bufferedReader = null;
        JSONArray jSONArray = new JSONArray();
        String str = " " + this.f971c.b.c().get("pid") + " ";
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(D));
            try {
                if (D.length() > 512000) {
                    bufferedReader2.skip(D.length() - 512000);
                }
                while (true) {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    if ((readLine.length() > 32 ? readLine.substring(0, 31) : readLine).contains(str)) {
                        jSONArray.put(readLine);
                    }
                }
                k.a(bufferedReader2);
            } catch (Throwable unused) {
                bufferedReader = bufferedReader2;
                k.a(bufferedReader);
                aVar.l("logcat", jSONArray);
            }
        } catch (Throwable unused2) {
        }
        aVar.l("logcat", jSONArray);
    }

    public boolean r() {
        return f.d.b.i.b.a().d(n.x(this.f971c.d()).getAbsolutePath());
    }

    public void s() {
        f.d.b.i.b.a().c(f.d.b.i.a.a.a(n.x(this.f971c.d()).getAbsolutePath()));
    }

    public final void t(f.d.b.k.a aVar) {
        Map<String, String> c2 = c();
        if (c2 == null || aVar == null) {
            return;
        }
        String str = c2.get("process_name");
        if (str != null) {
            aVar.l("process_name", str);
        }
        String str2 = c2.get("start_time");
        if (str2 != null) {
            try {
                aVar.b(Long.decode(str2).longValue());
            } catch (Throwable th) {
                f.d.b.d.a().c("NPTH_CATCH", th);
            }
        }
        String str3 = c2.get("pid");
        if (str3 != null) {
            try {
                aVar.l("pid", Long.decode(str3));
            } catch (Throwable th2) {
                f.d.b.d.a().c("NPTH_CATCH", th2);
            }
        }
        String str4 = c2.get("crash_thread_name");
        if (str4 != null) {
            aVar.l("crash_thread_name", str4);
        }
        String str5 = c2.get("crash_time");
        if (str5 != null) {
            try {
                aVar.l("crash_time", Long.decode(str5));
            } catch (Throwable th3) {
                f.d.b.d.a().c("NPTH_CATCH", th3);
            }
        }
        aVar.l("data", g());
    }

    public JSONObject v() {
        try {
            f.d.b.k.a aVar = new f.d.b.k.a();
            d(aVar);
            t(aVar);
            i(aVar);
            l(aVar);
            n(aVar);
            q(aVar);
            o(aVar);
            h(aVar);
            File x = n.x(this.f971c.d());
            JSONObject I = aVar.I();
            i.n(x, I, false);
            return I;
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
            return null;
        }
    }

    public boolean w() {
        return i.s(this.f971c.d());
    }

    public void x() {
        try {
            i.B(this.f971c.d().getAbsolutePath(), Environment.getExternalStorageDirectory().getAbsolutePath() + "/localDebug/" + f.d.b.n.x().getPackageName() + "/" + this.f971c.d().getName() + ".zip");
        } catch (Throwable th) {
            f.d.b.d.a().c("NPTH_CATCH", th);
        }
    }

    public final Header z() {
        Header header = new Header(this.a);
        JSONObject d2 = u.b().d(this.f971c.a());
        if (d2 != null) {
            header.e(d2);
            header.m();
            header.o();
        }
        Header.h(header);
        return header;
    }
}
