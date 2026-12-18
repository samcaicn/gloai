package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import com.bytedance.android.live.core.verify.api.VerifyResponBean;
import com.bytedance.android.live.core.verify.b.b;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.business.IHostOCRApiProxy;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OcrOpenLiveCertMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class u extends com.bytedance.ies.web.jsbridge2.e<a, JSONObject> {
    private IHostOCRApiProxy a;
    private CompositeDisposable b = new CompositeDisposable();

    /* compiled from: OcrOpenLiveCertMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("identity_code")
        public String a;

        @SerializedName("identity_name")
        public String b;

        @SerializedName("enter_from")
        public String c;

        @SerializedName("params")
        public com.bytedance.android.livesdk.ar.b.a d;

        @SerializedName("skip_record_verify")
        public boolean e;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        this.a = (IHostOCRApiProxy) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostOCRApiProxy.class), IHostOCRApiProxy.class, "com.byted.broadcast.lite");
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        if (this.a == null || iUserService == null || iHostContext == null || !iUserService.user().d() || aVar == null) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(-1000, "ocr service proxy is unavaliable"));
        } else {
            com.bytedance.android.live.core.verify.d.a_.a(new b.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(aVar.d.a).c(aVar.d.b).a(aVar.d.c).f(aVar.c).a("recharge".equals(aVar.c)).d(aVar.a).e(aVar.b).b(aVar.e).a(new com.bytedance.android.live.core.verify.a.a() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$u$Xl1oLky17KBdOI1ajZO-RTGhznc
                public final void onVerify(boolean z, Map map) {
                    u.this.b(z, map);
                }
            }).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(boolean z, Map map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || map2.size() == 0) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(-1000, "ocr service proxy is unavaliable"));
        } else if (((Boolean) ZeusTransformUtils.preCheckCast(map2.get("isThrowable"), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(-1000, (String) ZeusTransformUtils.preCheckCast(map2.get("msg"), String.class, "com.byted.broadcast.lite")));
        } else {
            a(z, map2);
        }
    }

    private void a(boolean z, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(map2.get("isThrowable"), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !z) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(-1000, "ocr service proxy is unavaliable"));
        } else {
            a(map2);
        }
    }

    private void a(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(map2.get("errCode"), Integer.class, "com.byted.broadcast.lite")).intValue();
        VerifyResponBean verifyResponBean = (VerifyResponBean) ZeusTransformUtils.preCheckCast(map2.get("live_response"), VerifyResponBean.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status_code", intValue);
            jSONObject.put("data", a(verifyResponBean));
            finishWithResult(jSONObject);
        } catch (JSONException unused) {
            finishWithResult(com.bytedance.android.live.browser.jsbridge.w.a(-1000, "ocr service proxy is unavaliable"));
        }
    }

    public void onTerminate() {
        this.a = null;
        this.b.clear();
    }

    private static JSONObject a(VerifyResponBean verifyResponBean) {
        JSONObject jSONObject = new JSONObject();
        if (verifyResponBean != null) {
            try {
                jSONObject.put("is_verified", verifyResponBean.isVerified);
                jSONObject.put("use_manual_verify", verifyResponBean.useManualVerify);
                jSONObject.put("prompts_type", verifyResponBean.promptsType);
                jSONObject.put("sdk_verified", verifyResponBean.sdkVerified);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }
}
