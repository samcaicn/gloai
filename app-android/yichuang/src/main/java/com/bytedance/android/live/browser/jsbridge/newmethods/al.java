package com.bytedance.android.live.browser.jsbridge.newmethods;

import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: MonitorMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class al extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("type");
        JSONObject jSONObject2 = jSONObject.getJSONObject("args");
        optString.hashCode();
        char c2 = 65535;
        switch (optString.hashCode()) {
            case -1853762817:
                if (optString.equals("monitorStatusAndDuration")) {
                    c2 = 0;
                    break;
                }
                break;
            case -858688242:
                if (optString.equals("monitorDuration")) {
                    c2 = 1;
                    break;
                }
                break;
            case 1821543916:
                if (optString.equals("monitorStatus")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                c(jSONObject2);
                return null;
            case 1:
                b(jSONObject2);
                return null;
            case 2:
                a(jSONObject2);
                return null;
            default:
                return null;
        }
    }

    private void a(JSONObject jSONObject) {
        com.bytedance.android.live.core.monitor.f.a(jSONObject.optString(NotificationCompat.CATEGORY_SERVICE), jSONObject.optInt(NotificationCompat.CATEGORY_STATUS), jSONObject.optJSONObject("ext_json"));
    }

    private void b(JSONObject jSONObject) {
        com.bytedance.android.live.core.monitor.f.a(jSONObject.optString(NotificationCompat.CATEGORY_SERVICE), jSONObject.optLong("duration"), jSONObject.optJSONObject("ext_json"));
    }

    private void c(JSONObject jSONObject) {
        com.bytedance.android.live.core.monitor.f.a(jSONObject.optString(NotificationCompat.CATEGORY_SERVICE), jSONObject.optInt(NotificationCompat.CATEGORY_STATUS), jSONObject.optLong("duration"), jSONObject.optJSONObject("ext_json"));
    }
}
