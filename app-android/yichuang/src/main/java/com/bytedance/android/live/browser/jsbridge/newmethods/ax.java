package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: OpenWebViewAction.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ax extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.aj(jSONObject.optString("type"), jSONObject.optString("url"), jSONObject.optInt("level")));
        return null;
    }
}
