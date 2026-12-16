package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.livesdk.log.model.r;
import com.bytedance.android.livesdk.log.model.x;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: SendDoodleGiftFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class z extends a<x> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (x) ZeusTransformUtils.preCheckCast(obj, x.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, x xVar) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) xVar);
        if (xVar == null) {
            return;
        }
        map2.put("gift_type", xVar.a());
        map2.put(ILiveRoomPlayFragment.ENTER_LIVE_GITF_ID, xVar.b());
        map2.put("money", String.valueOf(xVar.c()));
        if (r.b == xVar.d()) {
            map2.put("guest_id", String.valueOf(xVar.e()));
        }
    }
}
