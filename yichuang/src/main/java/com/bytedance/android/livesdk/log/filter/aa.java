package com.bytedance.android.livesdk.log.filter;

import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.log.model.r;
import com.bytedance.android.livesdk.log.model.y;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: SendGiftResultFilter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class aa extends a<y> {
    @Override // com.bytedance.android.livesdk.log.filter.a, com.bytedance.android.livesdk.log.filter.i
    public /* synthetic */ void a(Map map, Object obj) {
        a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (y) ZeusTransformUtils.preCheckCast(obj, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(Map<String, String> map, y yVar) {
        String str;
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.a(map2, (Map<String, String>) yVar);
        if (yVar == null) {
            return;
        }
        c b = yVar.b();
        Prop d = yVar.d();
        String str2 = r.b == yVar.e() ? "guest_" : "";
        if (b != null && b.i()) {
            str = "animation_gift";
        } else if (yVar.g() == 1) {
            str = "single_gift";
        } else if (yVar.f() <= 1 || yVar.h() <= 1) {
            str = yVar.h() > 1 ? "bunching_gift" : "running_gift";
        } else {
            str = "bunchrunning_gift";
        }
        if (!map2.containsKey(ILiveRoomPlayFragment.REQUEST_PAGE)) {
            map2.put(ILiveRoomPlayFragment.REQUEST_PAGE, "normal");
        }
        String str3 = yVar.c() > 0 ? "prop_type" : "gift_type";
        String str4 = yVar.c() > 0 ? "prop_id" : ILiveRoomPlayFragment.ENTER_LIVE_GITF_ID;
        map2.put(str3, str2 + str);
        map2.put(str4, String.valueOf(yVar.c() > 0 ? yVar.c() : yVar.a()));
        if (yVar.c() <= 0) {
            map2.put("gift_cnt", String.valueOf(yVar.g()));
        } else {
            map2.put("prop_cnt", String.valueOf(yVar.g()));
        }
        map2.put("group_cnt", String.valueOf(yVar.h()));
        map2.put("combo_cnt", String.valueOf(yVar.f()));
        if (r.b == yVar.e()) {
            map2.put("guest_id", String.valueOf(yVar.i()));
        }
        if (yVar.c() <= 0 && b != null) {
            map2.put("money", String.valueOf(yVar.g() * b.e()));
        } else if (yVar.c() > 0 && d != null && b != null) {
            map2.put("income", String.valueOf(yVar.g() * b.e()));
            map2.put("money", String.valueOf(yVar.g() * b.e()));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (yVar.c() <= 0) {
                jSONObject.put(String.valueOf(yVar.a()), String.valueOf(yVar.g()));
                map2.put("gift_info", jSONObject.toString());
            } else {
                jSONObject.put(String.valueOf(yVar.c()), String.valueOf(yVar.g()));
                map2.put("prop_info", jSONObject.toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
