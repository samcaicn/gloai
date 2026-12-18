package glide.a0.a;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.ZeusPluginEventCallback;
import com.volcengine.zeus.ZeusPluginStateListener;
import com.volcengine.zeus.apm.ApmUtils;
import com.volcengine.zeus.log.IZeusReporter;
import com.volcengine.zeus.log.ZeusLogger;
import com.volcengine.zeus.plugin.Plugin;
import com.volcengine.zeus.provider.ContentProviderManager;
import com.volcengine.zeus.servermanager.MainServerManager;
import com.volcengine.zeus.util.FieldUtils;
import com.volcengine.zeus.util.MethodUtils;
import glide.a0.a.g;
import glide.a0.a.h;
import glide.a0.a.k.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class r {
    public static volatile r e;
    public boolean a;
    public final List<ZeusPluginStateListener> b = new CopyOnWriteArrayList();
    public final List<ZeusPluginEventCallback> c = new ArrayList();
    public final Handler d = new Handler(Looper.getMainLooper());

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Runnable {
        public a(r rVar) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            glide.a0.a.z.m.f();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements g.b {
        public b(r rVar) {
        }

        @Override // glide.a0.a.g.b
        public final void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            String str2 = null;
            if (Zeus.getAppApplication() != null) {
                Zeus.getAppApplication();
                str2 = h.e.b(h.e.a());
            }
            String packageName = Zeus.getAppApplication() != null ? Zeus.getAppApplication().getPackageName() : "";
            if (str2 == null) {
                str2 = "unknown";
            }
            try {
                jSONObject.putOpt(ContentProviderManager.PLUGIN_PROCESS_NAME, glide.a0.a.s.b.a(str2));
                jSONObject.putOpt("host_package_name", packageName);
                Plugin plugin = Zeus.getPlugin(jSONObject.optString("plugin_package_name", ""), false);
                jSONObject.putOpt("plugin_api_version", glide.a0.a.s.b.a(Integer.valueOf(plugin != null ? plugin.getApiVersionCode() : -1)));
                jSONObject.putOpt("zeus_sdk_version", glide.a0.a.s.b.a("0.0.1-beta.4200.108-rmdexso.16"));
                ZeusLogger.v(ZeusLogger.TAG_REPORTER, "eventName: " + str + "\ncategoryData:" + jSONObject.toString(1) + "\nmetricData:" + jSONObject2.toString(1) + "\nlogExtrData:" + jSONObject3.toString(1));
                IZeusReporter reporter = GlobalParam.getInstance().getReporter();
                if (reporter != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject4.putOpt(next, jSONObject.opt(next));
                    }
                    Iterator<String> keys2 = jSONObject2.keys();
                    while (keys2.hasNext()) {
                        String next2 = keys2.next();
                        jSONObject4.putOpt(next2, jSONObject2.opt(next2));
                    }
                    Iterator<String> keys3 = jSONObject3.keys();
                    while (keys3.hasNext()) {
                        String next3 = keys3.next();
                        jSONObject4.putOpt(next3, jSONObject3.opt(next3));
                    }
                    reporter.report(str, jSONObject4);
                }
                ApmUtils.getApmInstance().monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
            } catch (JSONException e) {
                ZeusLogger.w(ZeusLogger.TAG_REPORTER, e.getMessage(), e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c implements Runnable {
        public c(r rVar) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                MethodUtils.invokeStaticMethod(Class.forName("com.android.server.SystemConfig"), "getInstance", new Object[0]);
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class d implements Runnable {
        public final /* synthetic */ Object a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;
        public final /* synthetic */ int e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Throwable f51f;

        public d(r rVar, Object obj, int i2, int i3, String str, int i4, Throwable th) {
            this.a = obj;
            this.b = i2;
            this.c = i3;
            this.d = str;
            this.e = i4;
            this.f51f = th;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ((ZeusPluginEventCallback) this.a).onPluginEvent(this.b, this.c, this.d, this.e, this.f51f);
            } catch (Throwable unused) {
            }
        }
    }

    public static r a() {
        if (e == null) {
            synchronized (r.class) {
                if (e == null) {
                    e = new r();
                }
            }
        }
        return e;
    }

    public static void d() {
        ProviderInfo[] providerInfoArr;
        String str;
        try {
            PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 8);
            if (packageInfo != null && (providerInfoArr = packageInfo.providers) != null) {
                for (ProviderInfo providerInfo : providerInfoArr) {
                    if (!TextUtils.isEmpty(providerInfo.authority)) {
                        if (providerInfo.authority.contains(Zeus.getAppApplication().getPackageName() + ".zeus.servermanager.")) {
                            if (!TextUtils.isEmpty(providerInfo.processName) && providerInfo.processName.contains(":")) {
                                str = providerInfo.processName.split(":")[1];
                                if (Zeus.getServerManagerHashMap().get(str) != null || !TextUtils.equals(str, "main") || !TextUtils.equals(providerInfo.name, MainServerManager.class.getName())) {
                                    Zeus.getServerManagerHashMap().put(str, providerInfo);
                                }
                            }
                            str = "main";
                            if (Zeus.getServerManagerHashMap().get(str) != null) {
                            }
                            Zeus.getServerManagerHashMap().put(str, providerInfo);
                        }
                    }
                }
                return;
            }
            ZeusLogger.errReport(ZeusLogger.TAG_INIT, "initServerManager failed. packageInfo:".concat(String.valueOf(packageInfo)));
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public final void b(int i2, int i3, @Nullable String str, int i4, @Nullable Throwable th) {
        for (Object obj : e()) {
            this.d.post(new d(this, obj, i2, i3, str, i4, th));
        }
    }

    public final synchronized void c(Application application, boolean z) {
        if (this.a) {
            ZeusLogger.w(ZeusLogger.TAG_INIT, "ZeusManager zeus has been inited!");
            return;
        }
        b(3000, 0, null, -1, null);
        Zeus.setAppContext(application);
        GlobalParam globalParam = GlobalParam.getInstance();
        globalParam.init();
        if (application != null) {
            ZeusLogger.setDebug(globalParam.isDebug());
            ZeusLogger.i(ZeusLogger.TAG_INIT, "ZeusManager init, context = " + application + ", hParam = " + globalParam);
            h.f.c(new a(this));
            if (GlobalParam.getInstance().isPostBgDexOptByInit()) {
                e.a();
            }
            if (z) {
                Zeus.onPrivacyAgreed();
            }
            g.c a2 = g.c.a();
            b bVar = new b(this);
            synchronized (a2.a) {
                a2.a.add(bVar);
            }
            if (!globalParam.isCloseFlipped()) {
                glide.a();
            }
            if (Build.VERSION.SDK_INT == 29) {
                h.f.c(new c(this));
            }
            if (glide.a0.a.z.l.l()) {
                try {
                    FieldUtils.writeField(h.b.a(), "mHiddenApiWarningShown", Boolean.TRUE);
                    ZeusLogger.w(ZeusLogger.TAG_INIT, "ZeusManager disableApiWarningShownForAndroidP, true");
                } catch (Exception e2) {
                    ZeusLogger.errReport(ZeusLogger.TAG_INIT, "disableApiWarningShownForAndroidP failed", e2);
                }
            }
            d();
            ContentProviderManager.getInstance().initSystemContentProviderInfo();
            glide.a0.a.v.a.a(application);
            this.a = true;
            b(ZeusPluginEventCallback.EVENT_FINISH_INITIALIZATION, 0, null, -1, null);
            return;
        }
        throw new IllegalArgumentException("context must be not null !!!");
    }

    public final Object[] e() {
        Object[] array;
        synchronized (this.c) {
            array = !this.c.isEmpty() ? this.c.toArray() : null;
        }
        return array == null ? new Object[0] : array;
    }
}
