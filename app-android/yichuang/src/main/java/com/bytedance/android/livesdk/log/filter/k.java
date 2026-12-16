package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.i;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: LinkInfoFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k extends a<i> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i) ZeusTransformUtils.preCheckCast(obj, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, i iVar) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) iVar);
        if (iVar == null) {
            return;
        }
        if (iVar.b() > 0) {
            map2.put("channel_id", String.valueOf(iVar.b()));
        }
        if (!TextUtils.isEmpty(iVar.f())) {
            map2.put("invitee_id", iVar.f());
        }
        if (!TextUtils.isEmpty(iVar.e())) {
            map2.put("inviter_id", iVar.e());
        }
        if (!StringUtils.isEmpty(iVar.g())) {
            map2.put(ILiveRoomPlayFragment.EXTRA_LOG_MATCH_TYPE, iVar.g());
        }
        if (!StringUtils.isEmpty(iVar.h())) {
            map2.put("end_type", iVar.h());
        }
        if (!StringUtils.isEmpty(iVar.i())) {
            map2.put("connection_time", iVar.i());
        }
        if (!StringUtils.isEmpty(iVar.j())) {
            map2.put("invitee_list", iVar.j());
        }
        if (!StringUtils.isEmpty(iVar.a())) {
            map2.put("is_rematch", iVar.a());
        }
        if (iVar.d() != 0) {
            map2.put("pk_time", String.valueOf(iVar.d()));
        }
        if (StringUtils.isEmpty(iVar.getType())) {
            return;
        }
        map2.put("connection_type", iVar.getType());
        if (iVar.getType().equals("pk")) {
            if (!StringUtils.isEmpty(iVar.c())) {
                map2.put(AppConstants.BUNDLE_TITLE, iVar.c());
            }
            if (iVar.d() > 0) {
                map2.put("pk_time", String.valueOf(iVar.d()));
            }
        }
    }
}
