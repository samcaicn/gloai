package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: SaveLocalDataMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class bd extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.tools.a.e f2930a = com.bytedance.android.tools.a.i.a("webcast_jsb_local_data");

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("key");
        String optString2 = jSONObject.optString("data");
        com.bytedance.android.tools.a.e eVar = this.f2930a;
        if (eVar == null) {
            return null;
        }
        eVar.a(optString, optString2);
        return null;
    }
}
