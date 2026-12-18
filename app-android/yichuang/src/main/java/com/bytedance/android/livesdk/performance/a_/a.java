package com.bytedance.android.livesdk.performance.a_;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: BatteryJsonComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class a implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IPerformanceManager.Battery.battery_level, performanceCacheData.getM());
            jSONObject.put("voltage", performanceCacheData.getN());
            jSONObject.put(IPerformanceManager.Battery.battery_scale, performanceCacheData.getO());
            jSONObject.put("health", performanceCacheData.getP());
            jSONObject.put("present", performanceCacheData.getQ());
            jSONObject.put("charge_status", performanceCacheData.getR());
            jSONObject.put("charge_plugged", performanceCacheData.getS());
            jSONObject.put(IPerformanceManager.Battery.battery_current, performanceCacheData.getT());
            jSONObject.put("battery_average", performanceCacheData.getU());
            jSONObject.put("battery_energy", performanceCacheData.getV());
            jSONObject.put("temperature", performanceCacheData.getC());
        } catch (Exception unused) {
        }
        map2.put("battery", jSONObject.toString());
    }
}
