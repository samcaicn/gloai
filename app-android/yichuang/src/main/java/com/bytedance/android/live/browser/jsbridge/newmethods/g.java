package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.inject.Inject;
import org.json.JSONObject;

/* compiled from: BroadcastMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g extends com.bytedance.ies.web.jsbridge2.f<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    @Inject
    IJsBridgeService f2991a;

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public g() {
        BrowserServiceImpl.INSTANCE.a().d().a(this);
    }

    public JSONObject a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        this.f2991a.a("H5_webcastNotification", (String) jSONObject);
        com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.q.f(jSONObject));
        return null;
    }
}
