package com.bytedance.android.livesdk.performance.d;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: StreamParamsComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        if (performanceCacheData.getB()) {
            map2.put(IPerformanceManager.Stream.stream_preview_fps, String.valueOf(performanceCacheData.getE()));
            map2.put(IPerformanceManager.Stream.stream_real_fps, String.valueOf(performanceCacheData.getF()));
            map2.put(IPerformanceManager.Stream.stream_in_cap_fps, String.valueOf(performanceCacheData.getK()));
        } else {
            map2.put(IPerformanceManager.Stream.stream_preview_fps, String.valueOf(performanceCacheData.getE()));
            map2.put(IPerformanceManager.Stream.stream_real_fps, String.valueOf(performanceCacheData.getF()));
            map2.put(IPerformanceManager.Stream.stream_host, performanceCacheData.getI());
            map2.put(IPerformanceManager.Stream.stream_surface_render, performanceCacheData.getD() ? "1" : Room.USER_FROM_TIMELINE);
        }
    }
}
