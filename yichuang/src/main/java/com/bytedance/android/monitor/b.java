package com.bytedance.android.monitor;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.android.monitor.b_.e;
import com.bytedance.android.monitor.b_.g;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.util.MonitorUtils;
import com.bytedance.android.monitor.util.j;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: DataMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements e {
    protected com.bytedance.android.monitor.webview.a a;

    public b(com.bytedance.android.monitor.webview.a aVar) {
        this.a = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.monitor.b_.e
    public void a(g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            MonitorExecutor.a.a().submit(new Runnable(this, gVar2) { // from class: com.bytedance.android.monitor.b_.1
                final /* synthetic */ g a;
                final /* synthetic */ b b;

                {
                    g gVar3 = (g) ZeusTransformUtils.wrapperContextForParams(gVar2, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.b = this;
                    this.a = gVar3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    b.a(this.a, this.b.a);
                }
            });
        } else {
            a(gVar2, this.a);
        }
    }

    public static void a(com.bytedance.android.monitor.entity.c cVar) {
        if (cVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (cVar.d() != null) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "client_category", cVar.d());
        }
        if (cVar.e() != null) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "client_metric", cVar.e());
        }
        if (cVar.f() != null) {
            com.bytedance.android.monitor.util.e.a(cVar.f(), "event_name", cVar.c());
            com.bytedance.android.monitor.util.e.a(jSONObject, "client_extra", cVar.f());
        }
        if (cVar.g() != null) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "client_timing", cVar.g());
        }
        String str = cVar.j() ? "samplecustom" : "newcustom";
        String a = cVar.a();
        com.bytedance.android.monitor.util.e.a(jSONObject, "url", a);
        if (a != null) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "host", j.b(a));
            com.bytedance.android.monitor.util.e.a(jSONObject, "path", j.a(a));
        }
        com.bytedance.android.monitor.util.e.a(jSONObject, "ev_type", "custom");
        com.bytedance.android.monitor.util.e.a(jSONObject, cVar.h());
        if (!TextUtils.isEmpty(cVar.i())) {
            com.bytedance.android.monitor.util.e.a(jSONObject, "virtual_aid", cVar.i());
        }
        a(cVar.k(), jSONObject, str, cVar.b(), false);
    }

    public static void a(com.bytedance.android.monitor.webview.a aVar, JSONObject jSONObject, String str, String str2, boolean z) {
        com.bytedance.android.monitor.webview.a aVar2 = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (jSONObject == null) {
                throw new NullPointerException("data should not be null");
            }
            if (aVar2 == null) {
                throw new NullPointerException("monitor should not be null");
            }
            a(aVar2, jSONObject, str, "", str2, z);
        } catch (Throwable th) {
            com.bytedance.android.monitor.util.c.a(th);
        }
    }

    public static void a(g gVar, com.bytedance.android.monitor.webview.a aVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.monitor.webview.a aVar2 = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (gVar2 == null) {
                throw new NullPointerException("data should not be null");
            }
            if (aVar2 == null) {
                throw new NullPointerException("monitor should not be null");
            }
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.monitor.util.e.a(jSONObject, "event_type", gVar2.getC().a);
            if (gVar2.b() != null) {
                com.bytedance.android.monitor.util.e.a(jSONObject, "nativeBase", gVar2.b().a());
            }
            if (gVar2.getC() != null) {
                com.bytedance.android.monitor.util.e.a(jSONObject, "nativeInfo", gVar2.getC().a());
            }
            if (gVar2.c() != null) {
                com.bytedance.android.monitor.util.e.a(jSONObject, "jsInfo", gVar2.c());
            }
            if (gVar2.d() != null) {
                com.bytedance.android.monitor.util.e.a(jSONObject, "jsBase", gVar2.d());
            }
            if (gVar2.g() != null) {
                com.bytedance.android.monitor.util.e.a(jSONObject, "containerBase", gVar2.g().a());
            }
            if (gVar2.f() != null) {
                com.bytedance.android.monitor.util.e.a(jSONObject, "containerInfo", gVar2.f().a());
            }
            a(aVar2, jSONObject, gVar2.h(), gVar2.i(), gVar2.getA(), !a(gVar2.h()));
        } catch (Throwable th) {
            com.bytedance.android.monitor.util.c.a(th);
        }
    }

    private static void a(com.bytedance.android.monitor.webview.a aVar, JSONObject jSONObject, String str, String str2, String str3, boolean z) {
        com.bytedance.android.monitor.webview.a aVar2 = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.monitor.util.e.a(jSONObject2, "extra", jSONObject);
        String a = MonitorUtils.a(str, str2, str3);
        HybridMonitor.getInstance().notifyReportInterceptor(a, str, str2, jSONObject2);
        if (aVar2 != null && a(jSONObject2, a)) {
            aVar2.a(a, 0, null, jSONObject2);
            com.bytedance.android.monitor.h.b.a("DataMonitor", "monitor : " + a);
        }
        if (z) {
            com.bytedance.android.monitor.util.a.a("BDHybridMonitor", String.format("service:%s,data:%s", a, jSONObject2));
        }
    }

    private static boolean a(String str) {
        return "jsbPerf".equals(str);
    }

    private static boolean a(JSONObject jSONObject, String str) {
        String str2 = null;
        if (jSONObject != null && str != null) {
            try {
                JSONObject c = com.bytedance.android.monitor.util.e.c(jSONObject, "extra");
                str2 = com.bytedance.android.monitor.util.e.b(c, "virtual_aid");
                if (TextUtils.isEmpty(str2)) {
                    str2 = com.bytedance.android.monitor.util.e.b(com.bytedance.android.monitor.util.e.c(c, "nativeBase"), "virtual_aid");
                }
            } catch (Throwable th) {
                com.bytedance.android.monitor.util.c.a(th);
                return true;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = Constants.DEFAULT_GROUP;
        }
        return !c.a().a(str2, str);
    }
}
