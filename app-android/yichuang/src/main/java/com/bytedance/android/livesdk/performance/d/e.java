package com.bytedance.android.livesdk.performance.d;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: MemParamsComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        map2.put(IPerformanceManager.MEM.mem_pss_total, String.valueOf((performanceCacheData.getM() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_java_total, String.valueOf((performanceCacheData.getQ() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_java_free, String.valueOf((performanceCacheData.getR() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_java_used, String.valueOf((performanceCacheData.getS() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_pss_dalvik, String.valueOf((performanceCacheData.getN() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_pss_native, String.valueOf((performanceCacheData.getO() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_sum_graphics, String.valueOf((performanceCacheData.getX() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_sum_system, String.valueOf((performanceCacheData.getA() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_java_lave, String.valueOf((performanceCacheData.getT() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_native_lave, String.valueOf((performanceCacheData.getU() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_sum_native, String.valueOf((performanceCacheData.getW() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_sum_java, String.valueOf((performanceCacheData.getV() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_sum_code, String.valueOf((performanceCacheData.getY() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_sum_stack, String.valueOf((performanceCacheData.getZ() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_sum_other, String.valueOf((performanceCacheData.getB() / 1024.0d) / 1024.0d));
        map2.put(IPerformanceManager.MEM.mem_vmsize, String.valueOf((performanceCacheData.getP() / 1024.0d) / 1024.0d));
    }
}
