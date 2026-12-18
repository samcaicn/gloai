package com.bytedance.android.livesdk.jsbridge.methods;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: AwemeProxyMethods.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject> {
    private final String a;

    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public c(String str) {
        this.a = str;
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        a(jSONObject, "method", this.a);
        if ("recharge".equals(jSONObject.optString("enter_from"))) {
            if (jSONObject.has("is_minor")) {
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
                if (IHostAction.IBeautyValueChangeService.GENDER_FEMALE.equals(jSONObject.optString("is_minor"))) {
                    Intent intent = new Intent();
                    intent.putExtra(IWalletService.KEY_VERIFY_RESULT, 2);
                    if (activity != null) {
                        ZeusTransformUtils.setResult(activity, 0, intent, "com.byted.broadcast.lite");
                    }
                } else if (IHostAction.IBeautyValueChangeService.GENDER_MALE.equals(jSONObject.optString("is_minor"))) {
                    Intent intent2 = new Intent();
                    intent2.putExtra(IWalletService.KEY_VERIFY_RESULT, 3);
                    if (activity != null) {
                        ZeusTransformUtils.setResult(activity, -1, intent2, "com.byted.broadcast.lite");
                    }
                }
            }
            finishWithSuccess();
            return;
        }
        if ("syncCertificationStatus".equals(this.a)) {
            try {
                int optInt = jSONObject.optInt("type");
                int optInt2 = jSONObject.optInt("result");
                int optInt3 = jSONObject.optInt("is_enter_live");
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.event.g(optInt, optInt2, jSONObject.optString("enter_from"), optInt3));
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("syncCertificationStatus", e);
            }
        }
        ((IHostAction) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).handleSchemaWithCallback((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "//verify/handlejsmethods", jSONObject, new IHostAction.SchemeCallback() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$c$05x7gmBfqSBrgfkEA7ICQIzC5jQ
            @Override // com.bytedance.android.livehostapi.platform.IHostAction.SchemeCallback
            public final void onCallBack(int i, JSONObject jSONObject2) {
                c.this.a(i, jSONObject2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, JSONObject jSONObject) {
        if (i == 1) {
            finishWithResult(jSONObject);
        } else {
            finishWithFailure();
        }
    }

    private void a(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Exception unused) {
        }
    }
}
