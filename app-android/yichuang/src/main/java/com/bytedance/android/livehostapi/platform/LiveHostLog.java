package com.bytedance.android.livehostapi.platform;

import android.util.Log;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livesdk.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostLog implements IHostLog {
    private static final String TAG = "LiveHostLog";

    public LiveHostLog() {
        e.a((Class<LiveHostLog>) IHostLog.class, this);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostLog
    public void logV3(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (!str.startsWith("tobsdk_")) {
            str = "tobsdk_" + str;
        }
        if (k.a()) {
            Log.i(TAG, "logV3: " + str + "| content: " + mapToJSONObject(map2).toString());
        }
        try {
            map2.put("params_for_special", "livesdk");
        } catch (UnsupportedOperationException unused) {
            HashMap hashMap = new HashMap(map2);
            map2.put("params_for_special", "livesdk");
            map2 = hashMap;
        }
        BDLiveSdk.appLog().log(str, map2);
    }

    private JSONObject mapToJSONObject(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || map2.isEmpty()) {
            return new JSONObject();
        }
        Iterator it = map2.entrySet().iterator();
        JSONObject jSONObject = new JSONObject();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            try {
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }
}
