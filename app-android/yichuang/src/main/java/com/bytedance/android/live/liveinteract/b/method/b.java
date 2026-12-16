package com.bytedance.android.live.liveinteract.b.method;

import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: InteractAudienceInviteMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends f<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private a f4454a;

    public /* synthetic */ Object invoke(Object obj, g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public b(a aVar) {
        this.f4454a = aVar;
    }

    public Object a(JSONObject jSONObject, g gVar) throws Exception {
        String optString = jSONObject.optString("sec_target_uid");
        a aVar = this.f4454a;
        if (aVar == null) {
            return null;
        }
        aVar.a("cmd_interact_audience_invite", optString);
        return null;
    }
}
