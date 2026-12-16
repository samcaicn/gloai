package com.bytedance.android.livesdk.performance.a;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: StreamJsonComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!performanceCacheData.getB()) {
                if (!performanceCacheData.ao()) {
                    jSONObject.put("surface_render", performanceCacheData.getD() ? "1" : Room.USER_FROM_TIMELINE);
                    jSONObject.put("preview_fps", performanceCacheData.getE());
                    jSONObject.put("real_fps", performanceCacheData.getF());
                    jSONObject.put("pull_cdn_ip", performanceCacheData.getG());
                    jSONObject.put("pull_play_url", performanceCacheData.getH());
                    jSONObject.put("pull_download_speed", performanceCacheData.getJ());
                }
            } else {
                jSONObject.put("preview_fps", performanceCacheData.getE());
                jSONObject.put("in_cap_fps", performanceCacheData.getK());
                jSONObject.put("real_fps", performanceCacheData.getF());
            }
        } catch (Exception unused) {
        }
        map2.put(IPerformanceManager.MODULE_STREAM, jSONObject.toString());
        map2.put("surface_render", performanceCacheData.getD() ? "1" : Room.USER_FROM_TIMELINE);
    }
}
