package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import android.text.TextUtils;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.ss.android.common.lib.MobClickCombiner;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: ReportADLogMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class bb extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("tag");
        String optString2 = jSONObject.optString("label");
        String optString3 = jSONObject.optString("refer");
        String optString4 = jSONObject.optString("logExtra");
        String optString5 = jSONObject.optString("groupID");
        String optString6 = jSONObject.optString("creativeID");
        JSONObject optJSONObject = jSONObject.optJSONObject("extraParams");
        if (optJSONObject == null) {
            optJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = optJSONObject;
        jSONObject2.put("refer", optString3);
        jSONObject2.put("log_extra", optString4);
        jSONObject2.put("is_ad_event", "1");
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            hashMap.put(str, jSONObject2.optString(str));
        }
        hashMap.put("category", "umeng");
        hashMap.put("tag", optString);
        hashMap.put("value", optString6);
        hashMap.put("ext_value", optString5);
        if (TextUtils.equals("click", optString2)) {
            com.bytedance.android.livesdk.u.h.a().a("realtime_click", hashMap, new Object[0]);
            jSONObject2.put("has_v3", "1");
            try {
                MobClickCombiner.onEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), optString, optString2, Long.parseLong(optString6), Long.parseLong(optString5), jSONObject2);
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        hashMap.put("ad_event_version", UserInfo.PWD_NOT_CHECK_PWD);
        com.bytedance.android.livesdk.u.h.a().a(optString2, hashMap, new Object[0]);
        return null;
    }
}
