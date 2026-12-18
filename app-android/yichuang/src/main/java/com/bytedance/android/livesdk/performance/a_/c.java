package com.bytedance.android.livesdk.performance.a_;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: FrescoCacheComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements com.bytedance.android.livesdk.performance.b {
    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || performanceCacheData == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, String> ae = performanceCacheData.ae();
            if (ae != null) {
                jSONObject.put("cache_hit_ratio", ae.get("cache_hit_ratio"));
                jSONObject.put("cache_count", ae.get("cache_count"));
                jSONObject.put("cache_size", ae.get("cache_size"));
                jSONObject.put("encoded_cache_hit_ratio", ae.get("encoded_cache_hit_ratio"));
                jSONObject.put("encoded_cache_count", ae.get("encoded_cache_count"));
                jSONObject.put("encoded_cache_size", ae.get("encoded_cache_size"));
                jSONObject.put("disk_cache_hit_ratio", ae.get("disk_cache_hit_ratio"));
            }
        } catch (Exception unused) {
        }
        map2.put("pic_cache", jSONObject.toString());
    }
}
