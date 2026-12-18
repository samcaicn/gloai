package glide.a0.a.d;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.apm.insight.MonitorCrash;
import com.bytedance.framwork.core.apm.SDKMonitor;
import com.bytedance.framwork.core.apm.SDKMonitorUtils;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.apm.AbsApm;
import com.volcengine.zeus.log.ZeusLogger;
import glide.a0.a.d.b;
import glide.a0.a.h;
import glide.a0.a.z.g;
import glide.a0.a.z.l;
import glide.a0.a.z.o;
import glide.d_.a.e;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a extends AbsApm {
    public final Object a = new Object();
    public final Object b = new Object();
    public volatile boolean c = false;
    public volatile boolean d = false;

    /* renamed from: glide.a0.a.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0007a implements SDKMonitor.ICallback {
        public C0007a(a aVar) {
        }

        public final void callback(boolean z) {
            ZeusLogger.d("SDKMonitorHelper", "report result : ".concat(String.valueOf(z)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements SDKMonitor.IGetExtendParams {
        public b(a aVar) {
        }

        public final Map<String, String> getCommonParams() {
            return null;
        }

        public final String getSessionId() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c implements Runnable {

        /* renamed from: glide.a0.a.d.a$c$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class C0008a implements SDKMonitor.ICallback {
            public C0008a(c cVar) {
            }

            public final void callback(boolean z) {
                ZeusLogger.d("SDKMonitorHelper", "flush buffer result : ".concat(String.valueOf(z)));
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
        public class b implements SDKMonitor.ICallback {
            public b(c cVar) {
            }

            public final void callback(boolean z) {
                ZeusLogger.d("SDKMonitorHelper", "flush report result : ".concat(String.valueOf(z)));
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            for (int i2 = 0; i2 < 5; i2++) {
                SystemClock.sleep(2000L);
                SDKMonitorUtils.getInstance("334386").flushBuffer(new C0008a(this));
            }
            SDKMonitorUtils.getInstance("334386").flushReport(new b(this));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class d implements glide.d_.a.b {
        public d() {
        }

        public final void a(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
            o.b().m(str2);
            a.a(a.this);
        }

        public final void b(String str, String str2, String str3) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            o.b().m(str);
            a.a(a.this);
        }
    }

    public static /* synthetic */ void a(a aVar) {
        if (aVar.d) {
            return;
        }
        synchronized (aVar.b) {
            if (!aVar.d) {
                h.f.c(new c());
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("aid", "334386");
                    jSONObject.put("host_aid", 1);
                    jSONObject.put("device_id", g.a());
                    jSONObject.putOpt("sdk_version", "0.0.1-beta.4200.108-rmdexso.16");
                    jSONObject.put("channel", "channel");
                    jSONObject.putOpt("package_name", Zeus.getAppApplication().getPackageName());
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append(Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 0).versionCode);
                        jSONObject.putOpt("app_version", sb.toString());
                    } catch (Exception unused) {
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                SDKMonitorUtils.setConfigUrl("334386", Collections.singletonList("https://dispatch-api-online.vemarsdev.com/settings/get"));
                SDKMonitorUtils.setDefaultReportUrl("334386", Collections.singletonList("https://dispatch-api-online.vemarsdev.com/monitor/collect/c/performance/"));
                SDKMonitorUtils.initMonitor(Zeus.getAppApplication(), "334386", jSONObject, true, false, new b(aVar));
                aVar.d = true;
            }
        }
    }

    @Override // com.volcengine.zeus.apm.AbsApm
    public final String getDid() {
        glide.d_.a.a i2 = glide.d_.a.a.i("334386");
        if (i2 != null) {
            String f2 = i2.f();
            if (!TextUtils.isEmpty(f2)) {
                return f2;
            }
        }
        return o.b().a.getString("zeus_did", "0");
    }

    @Override // com.volcengine.zeus.apm.AbsApm
    public final void init() {
        if (this.c) {
            return;
        }
        synchronized (this.a) {
            if (!this.c) {
                glide.d_.a.d dVar = new glide.d_.a.d("334386", "channel");
                if (l.d()) {
                    e.a aVar = new e.a();
                    aVar.f("http://apmplus.volces.com/apm/device_register");
                    aVar.g(new String[]{"http://apmplus.volces.com/monitor/collect/c/session"});
                    dVar.V(aVar.a());
                }
                glide.d_.a.a.n(Zeus.getAppApplication(), dVar);
                glide.d_.a.a.i("334386").a(new d());
                if (!GlobalParam.getInstance().isCloseCrashMonitor()) {
                    int apmFlag = GlobalParam.getInstance().getApmFlag();
                    glide.a0.a.d.b.a = MonitorCrash.initSDK(Zeus.getAppApplication(), MonitorCrash.Config.sdk("334386").versionCode(1L).versionName("0.0.1-beta.4200.108-rmdexso.16").keyWords(new String[]{"com.volcengine.zeus"}).customData(new b.a()).enableJavaCrash((apmFlag & 1) != 0).enableAnrMonitor((apmFlag & 2) != 0).enableNativeCrash((apmFlag & 4) != 0).enableRegisterJavaCrash((apmFlag & 8) != 0).disableSelfMonitor().build());
                }
                this.c = true;
            }
        }
    }

    @Override // com.volcengine.zeus.apm.AbsApm
    public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, String.valueOf(jSONObject.opt(next)));
        }
        HashMap hashMap2 = new HashMap();
        Iterator<String> keys2 = jSONObject2.keys();
        while (keys2.hasNext()) {
            String next2 = keys2.next();
            hashMap2.put(next2, Double.valueOf(jSONObject2.optDouble(next2, -1.0d)));
        }
        SDKMonitorUtils.getInstance("334386").monitorEvent(str, hashMap, hashMap2, jSONObject3);
        SDKMonitorUtils.getInstance("334386").flushBuffer(new C0007a(this));
    }

    @Override // com.volcengine.zeus.apm.AbsApm
    public final void reportError(String str, @NonNull Throwable th) {
        MonitorCrash monitorCrash = glide.a0.a.d.b.a;
        if (monitorCrash != null) {
            monitorCrash.reportCustomErr(str, "", th);
        }
    }
}
