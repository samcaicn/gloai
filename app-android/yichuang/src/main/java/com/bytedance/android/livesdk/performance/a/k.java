package com.bytedance.android.livesdk.performance.a;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: StallJsonComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        map2.put("avg_fps", String.valueOf(performanceCacheData.getY()));
        map2.put("video_stall_count", String.valueOf(performanceCacheData.getAq()));
        map2.put("video_stall_duration", String.valueOf(performanceCacheData.getAr()));
        map2.put("total_drop_count", String.valueOf(performanceCacheData.getAp()));
        map2.put("total_drop_time", String.valueOf(performanceCacheData.getAo()));
        map2.put("ui_stall_count", String.valueOf(performanceCacheData.getAp()));
        map2.put("ui_stall_duration", String.valueOf(performanceCacheData.getAo()));
        map2.put("video_ui_total_stall_rate", String.valueOf(performanceCacheData.getZ()));
        map2.put("ui_total_stall_rate", String.valueOf(performanceCacheData.getAa()));
        map2.put("video_total_stall_rate", String.valueOf(performanceCacheData.getAb()));
        map2.put("ui_slight_stall_rate", String.valueOf(performanceCacheData.getAc()));
        map2.put("ui_moderate_stall_rate", String.valueOf(performanceCacheData.getAf()));
        map2.put("ui_serious_stall_rate", String.valueOf(performanceCacheData.getAi()));
        map2.put(IPerformanceManager.Stall.has_stall, performanceCacheData.getAl() ? "1" : Room.USER_FROM_TIMELINE);
        map2.put("ui_stall_duration_sum", String.valueOf(performanceCacheData.getAr() + performanceCacheData.getAo()));
        map2.put("ui_stall_count_sum", String.valueOf(performanceCacheData.getAq() + performanceCacheData.getAp()));
    }
}
