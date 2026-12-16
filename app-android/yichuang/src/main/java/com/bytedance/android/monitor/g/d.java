package com.bytedance.android.monitor.g;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: HybridMonitorCustomReportService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends a implements com.bytedance.android.monitor.a.c {
    private static volatile com.bytedance.android.monitor.a.c a;
    private Map<String, JSONObject> b = new HashMap();

    private d() {
    }

    public static com.bytedance.android.monitor.a.c b() {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d();
                }
            }
        }
        return a;
    }

    @Override // com.bytedance.android.monitor.a.c
    public void a(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        if (a()) {
            if (str == null || str.length() == 0) {
                return;
            }
            String[] a2 = com.bytedance.android.monitor.l.b.a(str);
            com.bytedance.android.monitor.l.a.a(jSONObject2, "url", (Object) str);
            com.bytedance.android.monitor.l.a.a(jSONObject2, "host", (Object) a2[0]);
            com.bytedance.android.monitor.l.a.a(jSONObject2, "path", (Object) a2[1]);
            c("custom", 0, null, a(str, a2[0], a2[1], str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, i));
        }
    }

    private JSONObject a(String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        com.bytedance.android.monitor.l.a.a(jSONObject4, "event_name", str4);
        JSONObject jSONObject5 = new JSONObject();
        com.bytedance.android.monitor.l.a.a(jSONObject5, "client_category", jSONObject2);
        com.bytedance.android.monitor.l.a.a(jSONObject5, "client_metric", jSONObject3);
        com.bytedance.android.monitor.l.a.a(jSONObject5, "client_extra", jSONObject4);
        com.bytedance.android.monitor.l.a.a(jSONObject5, "ev_type", "custom");
        com.bytedance.android.monitor.l.a.a(jSONObject5, "url", str);
        com.bytedance.android.monitor.l.a.a(jSONObject5, "host", str2);
        com.bytedance.android.monitor.l.a.a(jSONObject5, "path", str3);
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str5 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.android.monitor.l.a.a(jSONObject5, str5, com.bytedance.android.monitor.l.a.a(jSONObject, str5));
            }
        }
        com.bytedance.android.monitor.l.a.a(jSONObject5, "platform", Integer.valueOf(i));
        return jSONObject5;
    }
}
