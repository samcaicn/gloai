package com.bytedance.android.livesdk.performance.d;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: BatteryParamsComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        map2.put(IPerformanceManager.Battery.battery_level, String.valueOf(performanceCacheData.getM()));
        map2.put(IPerformanceManager.Battery.battery_state_android, String.valueOf(performanceCacheData.getR()));
        map2.put(IPerformanceManager.Battery.battery_current, String.valueOf(performanceCacheData.getT()));
        map2.put(IPerformanceManager.Battery.battery_voltage, String.valueOf(performanceCacheData.getN()));
        map2.put(IPerformanceManager.Battery.battery_health, String.valueOf(performanceCacheData.getP()));
        map2.put(IPerformanceManager.Battery.battery_scale, String.valueOf(performanceCacheData.getO()));
    }
}
