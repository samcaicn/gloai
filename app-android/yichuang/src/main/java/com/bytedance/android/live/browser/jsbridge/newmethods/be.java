package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: SendLogMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class be extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("eventName");
        JSONObject optJSONObject = jSONObject.optJSONObject("params");
        HashMap hashMap = new HashMap();
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                String optString2 = optJSONObject.optString(str);
                keys.remove();
                hashMap.put(str, optString2);
            }
        }
        hashMap.put("sdk_version", String.valueOf(2114));
        hashMap.put("_param_live_platform", ILivePushWrapper.ClickTypeWrapper.LIVE);
        hashMap.put("room_orientation", com.bytedance.android.livesdk.u.h.a);
        com.bytedance.android.livesdk.u.h.a().a(optString, hashMap, new Object[0]);
        return null;
    }
}
