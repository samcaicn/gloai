package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.os.Bundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: CloseLiveRoomMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class q extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        com.bytedance.android.livesdk.chatroom.event.y yVar = new com.bytedance.android.livesdk.chatroom.event.y(6);
        Bundle bundle = new Bundle();
        bundle.putBoolean("DATA_BOOLEAN_SKIP_INTERCEPTOR", true);
        yVar.a(bundle);
        com.bytedance.android.livesdk.ak.a.a().a(yVar);
        return null;
    }
}
