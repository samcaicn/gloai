package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.b;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: AnchorLinkFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends a<b> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, b bVar) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) bVar);
        if (bVar == null) {
            return;
        }
        if (bVar.b() > 0) {
            map2.put("channel_id", String.valueOf(bVar.b()));
        }
        if (!TextUtils.isEmpty(bVar.c())) {
            map2.put("invitee_id", bVar.c());
        }
        map2.put("invitee_list", bVar.d());
        map2.put("connection_type", bVar.a());
        map2.put("anchor_connect_status", String.valueOf(bVar.e()));
        if (!TextUtils.isEmpty(bVar.f())) {
            map2.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, bVar.f());
        }
        map2.put("inviter_id", String.valueOf(bVar.g()));
        map2.put("linkmic_timestamp", String.valueOf(System.currentTimeMillis()));
        map2.put("right_user_id", String.valueOf(bVar.c()));
    }
}
