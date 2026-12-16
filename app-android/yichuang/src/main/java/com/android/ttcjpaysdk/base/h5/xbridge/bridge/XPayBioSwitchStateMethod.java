package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.h5.utils.CJPayXBridgeUtils;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintService;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintSwitchCallback;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: XPayBioSwitchStateMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayBioSwitchStateMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "()V", "name", "", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayBioSwitchStateMethod extends IXPayBaseMethod {
    private final String name = "ttcjpay.switchBioPaymentState";

    public String getName() {
        return this.name;
    }

    @Override // com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod
    public void callNative(Context context, JSONObject params, ICJPayXBridgeCallback callback) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        final ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        l.d(iCJPayXBridgeCallback, "callback");
        String optString = params.optString(CJOuterPayManager.KEY_APP_ID);
        String optString2 = params.optString("merchantId");
        String optString3 = params.optString("did");
        String optString4 = params.optString("uid");
        String optString5 = params.optString("open");
        params.optString("signType");
        params.optString("sign");
        params.optString("timestamp");
        HashMap<String, String> convertJsonToMap = CJPayXBridgeUtils.convertJsonToMap(params.optJSONObject("riskInfoParams"));
        final HashMap hashMap = new HashMap();
        ICJPayFingerprintService iCJPayFingerprintService = (ICJPayFingerprintService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFingerprintService.class), ICJPayFingerprintService.class, "com.byted.broadcast.lite");
        if (iCJPayFingerprintService != null) {
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            cJPayHostInfo.merchantId = optString2;
            cJPayHostInfo.appId = optString;
            cJPayHostInfo.setRiskInfoParams((Map) ZeusTransformUtils.preCheckCast(convertJsonToMap, Map.class, "com.byted.broadcast.lite"));
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString4, CharSequence.class, "com.byted.broadcast.lite"))) {
                CJPayHostInfo.uid = optString4;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString3, CharSequence.class, "com.byted.broadcast.lite"))) {
                CJPayHostInfo.did = optString3;
            }
            ICJPayFingerprintSwitchCallback iCJPayFingerprintSwitchCallback = (ICJPayFingerprintSwitchCallback) ZeusTransformUtils.preCheckCast(new ICJPayFingerprintSwitchCallback(context2, hashMap, iCJPayXBridgeCallback) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayBioSwitchStateMethod$callNative$fingerprintSwitchCallback$1
                final /* synthetic */ ICJPayXBridgeCallback $callback;
                final /* synthetic */ Context $context;
                final /* synthetic */ HashMap $ret;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                    ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                    this.$context = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                    this.$ret = hashMap;
                    this.$callback = iCJPayXBridgeCallback2;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayFingerprintSwitchCallback
                public final void onResult(boolean z, boolean z2, String str, int i) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("code", z ? "0" : "1");
                        jSONObject.put("bioPaymentState", z2 ? "1" : "0");
                        jSONObject.put("style", i);
                        if (z) {
                            if (z2) {
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_enable_succeeded_tips, "string", "cj_pay_fingerprint_enable_succeeded_tips")));
                            } else {
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_disable_succeeded, "string", "cj_pay_fingerprint_disable_succeeded")));
                            }
                        } else if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        } else if (!z2) {
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_enable_failed, "string", "cj_pay_fingerprint_enable_failed")));
                        } else {
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_disable_failed, "string", "cj_pay_fingerprint_disable_failed")));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    ((Map) ZeusTransformUtils.preCheckCast(this.$ret, Map.class, "com.byted.broadcast.lite")).put("data", jSONObject);
                    this.$callback.success((Map) ZeusTransformUtils.preCheckCast(this.$ret, Map.class, "com.byted.broadcast.lite"));
                }
            }, ICJPayFingerprintSwitchCallback.class, "com.byted.broadcast.lite");
            if (l.a("1", optString5)) {
                iCJPayFingerprintService.openFingerprint(context2, optString4, iCJPayFingerprintSwitchCallback, CJPayHostInfo.INSTANCE.toJson(cJPayHostInfo));
                return;
            } else {
                iCJPayFingerprintService.closeFingerprint(context2, optString4, iCJPayFingerprintSwitchCallback);
                return;
            }
        }
        iCJPayXBridgeCallback.fail((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }
}
