package com.bytedance.android.livesdk.rank.entrance.c;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: HasCartMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends f<JSONObject, JSONObject> {
    private com.bytedance.ies.sdk.widgets.a a;

    @Override // com.bytedance.ies.web.jsbridge2.f
    public /* synthetic */ JSONObject invoke(JSONObject jSONObject, g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(jSONObject, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), gVar);
    }

    public b(com.bytedance.ies.sdk.widgets.a aVar) {
        this.a = aVar;
    }

    public JSONObject a(JSONObject jSONObject, g gVar) throws Exception {
        return new JSONObject();
    }
}
