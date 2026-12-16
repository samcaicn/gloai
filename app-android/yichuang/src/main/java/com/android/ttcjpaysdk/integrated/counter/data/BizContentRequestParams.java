package com.android.ttcjpaysdk.integrated.counter.data;

import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class BizContentRequestParams {
    public String cd_raw_url;
    public Map<String, String> params;
    public RiskInfo risk_info;
    public String service;

    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, String> map = this.params;
            if (map != null) {
                JSONObject mapToJSONObj = mapToJSONObj(map);
                if (mapToJSONObj != null) {
                    jSONObject.put("params", mapToJSONObj);
                } else {
                    jSONObject.put("params", "");
                }
            } else {
                jSONObject.put("params", "");
            }
            String str = this.service;
            if (str != null) {
                jSONObject.put(NotificationCompat.CATEGORY_SERVICE, str);
            }
            String str2 = this.cd_raw_url;
            if (str2 != null) {
                jSONObject.put("cd_raw_url", str2);
            }
            RiskInfo riskInfo = this.risk_info;
            if (riskInfo != null) {
                jSONObject.put("risk_info", riskInfo.toJson());
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    private JSONObject mapToJSONObj(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
            }
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
