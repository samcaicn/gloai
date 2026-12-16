package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: RemoveStagingFlagLogFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class w extends a<v> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (v) ZeusTransformUtils.preCheckCast(obj, v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, v vVar) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) vVar);
        if (vVar != null && map2.containsKey("_staging_flag")) {
            map2.remove("_staging_flag");
        }
    }
}
