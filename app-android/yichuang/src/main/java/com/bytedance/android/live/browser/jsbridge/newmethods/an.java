package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: NotificationMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class an extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("type");
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        optString.hashCode();
        if (!optString.equals("recharge") || !TextUtils.equals(optJSONObject.optString(NotificationCompat.CATEGORY_STATUS), "1")) {
            return null;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.q.i(1, true));
        return null;
    }
}
