package glide.d_.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.MonitorCrash;
import glide.d_.b.u.u;
import glide.d_.b.w.k;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l {
    public static volatile MonitorCrash b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, MonitorCrash> f910c = new ConcurrentHashMap<>();
    public MonitorCrash a;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements ICommonParams {
        public final /* synthetic */ MonitorCrash b;

        public a(MonitorCrash monitorCrash) {
            this.b = monitorCrash;
        }

        @Override // com.apm.insight.ICommonParams
        public Map<String, Object> getCommonParams() {
            return glide.d_.b.u.l.j(l.this.v());
        }

        @Override // com.apm.insight.ICommonParams
        public String getDeviceId() {
            String deviceId = this.b.mConfig.getDeviceId();
            return TextUtils.isEmpty(deviceId) ? k.a(n.y()).f() : deviceId;
        }

        @Override // com.apm.insight.ICommonParams
        public List<String> getPatchInfo() {
            return null;
        }

        @Override // com.apm.insight.ICommonParams
        public Map<String, Integer> getPluginInfo() {
            return null;
        }

        @Override // com.apm.insight.ICommonParams
        public String getSessionId() {
            return null;
        }

        @Override // com.apm.insight.ICommonParams
        public long getUserId() {
            return 0L;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b {
        public static boolean a;

        public static void a() {
            if (a) {
                return;
            }
            a = true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public final class c {

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class a implements Runnable {
            public final /* synthetic */ Throwable a;
            public final /* synthetic */ String b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f911c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Map f912d;

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ String f913e;

            public a(Throwable th, String str, boolean z, Map map, String str2) {
                this.a = th;
                this.b = str;
                this.f911c = z;
                this.f912d = map;
                this.f913e = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.j(null, this.a, this.b, this.f911c, this.f912d, this.f913e);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class b implements Runnable {
            public final /* synthetic */ Object a;
            public final /* synthetic */ Throwable b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f914c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f915d;

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Map f916e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ String f917f;
            public final /* synthetic */ String g;

            public b(Object obj, Throwable th, String str, boolean z, Map map, String str2, String str3) {
                this.a = obj;
                this.b = th;
                this.f914c = str;
                this.f915d = z;
                this.f916e = map;
                this.f917f = str2;
                this.g = str3;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.m(this.a, this.b, this.f914c, this.f915d, this.f916e, this.f917f, this.g);
            }
        }

        /* renamed from: glide.d_.b.l$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
        public static class RunnableC0032c implements Runnable {
            public final /* synthetic */ StackTraceElement[] a;
            public final /* synthetic */ int b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f918c;

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ String f919d;

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ Map f920e;

            public RunnableC0032c(StackTraceElement[] stackTraceElementArr, int i, String str, String str2, Map map) {
                this.a = stackTraceElementArr;
                this.b = i;
                this.f918c = str;
                this.f919d = str2;
                this.f920e = map;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.l(this.a, this.b, this.f918c, this.f919d, "core_exception_monitor", this.f920e);
            }
        }

        @Nullable
        public static String a(StackTraceElement[] stackTraceElementArr, int i) {
            if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            while (i < stackTraceElementArr.length) {
                u.f(stackTraceElementArr[i], sb);
                i++;
            }
            return sb.toString();
        }

        public static void c(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2, @NonNull String str3) {
            try {
                glide.d_.b.w.r.b().e(new b(obj, th, str, z, map, str2, str3));
            } catch (Throwable unused) {
            }
        }

        public static void d(Throwable th, String str, boolean z) {
            e(th, str, z, "core_exception_monitor");
        }

        public static void e(Throwable th, String str, boolean z, @NonNull String str2) {
            f(th, str, z, null, str2);
        }

        public static void f(Throwable th, String str, boolean z, Map<String, String> map, @NonNull String str2) {
            try {
                glide.d_.b.w.r.b().e(new a(th, str, z, map, str2));
            } catch (Throwable unused) {
            }
        }

        public static void g(Map<String, String> map, glide.d_.b.k.c cVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                if (map != null) {
                    for (String str : map.keySet()) {
                        jSONObject.put(str, map.get(str));
                    }
                    cVar.l("custom", jSONObject);
                }
            } catch (Throwable unused) {
            }
        }

        public static void i(StackTraceElement[] stackTraceElementArr, int i, @Nullable String str, String str2, Map<String, String> map) {
            try {
                glide.d_.b.w.r.b().e(new RunnableC0032c(stackTraceElementArr, i, str, str2, map));
            } catch (Throwable unused) {
            }
        }

        public static void j(Object obj, Throwable th, String str, boolean z, Map<String, String> map, @NonNull String str2) {
            m(obj, th, str, z, map, "EnsureNotReachHere", str2);
        }

        public static void l(StackTraceElement[] stackTraceElementArr, int i, @Nullable String str, String str2, @NonNull String str3, Map<String, String> map) {
            StackTraceElement stackTraceElement;
            if (stackTraceElementArr != null) {
                try {
                    if (stackTraceElementArr.length > i + 1 && (stackTraceElement = stackTraceElementArr[i]) != null) {
                        String a2 = a(stackTraceElementArr, i);
                        if (TextUtils.isEmpty(a2)) {
                            return;
                        }
                        glide.d_.b.k.c K = glide.d_.b.k.c.K(stackTraceElement, a2, str, Thread.currentThread().getName(), true, str2, str3);
                        g(map, K);
                        glide.d_.b.w.a.f.e().a(CrashType.ENSURE, K);
                        glide.d_.b.t.h.c(K);
                        glide.d_.b.u.p.g("[report] " + str);
                    }
                } catch (Throwable th) {
                    glide.d_.b.u.p.h(th);
                }
            }
        }

        public static void m(Object obj, Throwable th, String str, boolean z, Map<String, String> map, String str2, @NonNull String str3) {
            if (th == null) {
                return;
            }
            try {
                StackTraceElement[] stackTrace = th.getStackTrace();
                StackTraceElement stackTraceElement = stackTrace[0];
                if (stackTraceElement == null) {
                    return;
                }
                String b2 = u.b(th);
                if (TextUtils.isEmpty(b2)) {
                    return;
                }
                glide.d_.b.k.c K = glide.d_.b.k.c.K(stackTraceElement, b2, str, Thread.currentThread().getName(), z, str2, str3);
                if (obj != null) {
                    K.l("exception_line_num", glide.d_.b.k.b.d(obj, th, stackTrace));
                }
                g(map, K);
                glide.d_.b.w.a.f.e().a(CrashType.ENSURE, K);
                glide.d_.b.t.h.d(obj, K);
                glide.d_.b.u.p.g("[reportException] " + str);
            } catch (Throwable th2) {
                glide.d_.b.u.p.h(th2);
            }
        }
    }

    public l(MonitorCrash monitorCrash) {
        this.a = monitorCrash;
        glide.d_.b.k.b.h(this);
        glide.d_.b.s.b.e();
        glide.d_.b.t.n.h();
    }

    public static MonitorCrash a(String str) {
        return f910c.get(str);
    }

    public static Object b() {
        return b;
    }

    public static void j(Context context, MonitorCrash monitorCrash) {
        b = monitorCrash;
        n.i(context, new a(monitorCrash));
    }

    public static void k(MonitorCrash monitorCrash) {
        new l(monitorCrash);
        if (monitorCrash == null || monitorCrash.mConfig == null) {
            return;
        }
        f910c.put(monitorCrash.mConfig.a, monitorCrash);
    }

    public static Map<String, MonitorCrash> m() {
        return f910c;
    }

    @Nullable
    public static String q(String str) {
        MonitorCrash monitorCrash;
        if (b != null && TextUtils.equals(str, b.mConfig.a)) {
            monitorCrash = b;
        } else if (f910c == null || (monitorCrash = f910c.get(str)) == null) {
            return null;
        }
        return monitorCrash.mConfig.b;
    }

    @Nullable
    public static String u() {
        if (b == null) {
            return null;
        }
        return b.mConfig.a;
    }

    @Nullable
    public JSONArray c(StackTraceElement[] stackTraceElementArr, Throwable th) {
        String[] strArr = this.a.mConfig.f226f;
        if (strArr == null) {
            return new JSONArray().put(new u.a(0, stackTraceElementArr.length).a());
        }
        if (th == null || stackTraceElementArr == null) {
            return null;
        }
        return u.g(stackTraceElementArr, strArr);
    }

    public JSONArray d(String[] strArr) {
        if (this.a.config().f226f == null) {
            return new JSONArray().put(new u.a(0, strArr.length).a());
        }
        JSONArray h = u.h(strArr, this.a.mConfig.f226f);
        try {
            if (glide.d_.b.u.l.f(h) && this.a.mConfig.m) {
                String K = glide.d_.b.w.a.b.y().K();
                if (!TextUtils.isEmpty(K)) {
                    for (String str : this.a.mConfig.f226f) {
                        if (K.contains(str)) {
                            return new JSONArray().put(new u.a(0, strArr.length).a());
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return h;
    }

    public JSONObject e(CrashType crashType) {
        return f(crashType, null);
    }

    public JSONObject f(CrashType crashType, JSONArray jSONArray) {
        return g(crashType, jSONArray, false);
    }

    public JSONObject g(CrashType crashType, JSONArray jSONArray, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", i(z));
            if (crashType != null) {
                jSONObject.put("custom", o(crashType));
                jSONObject.put("filters", r(crashType));
            }
            jSONObject.put("line_num", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Nullable
    public final JSONObject i(boolean z) {
        glide.d_.a.a i;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.a.mConfig.f226f == null) {
                Context x = n.x();
                PackageInfo packageInfo = x.getPackageManager().getPackageInfo(x.getPackageName(), 128);
                if (packageInfo != null) {
                    MonitorCrash.Config config = this.a.mConfig;
                    if (config.f224d == -1) {
                        config.f224d = packageInfo.versionCode;
                    }
                    if (config.f225e == null) {
                        config.f225e = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if ((TextUtils.isEmpty(this.a.mConfig.getDeviceId()) || "0".equals(this.a.mConfig.getDeviceId())) && (i = glide.d_.a.a.i(this.a.mConfig.a)) != null) {
            this.a.mConfig.setDeviceId(i.f(), false);
        }
        try {
            jSONObject.put("aid", String.valueOf(this.a.mConfig.a));
            if (z && !TextUtils.isEmpty(this.a.mConfig.b)) {
                jSONObject.put("x-auth-token", this.a.mConfig.b);
            }
            jSONObject.put("update_version_code", this.a.mConfig.f224d);
            jSONObject.put("version_code", this.a.mConfig.f224d);
            jSONObject.put("app_version", this.a.mConfig.f225e);
            jSONObject.put("channel", this.a.mConfig.f223c);
            jSONObject.put("package", glide.d_.b.u.l.d(this.a.mConfig.f226f));
            jSONObject.put("device_id", this.a.mConfig.getDeviceId());
            jSONObject.put("user_id", this.a.mConfig.getUID());
            jSONObject.put("ssid", this.a.mConfig.getSSID());
            jSONObject.put("os", "Android");
            jSONObject.put("so_list", glide.d_.b.u.l.d(this.a.mConfig.g));
            jSONObject.put("single_upload", t() ? 1 : 0);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public boolean l(Object obj) {
        return this.a == obj;
    }

    @Nullable
    public JSONArray n(String str) {
        if (this.a == b) {
            return new JSONArray();
        }
        String[] strArr = this.a.mConfig.g;
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        for (String str2 : strArr) {
            if (str.contains(str2)) {
                return new JSONArray();
            }
        }
        return null;
    }

    @Nullable
    public final JSONObject o(CrashType crashType) {
        Map<? extends String, ? extends String> userData;
        AttachUserData attachUserData = this.a.mCustomData;
        if (attachUserData == null || (userData = attachUserData.getUserData(crashType)) == null) {
            return null;
        }
        return new JSONObject(userData);
    }

    public String p() {
        return this.a.mConfig.a;
    }

    @NonNull
    public final JSONObject r(CrashType crashType) {
        return new JSONObject(this.a.mTagMap);
    }

    public JSONObject s() {
        return i(true);
    }

    public boolean t() {
        return false;
    }

    @Nullable
    public final JSONObject v() {
        return i(false);
    }
}
