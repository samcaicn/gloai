package com.bytedance.android.livesdk.performance.a_;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: CpuJsonComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IPerformanceManager.CPU.cpu_speed, performanceCacheData.getK());
            jSONObject.put(IPerformanceManager.CPU.cpu_rate, performanceCacheData.getJ());
        } catch (Exception unused) {
        }
        map2.put("cpu", jSONObject.toString());
        map2.put(IPerformanceManager.CPU.cpu_rate, String.valueOf(performanceCacheData.getJ()));
        map2.put(IPerformanceManager.CPU.cpu_speed, String.valueOf(performanceCacheData.getK()));
    }
}
