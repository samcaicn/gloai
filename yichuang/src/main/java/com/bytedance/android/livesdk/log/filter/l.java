package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.j;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: LiveAdLogFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l extends a<j> {
    public static final String a = "l";

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (j) ZeusTransformUtils.preCheckCast(obj, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public void a(Map<String, String> map) {
        super.a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, j jVar) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) jVar);
        if (!TextUtils.isEmpty(jVar.b())) {
            map2.put(ILiveRoomPlayFragment.IES_LIVE_EFFECT_AD_TRACK_EXTRA_SERVICE, jVar.b());
            a().put(ILiveRoomPlayFragment.IES_LIVE_EFFECT_AD_TRACK_EXTRA_SERVICE, jVar.b());
        }
        if (TextUtils.isEmpty(jVar.c())) {
            return;
        }
        map2.put("is_other_channel", jVar.c());
        a().put("is_other_channel", jVar.c());
    }
}
