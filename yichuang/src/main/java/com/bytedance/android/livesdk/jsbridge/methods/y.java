package com.bytedance.android.livesdk.jsbridge.methods;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONObject;

/* compiled from: PanlgeTaskCenterMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class y extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {
    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        if (jSONObject == null || jSONObject.optString("type", "").isEmpty()) {
            finishWithFailure();
            return;
        }
        String optString = jSONObject.optString("type", "");
        optString.hashCode();
        char c = 65535;
        switch (optString.hashCode()) {
            case 982083419:
                if (optString.equals("getLocalExtra")) {
                    c = 0;
                    break;
                }
                break;
            case 1464083950:
                if (optString.equals("onReward")) {
                    c = 1;
                    break;
                }
                break;
            case 1667517753:
                if (optString.equals("getTaskList")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                a();
                return;
            case 1:
                a(jSONObject);
                return;
            case 2:
                b();
                return;
            default:
                finishWithFailure();
                return;
        }
    }

    private void a() {
        if (com.bytedance.android.livesdk.provider.a.b.a.a() != null) {
            finishWithResult(com.bytedance.android.livesdk.provider.a.b.a.a().e());
        } else {
            finishWithFailure();
        }
    }

    private void a(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("params");
        if (optJSONObject == null) {
            finishWithFailure();
            return;
        }
        com.bytedance.android.livesdk.provider.a.b.a.a().a(optJSONObject.optInt("type", 0), optJSONObject.optInt("status", 0), optJSONObject.optJSONObject("extra"));
        finishWithSuccess();
    }

    private void b() {
        com.bytedance.android.livesdk.provider.a.b a = com.bytedance.android.livesdk.provider.a.b.a.a();
        if (a == null) {
            finishWithResult(new com.bytedance.android.livesdk.provider.a.a((List) null, false));
        } else {
            finishWithResult(a.a(true));
        }
    }
}
