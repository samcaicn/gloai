package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.livesdk.log.model.w;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: RichChatMessageFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class x extends a<w> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (w) ZeusTransformUtils.preCheckCast(obj, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, w wVar) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) wVar);
        if (wVar == null) {
            return;
        }
        map2.put("prompt", wVar.a());
    }
}
