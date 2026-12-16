package com.bytedance.android.livesdk.performance.d;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: StallParamsComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        map2.put(IPerformanceManager.Stall.fps, String.valueOf(performanceCacheData.getY()));
        map2.put(IPerformanceManager.Stall.stall_video_ui_rate, String.valueOf(performanceCacheData.getZ()));
        map2.put(IPerformanceManager.Stall.stall_ui_rate, String.valueOf(performanceCacheData.getAa()));
        map2.put(IPerformanceManager.Stall.stall_video_rate, String.valueOf(performanceCacheData.getAb()));
        map2.put(IPerformanceManager.Stall.stall_ui_slight_rate, String.valueOf(performanceCacheData.getAc()));
        map2.put(IPerformanceManager.Stall.stall_ui_moderate_rate, String.valueOf(performanceCacheData.getAf()));
        map2.put(IPerformanceManager.Stall.stall_ui_serious_rate, String.valueOf(performanceCacheData.getAi()));
        map2.put(IPerformanceManager.Stall.has_stall, performanceCacheData.getAl() ? "1" : Room.USER_FROM_TIMELINE);
        map2.put(IPerformanceManager.Stall.stall_drop_frame, performanceCacheData.getAm());
        map2.put(IPerformanceManager.Stall.stall_monitor_duration, String.valueOf(performanceCacheData.getAn()));
    }
}
