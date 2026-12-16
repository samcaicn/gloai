package com.apm.insight;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.apm.insight.k.o;
import com.apm.insight.l.l;
import com.apm.insight.l.v;
import com.apm.insight.runtime.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    protected static volatile MonitorCrash f611b;

    /* renamed from: c, reason: collision with root package name */
    protected static volatile ConcurrentHashMap<String, MonitorCrash> f612c = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    protected MonitorCrash f613a;

    private f(MonitorCrash monitorCrash) {
        this.f613a = monitorCrash;
        com.apm.insight.entity.b.a(this);
        com.apm.insight.j.b.d();
        o.e();
    }

    public static MonitorCrash a(String str) {
        return (MonitorCrash) ZeusTransformUtils.preCheckCast(f612c.get(str), MonitorCrash.class, "com.byted.broadcast.lite");
    }

    public static Object a() {
        return f611b;
    }

    private JSONObject a(boolean z) {
        com.apm.applog.a a2;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f613a.mConfig.f == null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 128);
                if (packageInfo != null) {
                    if (this.f613a.mConfig.d == -1) {
                        this.f613a.mConfig.d = packageInfo.versionCode;
                    }
                    if (this.f613a.mConfig.e == null) {
                        this.f613a.mConfig.e = packageInfo.versionName;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if ((TextUtils.isEmpty(this.f613a.mConfig.getDeviceId()) || "0".equals(this.f613a.mConfig.getDeviceId())) && (a2 = com.apm.applog.a.a(this.f613a.mConfig.f512a)) != null) {
            this.f613a.mConfig.setDeviceId(a2.j(), false);
        }
        try {
            jSONObject.put("aid", String.valueOf(this.f613a.mConfig.f512a));
            if (z && !TextUtils.isEmpty(this.f613a.mConfig.f513b)) {
                jSONObject.put("x-auth-token", this.f613a.mConfig.f513b);
            }
            jSONObject.put("update_version_code", this.f613a.mConfig.d);
            jSONObject.put("version_code", this.f613a.mConfig.d);
            jSONObject.put("app_version", this.f613a.mConfig.e);
            jSONObject.put("channel", this.f613a.mConfig.f514c);
            jSONObject.put("package", l.a(this.f613a.mConfig.f));
            jSONObject.put("device_id", this.f613a.mConfig.getDeviceId());
            jSONObject.put("user_id", this.f613a.mConfig.getUID());
            jSONObject.put("ssid", this.f613a.mConfig.getSSID());
            jSONObject.put("os", "Android");
            jSONObject.put("so_list", l.a(this.f613a.mConfig.g));
            jSONObject.put("single_upload", e() ? 1 : 0);
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, final MonitorCrash monitorCrash) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        f611b = monitorCrash;
        g.a(context2, new ICommonParams() { // from class: com.apm.insight.f.1
            @Override // com.apm.insight.ICommonParams
            public Map<String, Object> getCommonParams() {
                return l.b(f.this.g());
            }

            @Override // com.apm.insight.ICommonParams
            public String getDeviceId() {
                String deviceId = monitorCrash.mConfig.getDeviceId();
                return TextUtils.isEmpty(deviceId) ? j.a((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.h(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).d() : deviceId;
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
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(MonitorCrash monitorCrash) {
        new f(monitorCrash);
        if (monitorCrash == null || monitorCrash.mConfig == null) {
            return;
        }
        f612c.put(monitorCrash.mConfig.f512a, monitorCrash);
    }

    public static Map<String, MonitorCrash> b() {
        return f612c;
    }

    private JSONObject b(CrashType crashType) {
        Map<? extends String, ? extends String> userData;
        if (this.f613a.mCustomData == null || (userData = this.f613a.mCustomData.getUserData(crashType)) == null) {
            return null;
        }
        return new JSONObject(userData);
    }

    public static String c(String str) {
        MonitorCrash monitorCrash;
        if (f611b != null && TextUtils.equals(str, f611b.mConfig.f512a)) {
            monitorCrash = f611b;
        } else if (f612c == null || (monitorCrash = (MonitorCrash) ZeusTransformUtils.preCheckCast(f612c.get(str), MonitorCrash.class, "com.byted.broadcast.lite")) == null) {
            return null;
        }
        return monitorCrash.mConfig.f513b;
    }

    private JSONObject c(CrashType crashType) {
        return new JSONObject(this.f613a.mTagMap);
    }

    public static String f() {
        if (f611b == null) {
            return null;
        }
        return f611b.mConfig.f512a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject g() {
        return a(false);
    }

    public JSONArray a(StackTraceElement[] stackTraceElementArr, Throwable th) {
        if (this.f613a.mConfig.f == null) {
            return new JSONArray().put(new v.a(0, stackTraceElementArr.length).a());
        }
        if (th == null || stackTraceElementArr == null) {
            return null;
        }
        return v.a(stackTraceElementArr, this.f613a.mConfig.f);
    }

    public JSONArray a(String[] strArr) {
        if (this.f613a.config().f == null) {
            return new JSONArray().put(new v.a(0, strArr.length).a());
        }
        JSONArray a2 = v.a(strArr, this.f613a.mConfig.f);
        try {
            if (l.a(a2) && this.f613a.mConfig.i) {
                String h = com.apm.insight.runtime.a.b.d().h();
                if (!TextUtils.isEmpty(h)) {
                    for (String str : this.f613a.mConfig.f) {
                        if (h.contains(str)) {
                            return new JSONArray().put(new v.a(0, strArr.length).a());
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return a2;
    }

    public JSONObject a(CrashType crashType) {
        return a(crashType, (JSONArray) null);
    }

    public JSONObject a(CrashType crashType, JSONArray jSONArray) {
        return a(crashType, jSONArray, false);
    }

    public JSONObject a(CrashType crashType, JSONArray jSONArray, boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("header", a(z));
            if (crashType != null) {
                jSONObject.put("custom", b(crashType));
                jSONObject.put("filters", c(crashType));
            }
            jSONObject.put("line_num", jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public boolean a(Object obj) {
        return this.f613a == obj;
    }

    public JSONArray b(String str) {
        if (this.f613a == f611b) {
            return new JSONArray();
        }
        if (this.f613a.mConfig.g == null || this.f613a.mConfig.g.length <= 0) {
            return null;
        }
        for (String str2 : this.f613a.mConfig.g) {
            if (str.contains(str2)) {
                return new JSONArray();
            }
        }
        return null;
    }

    public String c() {
        return this.f613a.mConfig.f512a;
    }

    public JSONObject d() {
        return a(true);
    }

    public boolean e() {
        return false;
    }
}
