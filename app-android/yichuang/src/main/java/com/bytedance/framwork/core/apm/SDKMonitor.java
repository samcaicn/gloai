package com.bytedance.framwork.core.apm;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.encryptor.EncryptorUtil;
import com.bytedance.framwork.core.fg.j;
import com.umeng.analytics.pro.bi;
import glide.h_.b.a.c.c;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class SDKMonitor implements glide.h_.b.a.b.f.b, glide.h_.b.a.b.h.c, glide.h_.b.a.b.i.b {
    public static final String TAG = "ApmInsight";
    public volatile boolean A;
    public volatile boolean C;
    public String G;
    public String H;
    public boolean I;
    public glide.e_.a.a.a J;
    public Context a;
    public JSONObject b;
    public glide.h_.b.a.b.e c;
    public glide.h_.b.a.b.b d;
    public volatile long g;
    public volatile int h;
    public volatile int i;
    public volatile int j;
    public volatile int k;
    public volatile JSONObject l;
    public volatile JSONObject m;
    public volatile glide.h_.b.a.a.b n;
    public volatile int o;
    public volatile int p;
    public volatile List<String> q;
    public volatile List<Pattern> r;
    public volatile List<String> s;
    public volatile List<Pattern> t;
    public volatile long v;
    public IGetExtendParams w;
    public Map<String, String> x;
    public volatile boolean z;
    public boolean e = false;
    public volatile long f = 0;
    public volatile int u = 1;
    public List<String> y = new LinkedList();
    public volatile boolean B = true;
    public List<String> E = new LinkedList();
    public volatile boolean D = false;
    public glide.h_.b.a.d.b F = new glide.h_.b.a.d.b();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface ICallback {
        void callback(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface IGetExtendParams {
        Map<String, String> getCommonParams();

        String getSessionId();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            byte[] a;
            try {
                if (SDKMonitor.this.x != null) {
                    Iterator it = SDKMonitor.this.y.iterator();
                    while (it.hasNext()) {
                        StringBuilder c = SDKMonitor.this.c((String) it.next());
                        c.append("&encrypt=close");
                        String sb = c.toString();
                        try {
                            if (SDKMonitor.this.t() != null) {
                                a = SDKMonitor.this.t().a(sb, (Map) null).a();
                            } else {
                                a = com.bytedance.framwork.core.fg.j.a(sb, glide.h_.b.a.c.c.c(SDKMonitor.this.C()), j.a.GZIP, "application/json; charset=utf-8", false, null).a();
                            }
                            if (a != null) {
                                JSONObject jSONObject = new JSONObject(new String(a));
                                if (SDKMonitor.this.e) {
                                    glide.h_.b.a.b.j.g.a(SDKMonitor.TAG, "SDK origin settings:" + jSONObject.toString());
                                }
                                SDKMonitor.this.x(glide.h_.b.a.b.d.a_.b(glide.h_.b.a.b.d.a_.a(jSONObject, SDKMonitor.this.G), SDKMonitor.this.G));
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th2) {
                if (!SDKMonitor.this.D) {
                    SDKMonitor.this.D = true;
                    SDKMonitor.this.F.b(SDKMonitor.this);
                }
                th2.printStackTrace();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class b implements c.b {
        public b(SDKMonitor sDKMonitor) {
        }

        public boolean a(Context context) {
            return com.bytedance.framwork.core.fg.j.f(context);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class c implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;
        public final /* synthetic */ JSONObject g;

        public c(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = i;
            this.g = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            SDKMonitor.this.f(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ int f;
        public final /* synthetic */ JSONObject g;

        public d(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) {
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = i;
            this.g = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            SDKMonitor.this.v(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ JSONObject c;
        public final /* synthetic */ JSONObject d;
        public final /* synthetic */ JSONObject e;
        public final /* synthetic */ JSONObject f;
        public final /* synthetic */ long g;

        public e(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j) {
            this.a = str;
            this.b = i;
            this.c = jSONObject;
            this.d = jSONObject2;
            this.e = jSONObject3;
            this.f = jSONObject4;
            this.g = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            SDKMonitor.this.monitorService(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class f implements IGetExtendParams {
        public f(SDKMonitor sDKMonitor) {
        }

        @Override // com.bytedance.framwork.core.apm.SDKMonitor.IGetExtendParams
        public Map<String, String> getCommonParams() {
            return null;
        }

        @Override // com.bytedance.framwork.core.apm.SDKMonitor.IGetExtendParams
        public String getSessionId() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDKMonitor.this.c != null) {
                SDKMonitor.this.c.e(0L, true);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class h implements Runnable {
        public final /* synthetic */ ICallback a;

        public h(ICallback iCallback) {
            this.a = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean e = SDKMonitor.this.c != null ? SDKMonitor.this.c.e(0L, true) : false;
            } finally {
                this.a.callback(false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SDKMonitor.this.c == null || SDKMonitor.this.d == null) {
                return;
            }
            SDKMonitor.this.d.f(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class j implements Runnable {
        public final /* synthetic */ ICallback a;

        public j(ICallback iCallback) {
            this.a = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = false;
            try {
                if (SDKMonitor.this.c != null && SDKMonitor.this.d != null) {
                    z = SDKMonitor.this.d.f(true);
                }
            } finally {
                this.a.callback(false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class k implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ long c;

        public k(String str, JSONObject jSONObject, long j) {
            this.a = str;
            this.b = jSONObject;
            this.c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            SDKMonitor.this.monitorCommonLogInternal(this.a, this.b, this.c);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class l implements IGetExtendParams {
        public final /* synthetic */ o a;

        public l(SDKMonitor sDKMonitor, o oVar) {
            this.a = oVar;
        }

        @Override // com.bytedance.framwork.core.apm.SDKMonitor.IGetExtendParams
        public Map<String, String> getCommonParams() {
            return null;
        }

        @Override // com.bytedance.framwork.core.apm.SDKMonitor.IGetExtendParams
        public String getSessionId() {
            return this.a.a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class m implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ JSONObject b;
        public final /* synthetic */ IGetExtendParams c;

        public m(Context context, JSONObject jSONObject, IGetExtendParams iGetExtendParams) {
            this.a = context;
            this.b = jSONObject;
            this.c = iGetExtendParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            SDKMonitor.this.g(this.a, this.b, this.c);
            if (SDKMonitor.this.D) {
                SDKMonitor.this.F.b(SDKMonitor.this);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public class n implements IGetExtendParams {
        public n(SDKMonitor sDKMonitor) {
        }

        @Override // com.bytedance.framwork.core.apm.SDKMonitor.IGetExtendParams
        public Map<String, String> getCommonParams() {
            return null;
        }

        @Override // com.bytedance.framwork.core.apm.SDKMonitor.IGetExtendParams
        public String getSessionId() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public interface o {
        String a();
    }

    public SDKMonitor(String str) {
        this.G = str;
    }

    public static String a(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final void A() {
        SharedPreferences sp = getSp();
        String string = sp.getString("monitor_net_config", null);
        this.f = sp.getLong("monitor_configure_refresh_time", 0L);
        boolean z = sp.getInt("monitor_config_update", 0) == 1;
        glide.h_.b.a.b.i.a.a().b(this);
        if (!TextUtils.isEmpty(string)) {
            try {
                this.D = true;
                JSONObject jSONObject = new JSONObject(string);
                if (!z) {
                    jSONObject.remove("report_host_new");
                }
                m(jSONObject);
            } catch (Exception unused) {
                Log.e("monitor_config", "config error");
            }
        }
        o(false);
    }

    public final boolean B(String str) {
        return s(str, this.q, this.r);
    }

    public final String C() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aid", this.G);
            jSONObject.put(bi.x, "Android");
            jSONObject.put("app_version", this.b.optString("app_version"));
            jSONObject.put("update_version_code", this.b.optString("version_code"));
            jSONObject.put("channel", this.b.optString("channel"));
            jSONObject.put(bi.y, this.b.optString(bi.y));
            jSONObject.put("device_model", this.b.optString("device_model"));
            if (!TextUtils.isEmpty(this.H)) {
                jSONObject.put("x-auth-token", this.H);
            }
            glide.e_.a.a.a aVar = this.J;
            if (aVar != null && !TextUtils.isEmpty(aVar.b())) {
                jSONObject.put("user_id", this.J.b());
            }
            if (!TextUtils.isEmpty(this.b.optString("device_id"))) {
                jSONObject.put("device_id", this.b.optString("device_id"));
            } else {
                glide.e_.a.a.a aVar2 = this.J;
                if (aVar2 != null && !TextUtils.isEmpty(aVar2.a())) {
                    jSONObject.put("device_id", this.J.a());
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        return jSONArray.toString();
    }

    public final boolean F() {
        return (System.currentTimeMillis() - this.f) / 1000 > this.g;
    }

    public final void H() {
        glide.e_.a.a.a aVar;
        glide.e_.a.a.a aVar2;
        JSONObject jSONObject = this.b;
        if (jSONObject != null) {
            if (TextUtils.isEmpty(jSONObject.optString("device_id")) && (aVar2 = this.J) != null && !TextUtils.isEmpty(aVar2.a())) {
                try {
                    this.b.put("device_id", this.J.a());
                } catch (JSONException unused) {
                }
            }
            if (!TextUtils.isEmpty(this.b.optString("user_id")) || (aVar = this.J) == null || TextUtils.isEmpty(aVar.b())) {
                return;
            }
            try {
                this.b.put("user_id", this.J.b());
            } catch (JSONException unused2) {
            }
        }
    }

    public final void I() {
        glide.e_.a.a.a aVar;
        glide.e_.a.a.a aVar2;
        if (TextUtils.isEmpty(this.x.get("device_id")) && (aVar2 = this.J) != null && !TextUtils.isEmpty(aVar2.a())) {
            this.x.put("device_id", this.J.a());
        }
        if (!TextUtils.isEmpty(this.x.get("user_id")) || (aVar = this.J) == null || TextUtils.isEmpty(aVar.b())) {
            return;
        }
        this.x.put("user_id", this.J.b());
    }

    public final void L() {
        glide.h_.b.a.c.c.a(new b(this));
    }

    public final String N() {
        IGetExtendParams iGetExtendParams = this.w;
        if (iGetExtendParams != null) {
            return iGetExtendParams.getSessionId();
        }
        return null;
    }

    public final StringBuilder c(String str) {
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isDigitsOnly(str) && this.x != null) {
            if (!str.contains("?")) {
                sb.append("?");
            }
            d(sb, "sdk_version", String.valueOf(1010890));
            I();
            Map<String, String> map = this.x;
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        d(sb, String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                    }
                }
            }
        }
        return sb;
    }

    public final StringBuilder d(StringBuilder sb, String str, String str2) {
        if (sb.charAt(sb.length() - 1) != '?') {
            sb.append("&");
        }
        sb.append(a(str, "UTF-8"));
        sb.append('=');
        sb.append(a(str2, "UTF-8"));
        return sb;
    }

    public void deleteAllLogs() {
        try {
            this.c.f();
            this.d.g();
        } catch (Throwable unused) {
        }
    }

    public void dropAllData() {
        this.d.n();
        this.A = true;
    }

    public final JSONObject e(String str, long j2, long j3, String str2, String str3, String str4, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_type", str);
            jSONObject.put("duration", j2);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(NotificationCompat.MessagingStyle.Message.KEY_DATA_URI, Uri.parse(str2));
            }
            if (j3 > 0) {
                jSONObject.put("timestamp", j3);
            }
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, i2);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("ip", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("trace_code", str4);
            } else {
                jSONObject.put("trace_code", "");
            }
            jSONObject.put(bi.T, com.bytedance.framwork.core.fg.j.c(this.a).a());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void f(long j2, long j3, String str, String str2, String str3, int i2, JSONObject jSONObject) {
        if (B(str) || !com.bytedance.framwork.core.fg.j.f(this.a)) {
            return;
        }
        JSONObject e2 = e("api_all", j2, j3, str, str2, str3, i2);
        n(e2, jSONObject);
        if ((e2 == null || !y(str)) && this.p == 0) {
            return;
        }
        try {
            e2.put("hit_rules", 1);
            this.c.c("api_all", "api_all", e2);
        } catch (JSONException unused) {
        }
    }

    public void flushBuffer() {
        glide.h_.b.a.b.i.a.a().c(new g());
    }

    public void flushReport() {
        glide.h_.b.a.b.i.a.a().c(new i());
    }

    public final void g(Context context, JSONObject jSONObject, IGetExtendParams iGetExtendParams) {
        if (context == null || jSONObject == null) {
            return;
        }
        this.C = true;
        this.a = context.getApplicationContext();
        this.b = jSONObject;
        try {
            glide.h_.b.a.b.j.c.d(jSONObject, context);
            glide.h_.b.a.b.j.c.g(this.b, context);
        } catch (Exception unused) {
        }
        try {
            this.b.put("aid", this.G);
            this.b.put(bi.x, "Android");
            this.b.put("device_platform", "android");
            this.b.put(bi.y, Build.VERSION.RELEASE);
            this.b.put("os_api", Build.VERSION.SDK_INT);
            this.b.put("device_model", Build.MODEL);
            this.b.put(bi.F, Build.BRAND);
            this.b.put(bi.H, Build.MANUFACTURER);
            this.b.put("sdkmonitor_version", "1.1.8");
            this.b.put("monitor_from", com.umeng.ccg.a.r);
            if (TextUtils.isEmpty(this.b.optString(bi.o))) {
                this.b.put(bi.o, context.getPackageName());
            }
            PackageInfo packageInfo = null;
            if (TextUtils.isEmpty(this.b.optString("version_name"))) {
                packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
                this.b.put("version_name", packageInfo.versionName);
            }
            if (TextUtils.isEmpty(this.b.optString("version_code"))) {
                if (packageInfo == null) {
                    packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
                }
                this.b.put("version_code", packageInfo.versionCode);
            }
            this.w = iGetExtendParams;
            if (iGetExtendParams == null) {
                this.w = new n(this);
            }
            Map<String, String> commonParams = this.w.getCommonParams();
            this.x = commonParams;
            if (commonParams == null) {
                this.x = new HashMap();
            }
            this.I = TextUtils.equals(this.x.get("oversea"), "1");
            this.x.put("aid", this.G);
            this.x.put("device_id", this.b.optString("device_id"));
            this.x.put("device_platform", "android");
            this.x.put(bi.o, this.b.optString(bi.o));
            this.x.put("channel", this.b.optString("channel"));
            this.x.put("app_version", this.b.optString("app_version"));
            this.x.put("sdkmonitor_version", "1.1.8");
            this.x.put("minor_version", "1");
            glide.h_.b.a.b.f.c_.c(this.G, this);
            glide.h_.b.a.b.h.d.c(this.G, this);
            L();
            glide.h_.b.a.b.e eVar = new glide.h_.b.a.b.e(this.a, this.G);
            this.c = eVar;
            eVar.a();
            A();
        } catch (Exception unused2) {
        }
    }

    public boolean getLogTypeSwitch(String str) {
        return (this.m == null || TextUtils.isEmpty(str) || this.m.opt(str) == null) ? false : true;
    }

    public long getMonitorLogMaxSaveCount() {
        return getMonitorLogMaxSaveCount();
    }

    public int getNetWorkType() {
        return com.bytedance.framwork.core.de.ha.h.a(this.a).a();
    }

    public boolean getRemoveSwitch() {
        return this.A ? this.A : this.z;
    }

    public boolean getServiceSwitch(String str) {
        return (this.l == null || TextUtils.isEmpty(str) || this.l.opt(str) == null) ? false : true;
    }

    public SharedPreferences getSp() {
        String a2 = glide.h_.b.a.d.h.a(this.a);
        return this.a.getSharedPreferences("monitor_config" + this.G + a2, 0);
    }

    public String getUrlDomainAndPort() {
        List<String> list = this.E;
        if (list == null || glide.h_.b.a.d.f.b(list)) {
            return null;
        }
        try {
            URL url = new URL(this.E.get(0));
            int port = url.getPort();
            if (port > -1) {
                return url.getHost() + ":" + port;
            }
            return url.getHost();
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public boolean init(Context context, JSONObject jSONObject, o oVar) {
        if (oVar == null) {
            return init(context, jSONObject, new f(this));
        }
        return init(context, jSONObject, new l(this, oVar));
    }

    public boolean isDebugMode() {
        return this.e;
    }

    public boolean isLogSendSwitch() {
        return this.u == 1;
    }

    public void j(String str, int i2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j2) {
        glide.h_.b.a.b.i.a.a().c(new e(str, i2, jSONObject, jSONObject2, jSONObject3, jSONObject4, j2));
    }

    public void k(String str, JSONObject jSONObject, long j2) {
        glide.h_.b.a.b.i.a.a().c(new k(str, jSONObject, j2));
    }

    public void l(List<String> list) {
        if (list == null || glide.h_.b.a.d.f.b(list)) {
            return;
        }
        this.y.clear();
        this.y.addAll(list);
    }

    public synchronized void m(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (this.e) {
            glide.h_.b.a.b.j.g.a(TAG, "SDK settings:" + jSONObject.toString());
        }
        JSONObject a2 = glide.h_.b.a.d.e.a(jSONObject, glide.h_.b.a.d.g.a, glide.h_.b.a.d.g.d);
        if (a2 != null) {
            JSONObject optJSONObject = a2.optJSONObject(glide.h_.b.a.d.g.f);
            if (optJSONObject != null) {
                this.g = optJSONObject.optLong(glide.h_.b.a.d.g.g, 1200L);
            }
            if (this.g < 600) {
                this.g = 600L;
            }
            if (F()) {
                return;
            }
            JSONObject optJSONObject2 = a2.optJSONObject(glide.h_.b.a.d.g.h);
            if (optJSONObject2 != null) {
                ArrayList arrayList = new ArrayList();
                try {
                    JSONArray optJSONArray = optJSONObject2.optJSONArray("hosts");
                    if (optJSONArray != null && optJSONArray.length() > 0) {
                        int length = optJSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String string = optJSONArray.getString(i2);
                            if (this.I && (string.contains(".snssdk.") || string.contains(".toutiao."))) {
                                arrayList.clear();
                                break;
                            }
                            if (!TextUtils.isEmpty(string) && string.indexOf(46) > 0) {
                                arrayList.add(string);
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                if (!arrayList.isEmpty()) {
                    this.E = SDKMonitorUtils.convertReportUrl(arrayList);
                }
                int i3 = 120;
                this.h = optJSONObject2.optInt("uploading_interval", 120);
                if (this.h >= 0) {
                    i3 = this.h;
                }
                this.h = i3;
                int i4 = 100;
                this.i = optJSONObject2.optInt("once_max_count", 100);
                if (this.i >= 0) {
                    i4 = this.i;
                }
                this.i = i4;
                this.j = optJSONObject2.optInt("max_retry_count", 4);
                this.k = optJSONObject2.optInt("report_fail_base_interval", 15);
                this.u = optJSONObject2.optInt("log_send_switch", 1);
                this.v = optJSONObject2.optLong("more_channel_stop_interval", 1800L);
                this.B = optJSONObject2.optBoolean("enable_encrypt", true);
                optJSONObject2.optLong("memory_store_cache_max_count", 2000L);
                this.z = optJSONObject2.optBoolean("log_remove_switch", false);
            }
        }
        if (jSONObject.length() <= 0) {
            this.E = null;
            return;
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject(glide.h_.b.a.d.g.b);
        if (optJSONObject3 != null) {
            this.l = optJSONObject3.optJSONObject("allow_service_name");
            this.m = optJSONObject3.optJSONObject("allow_log_type");
        }
        JSONObject a3 = glide.h_.b.a.d.e.a(jSONObject, glide.h_.b.a.d.g.c, glide.h_.b.a.d.g.e);
        if (a3 != null) {
            this.o = a3.optInt("enable_api_error_upload", 0);
            this.p = a3.optInt("enable_api_all_upload", 0);
            this.q = glide.h_.b.a.d.f.a(a3, "api_block_list");
            this.r = glide.h_.b.a.d.f.c(a3, "api_block_list");
            this.s = glide.h_.b.a.d.f.a(a3, "api_allow_list");
            this.t = glide.h_.b.a.d.f.c(a3, "api_allow_list");
        }
        if (this.d == null) {
            glide.h_.b.a.b.b bVar = new glide.h_.b.a.b.b(this.a, this.G);
            this.d = bVar;
            bVar.b();
        }
        this.d.l();
    }

    public void monitorApiError(long j2, long j3, String str, String str2, String str3, int i2, JSONObject jSONObject) {
        try {
            if (!this.D) {
                this.F.f(new glide.h_.b.a.d.a("api_all", j2, j3, str, str2, str3, i2, jSONObject));
            } else {
                glide.h_.b.a.b.i.a.a().c(new d(j2, j3, str, str2, str3, i2, jSONObject));
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorCommonLog(String str, JSONObject jSONObject) {
        try {
            if (!this.D) {
                this.F.j(new glide.h_.b.a.d.c(str, jSONObject, System.currentTimeMillis()));
            } else {
                k(str, jSONObject, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorCommonLogInternal(String str, JSONObject jSONObject, long j2) {
        try {
            jSONObject.put("log_type", str);
            jSONObject.put(bi.T, getNetWorkType());
            if (!TextUtils.isEmpty(N())) {
                jSONObject.put("session_id", N());
            }
            if (jSONObject.isNull("timestamp")) {
                jSONObject.put("timestamp", j2);
            }
            if (this.c == null || !getLogTypeSwitch(str)) {
                return;
            }
            this.c.c("common_log", "common_log", jSONObject);
        } catch (Throwable unused) {
        }
    }

    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        monitorStatusAndDuration(str, 0, jSONObject, jSONObject2);
    }

    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.D) {
                this.F.k(new glide.h_.b.a.d.i(str, 0, (JSONObject) null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                j(str, 0, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorSLA(long j2, long j3, String str, String str2, String str3, int i2, JSONObject jSONObject) {
        try {
            if (!this.D) {
                this.F.f(new glide.h_.b.a.d.a("api_all", j2, j3, str, str2, str3, i2, jSONObject));
            } else {
                glide.h_.b.a.b.i.a.a().c(new c(j2, j3, str, str2, str3, i2, jSONObject));
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorService(String str, int i2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j2) {
        try {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("log_type", "event_log");
            jSONObject5.put(NotificationCompat.CATEGORY_SERVICE, str);
            jSONObject5.put("event_name", str);
            jSONObject5.put(NotificationCompat.CATEGORY_STATUS, i2);
            jSONObject5.put(bi.T, getNetWorkType());
            jSONObject5.put("value", jSONObject);
            if (jSONObject2 != null) {
                jSONObject5.put("dimension", jSONObject2);
            }
            if (jSONObject3 != null) {
                jSONObject5.put("metrics", jSONObject3);
            }
            if (jSONObject4 != null) {
                jSONObject5.put("extra", jSONObject4);
            }
            if (jSONObject5.isNull("timestamp")) {
                jSONObject5.put("timestamp", j2);
            }
            if (!TextUtils.isEmpty(N())) {
                jSONObject5.put("session_id", N());
            }
            if (this.c != null && getServiceSwitch(str)) {
                this.c.c("event_log", "event_log", jSONObject5);
            }
            if (this.e) {
                glide.h_.b.a.b.j.g.a(TAG, "SDK event:" + str + " simple:" + getServiceSwitch(str));
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorStatusAndDuration(String str, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (!this.D) {
                this.F.k(new glide.h_.b.a.d.i(str, i2, jSONObject, (JSONObject) null, (JSONObject) null, jSONObject2, System.currentTimeMillis()));
            } else {
                j(str, i2, jSONObject, null, null, jSONObject2, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorStatusAndEvent(String str, int i2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.D) {
                this.F.k(new glide.h_.b.a.d.i(str, i2, (JSONObject) null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                j(str, i2, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public void monitorStatusRate(String str, int i2, JSONObject jSONObject) {
        monitorStatusAndDuration(str, i2, null, jSONObject);
    }

    public final void n(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void o(boolean z) {
        if (this.g < 600) {
            this.g = 600L;
        }
        if ((z || F()) && com.bytedance.framwork.core.fg.j.f(this.a)) {
            synchronized (SDKMonitor.class) {
                this.f = System.currentTimeMillis();
            }
            try {
                glide.h_.b.a.b.i.a.a().c(new a());
            } catch (Throwable unused) {
            }
        }
    }

    public void onTimeEvent(long j2) {
        if (this.g <= 0) {
            return;
        }
        o(false);
    }

    public boolean p() {
        return this.C;
    }

    public int reportCount() {
        if (this.i <= 0) {
            return 100;
        }
        return this.i;
    }

    public int reportFailRepeatBaseTime() {
        if (this.k <= 0) {
            return 15;
        }
        return this.k;
    }

    public int reportFailRepeatCount() {
        if (this.j <= 0) {
            return 4;
        }
        return this.j;
    }

    public int reportInterval() {
        if (this.h <= 0) {
            return 120;
        }
        return this.h;
    }

    public JSONObject reportJsonHeaderInfo() {
        H();
        return this.b;
    }

    public List<String> reportUrl(String str) {
        return this.E;
    }

    public void restoreCollectDelay() {
        this.d.m();
    }

    public final boolean s(String str, List<String> list, List<Pattern> list2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!glide.h_.b.a.d.f.b(list)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        try {
            String path = new URI(str).getPath();
            if (!glide.h_.b.a.d.f.b(list2)) {
                Iterator<Pattern> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (it2.next().matcher(path).matches()) {
                        return true;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public glide.h_.b.a.b.h.e sendLog(String str, byte[] bArr) {
        byte[] a2;
        Map b2;
        glide.h_.b.a.b.h.e eVar = new glide.h_.b.a.b.h.e();
        try {
            String sb = c(str).toString();
            new HashMap();
            if (t() != null) {
                HashMap hashMap = new HashMap();
                bArr = com.bytedance.framwork.core.fg.j.e(bArr, hashMap);
                if (this.B) {
                    byte[] a3 = EncryptorUtil.a(bArr, bArr.length);
                    if (a3 != null) {
                        sb = sb + "&tt_data=a";
                        hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
                    }
                    glide.h_.b.a.a.a b3 = t().b(sb, a3, hashMap);
                    a2 = b3.a();
                    b2 = b3.b();
                } else {
                    glide.h_.b.a.a.a b4 = t().b(sb, bArr, hashMap);
                    a2 = b4.a();
                    b2 = b4.b();
                }
            } else {
                HashMap hashMap2 = new HashMap(2);
                if (!TextUtils.isEmpty(this.H)) {
                    hashMap2.put("aid", this.G);
                    hashMap2.put("x-auth-token", this.H);
                }
                glide.h_.b.a.a.a a4 = com.bytedance.framwork.core.fg.j.a(sb, bArr, j.a.GZIP, "application/json; charset=utf-8", this.B, hashMap2);
                a2 = a4.a();
                b2 = a4.b();
            }
            String str2 = null;
            if (b2 != null && !b2.isEmpty()) {
                str2 = (String) b2.get("ran");
            }
            eVar.a = 200;
            JSONObject jSONObject = new JSONObject(new String(a2));
            try {
                String optString = jSONObject.optString("data");
                if (!optString.isEmpty()) {
                    String a5 = glide.h_.b.a.b.j.a.a(optString.getBytes(), str2);
                    if (!TextUtils.isEmpty(a5)) {
                        jSONObject = new JSONObject(a5);
                    } else {
                        jSONObject.put("message", "success");
                    }
                }
                eVar.b = jSONObject;
            } catch (Throwable th) {
                th.printStackTrace();
            }
            eVar.b = jSONObject;
            if (this.e) {
                try {
                    glide.h_.b.a.b.j.g.a(TAG, "SDK Send:\nurl:" + str + " \nresponse:" + eVar.a + " \ndata:" + new String(bArr));
                } catch (Exception unused) {
                }
            }
            return eVar;
        } catch (Throwable th2) {
            if (th2 instanceof com.bytedance.framwork.core.fg.d) {
                eVar.a = th2.a();
            } else {
                eVar.a = -1;
            }
            if (this.e) {
                try {
                    glide.h_.b.a.b.j.g.a(TAG, "SDK Send:\nurl:" + str + " \nresponse:" + eVar.a + " \ndata:" + new String(bArr));
                } catch (Exception unused2) {
                }
            }
            return eVar;
        }
    }

    public void setCollectDelay(long j2) {
        this.d.c(j2);
    }

    public void setDebug(boolean z) {
        this.e = z;
    }

    public void setDynamicParams(glide.e_.a.a.a aVar) {
    }

    public void setStopCollect(boolean z) {
        this.c.d(z);
    }

    public void setToken(String str) {
        this.H = str;
    }

    public long stopMoreChannelInterval() {
        if (this.v == 0) {
            return 1800000L;
        }
        return this.v * 1000;
    }

    public final glide.h_.b.a.a.b t() {
        return this.n;
    }

    public void v(long j2, long j3, String str, String str2, String str3, int i2, JSONObject jSONObject) {
        glide.h_.b.a.b.e eVar;
        if (this.o == 1 || B(str)) {
            return;
        }
        JSONObject e2 = e("api_error", j2, j3, str, str2, str3, i2);
        n(e2, jSONObject);
        if (e2 == null || e2.length() <= 0 || (eVar = this.c) == null) {
            return;
        }
        eVar.c("api_error", "api_error", e2);
    }

    public void w(List<String> list) {
        if (list == null || glide.h_.b.a.d.f.b(list)) {
            return;
        }
        this.E.clear();
        this.E.addAll(list);
    }

    public final void x(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            m(jSONObject.getJSONObject("ret"));
            SharedPreferences.Editor edit = getSp().edit();
            edit.putLong("monitor_configure_refresh_time", System.currentTimeMillis());
            edit.putInt("monitor_config_update", 1);
            edit.putString("monitor_net_config", jSONObject.getJSONObject("ret").toString());
            edit.apply();
            if (this.D) {
                return;
            }
            this.D = true;
            this.F.b(this);
        } catch (Throwable unused) {
        }
    }

    public final boolean y(String str) {
        return s(str, this.s, this.t);
    }

    public void flushBuffer(ICallback iCallback) {
        glide.h_.b.a.b.i.a.a().c(new h(iCallback));
    }

    public void flushReport(ICallback iCallback) {
        glide.h_.b.a.b.i.a.a().c(new j(iCallback));
    }

    public boolean init(Context context, JSONObject jSONObject, IGetExtendParams iGetExtendParams) {
        this.C = true;
        this.a = context.getApplicationContext();
        glide.h_.b.a.b.i.a.a().d(new m(context, jSONObject, iGetExtendParams), 5000L);
        return true;
    }

    public void monitorEvent(String str, Map<String, String> map, Map<String, Double> map2) {
        try {
            if (!this.D) {
                this.F.k(new glide.h_.b.a.d.i(str, 0, (JSONObject) null, new JSONObject(map), new JSONObject(map2), (JSONObject) null, System.currentTimeMillis()));
            } else {
                j(str, 0, null, new JSONObject(map), new JSONObject(map2), null, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }

    public SDKMonitor(String str, String str2) {
        this.G = str;
        this.H = str2;
    }

    public void monitorEvent(String str, Map<String, String> map, Map<String, Double> map2, JSONObject jSONObject) {
        try {
            if (!this.D) {
                this.F.k(new glide.h_.b.a.d.i(str, 0, (JSONObject) null, new JSONObject(map), new JSONObject(map2), jSONObject, System.currentTimeMillis()));
            } else {
                j(str, 0, null, new JSONObject(map), new JSONObject(map2), jSONObject, System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
    }
}
