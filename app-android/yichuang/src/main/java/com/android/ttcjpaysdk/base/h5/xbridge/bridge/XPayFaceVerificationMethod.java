package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.app.Activity;
import android.content.Context;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: XPayFaceVerificationMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayFaceVerificationMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "()V", "name", "", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayFaceVerificationMethod extends IXPayBaseMethod {
    private final String name = "ttcjpay.faceVerification";

    public String getName() {
        return this.name;
    }

    @Override // com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod
    public void callNative(Context context, JSONObject params, ICJPayXBridgeCallback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        l.d(iCJPayXBridgeCallback, "callback");
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        String optString = params.optString("scene");
        l.b(optString, "params.optString(\"scene\")");
        map.put("scene", optString);
        String optString2 = params.optString("ticket");
        l.b(optString2, "params.optString(\"ticket\")");
        map.put("ticket", optString2);
        String optString3 = params.optString("mode");
        l.b(optString3, "params.optString(\"mode\")");
        map.put("mode", optString3);
        String optString4 = params.optString("cert_app_id");
        l.b(optString4, "params.optString(\"cert_app_id\")");
        map.put("cert_app_id", optString4);
        CJPayCallBackCenter.getInstance().doFaceLive((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), map, (TTCJPayDoFaceLive.TTCJPayFaceLiveCallback) ZeusTransformUtils.preCheckCast(new TTCJPayDoFaceLive.TTCJPayFaceLiveCallback(iCJPayXBridgeCallback) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayFaceVerificationMethod$callNative$faceLiveCallback$1
            final /* synthetic */ ICJPayXBridgeCallback $callback;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$callback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.TTCJPayFaceLiveCallback
            public final void onResult(JSONObject jSONObject) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    int optInt = jSONObject.optInt("errorCode");
                    String optString5 = jSONObject.optString("errorMsg");
                    jSONObject2.put("code", optInt);
                    jSONObject2.put("errMsg", optString5);
                    jSONObject2.put("ticket", jSONObject.optString("ticket"));
                    jSONObject2.put("faceData", jSONObject.has("jsonData") ? jSONObject.optJSONObject("jsonData").optString("sdk_data") : "");
                } catch (Exception unused) {
                }
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("data", jSONObject2);
                this.$callback.success((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            }
        }, TTCJPayDoFaceLive.TTCJPayFaceLiveCallback.class, "com.byted.broadcast.lite"));
    }
}
