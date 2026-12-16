package com.bytedance.android.livesdk.performance.a;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: MemJsonComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("java_total", performanceCacheData.getQ());
            jSONObject.put("java_free", performanceCacheData.getR());
            jSONObject.put("java_used", performanceCacheData.getS());
            jSONObject.put("pss_dalvik", performanceCacheData.getN());
            jSONObject.put("pss_native", performanceCacheData.getO());
            jSONObject.put("pss_total", performanceCacheData.getM());
            jSONObject.put("graphics", performanceCacheData.getX());
            jSONObject.put("vmsize", performanceCacheData.getP());
            jSONObject.put("java_free_mem", performanceCacheData.getT());
            jSONObject.put("native_heap_free_mem", performanceCacheData.getU());
            jSONObject.putOpt("summary_java_heap", Long.valueOf(performanceCacheData.getV()));
            jSONObject.putOpt("summary_native_heap", Long.valueOf(performanceCacheData.getW()));
            jSONObject.putOpt("summary_code", Long.valueOf(performanceCacheData.getY()));
            jSONObject.putOpt("summary_stack", Long.valueOf(performanceCacheData.getZ()));
            jSONObject.putOpt("summary_private_other", Long.valueOf(performanceCacheData.getB()));
            jSONObject.putOpt("summary_system", Long.valueOf(performanceCacheData.getA()));
        } catch (Exception unused) {
        }
        map2.put("pss", jSONObject.toString());
        map2.put("pss_app_usage", String.valueOf(performanceCacheData.getM()));
    }
}
