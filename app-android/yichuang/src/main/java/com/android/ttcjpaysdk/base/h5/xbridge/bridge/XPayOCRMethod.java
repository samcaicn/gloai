package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.content.Context;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.h5.utils.CJPayXBridgeUtils;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayOCRService;
import com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: XPayOCRMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayOCRMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "()V", "name", "", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "bridgeParams", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayOCRMethod extends IXPayBaseMethod {
    private final String name = "ttcjpay.ocr";

    public String getName() {
        return this.name;
    }

    @Override // com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod
    public void callNative(Context context, JSONObject bridgeParams, ICJPayXBridgeCallback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(bridgeParams, "bridgeParams");
        l.d(iCJPayXBridgeCallback, "callback");
        ICJPayOCRService iCJPayOCRService = (ICJPayOCRService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayOCRService.class), ICJPayOCRService.class, "com.byted.broadcast.lite");
        if (iCJPayOCRService != null) {
            String optString = bridgeParams.optString("merchantId");
            l.b(optString, "bridgeParams.optString(\"merchantId\")");
            String optString2 = bridgeParams.optString(CJOuterPayManager.KEY_APP_ID);
            l.b(optString2, "bridgeParams.optString(\"appId\")");
            String optString3 = bridgeParams.optString("did");
            l.b(optString3, "bridgeParams.optString(\"did\")");
            String optString4 = bridgeParams.optString("aid");
            l.b(optString4, "bridgeParams.optString(\"aid\")");
            String optString5 = bridgeParams.optString("rule");
            l.b(optString5, "bridgeParams.optString(\"rule\")");
            String optString6 = bridgeParams.optString("track_base_param");
            l.b(optString6, "bridgeParams.optString(\"track_base_param\")");
            HashMap<String, String> convertJsonToMap = CJPayXBridgeUtils.convertJsonToMap(bridgeParams.optJSONObject("riskInfoParams"));
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            cJPayHostInfo.merchantId = optString;
            cJPayHostInfo.appId = optString2;
            CJPayHostInfo.did = optString3;
            CJPayHostInfo.aid = optString4;
            cJPayHostInfo.setRiskInfoParams((Map) ZeusTransformUtils.preCheckCast(convertJsonToMap, Map.class, "com.byted.broadcast.lite"));
            Map<String, String> riskInfoParams = cJPayHostInfo.getRiskInfoParams();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("risk_str", new JSONObject(riskInfoParams));
                iCJPayOCRService.startOCR(context2, optString, optString2, optString5, optString6, jSONObject.toString(), CJPayHostInfo.INSTANCE.toJson(cJPayHostInfo), (ICJPayServiceRetCallBack) ZeusTransformUtils.preCheckCast(new ICJPayServiceRetCallBack(iCJPayXBridgeCallback) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayOCRMethod$callNative$1
                    final /* synthetic */ ICJPayXBridgeCallback $callback;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.$callback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                    }

                    @Override // com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack
                    public final void onResult(String str, byte[] bArr) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(str);
                            String optString7 = jSONObject2.optString("type");
                            String optString8 = jSONObject2.optString("result");
                            String optString9 = jSONObject2.optString("cropped_img");
                            Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                            if (l.a("0", optString7)) {
                                map.put("code", 0);
                                l.b(optString8, "data");
                                map.put("data", optString8);
                                l.b(optString9, "croppedImg");
                                map.put("cropped_img", optString9);
                                this.$callback.success(map);
                            } else if (l.a("1", optString7)) {
                                map.put("code", 1);
                                this.$callback.success(map);
                            } else if (l.a("2", optString7)) {
                                map.put("code", 2);
                                this.$callback.success(map);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }, ICJPayServiceRetCallBack.class, "com.byted.broadcast.lite"));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
