package com.bytedance.android.live.browser.jsbridge.newmethods;

import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: SetFansStatusMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class bg extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {
    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        int i = jSONObject.getInt(NotificationCompat.CATEGORY_STATUS);
        com.bytedance.android.live.browser.jsbridge.event.d dVar = new com.bytedance.android.live.browser.jsbridge.event.d();
        dVar.f2626a = i;
        com.bytedance.android.livesdk.ak.a.a().a(dVar);
    }
}
