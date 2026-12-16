package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.e;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: FollowFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends a<e> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (e) ZeusTransformUtils.preCheckCast(obj, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, e eVar) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) eVar);
        if (eVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(eVar.a())) {
            map2.put(ILiveRoomPlayFragment.REQUEST_PAGE, eVar.a());
        }
        if (!TextUtils.isEmpty(eVar.b())) {
            map2.put("to_user_id", eVar.b());
        }
        if (!TextUtils.isEmpty(eVar.c())) {
            map2.put("type", eVar.c());
        }
        if (TextUtils.isEmpty(eVar.d())) {
            return;
        }
        map2.put("preview_source", eVar.d());
    }
}
