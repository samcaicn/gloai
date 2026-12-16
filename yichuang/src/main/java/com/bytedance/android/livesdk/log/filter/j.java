package com.bytedance.android.livesdk.log.filter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.model.h;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: LinkCrossRoomFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j extends a<h> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (h) ZeusTransformUtils.preCheckCast(obj, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, h hVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (hVar == null) {
            return;
        }
        if (hVar.a() > 0) {
            map2.put("channel_id", String.valueOf(hVar.a()));
        }
        if (!TextUtils.isEmpty(hVar.b())) {
            map2.put("right_user_id", hVar.b());
        }
        map2.put("is_oncemore", String.valueOf(hVar.g()));
        if (hVar.c() > 0) {
            map2.put("pk_time", String.valueOf(hVar.c()));
            map2.put("connection_type", hVar.d());
            map2.put(ILiveRoomPlayFragment.EXTRA_LOG_MATCH_TYPE, hVar.e());
            if (hVar.f() > 0) {
                map2.put("pk_id", String.valueOf(hVar.f()));
            }
            if (StringUtils.isEmpty(hVar.h())) {
                map2.put(AppConstants.BUNDLE_TITLE, hVar.h());
            }
            if (hVar.i() > 0) {
                map2.put("backdoor_time", String.valueOf(hVar.i()));
            }
        } else {
            map2.put("connection_type", hVar.d());
        }
        map2.put(ILiveRoomPlayFragment.REQUEST_PAGE, hVar.j());
        map2.put("is_reinvite", String.valueOf(hVar.k()));
        if (!TextUtils.isEmpty(hVar.l())) {
            map2.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, hVar.l());
        }
        map2.put("linkmic_timestamp", String.valueOf(System.currentTimeMillis()));
    }
}
