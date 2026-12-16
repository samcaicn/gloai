package com.bytedance.android.livesdk.jsbridge.methods;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: UserStatusMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class al implements com.bytedance.ies.web.a.d {
    public void call(com.bytedance.ies.web.a.h hVar, JSONObject jSONObject) throws Exception {
        try {
            jSONObject.put("code", "follow".equals(hVar.d.getString("type")) ? a(hVar.d.getJSONObject("args")) : 0);
        } catch (JSONException unused) {
        }
    }

    private int a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0;
        }
        try {
            FollowPair followPair = (FollowPair) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.utils.ac.a(jSONObject.toString(), FollowPair.class), FollowPair.class, "com.byted.broadcast.lite");
            if (followPair == null) {
                return 1;
            }
            followPair.setType(FollowPair.Type.FromWeb);
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(followPair);
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }
}
