package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.h5.utils.CJPayXBridgeUtils;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: XPayTTPayMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayTTPayMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "()V", "name", "", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayTTPayMethod extends IXPayBaseMethod {
    private final String name = "ttcjpay.ttpay";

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
        String optString = params.optString("sdk_info");
        int optInt = params.optInt(NotificationCompat.CATEGORY_SERVICE, -1);
        String optString2 = params.optString("sub_way", "");
        String optString3 = params.optString("ext", "{}");
        String optString4 = params.optString("referer", "");
        String optString5 = params.optString("did");
        String optString6 = params.optString("aid");
        HashMap<String, String> convertJsonToMap = CJPayXBridgeUtils.convertJsonToMap(params.optJSONObject("riskInfoParams"));
        final HashMap hashMap = new HashMap();
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        if (cJPayCallBackCenter.getGeneralPay() != null) {
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            cJPayHostInfo.setContext(context2);
            cJPayHostInfo.setRiskInfoParams((Map) ZeusTransformUtils.preCheckCast(convertJsonToMap, Map.class, "com.byted.broadcast.lite"));
            CJPayHostInfo.did = optString5;
            CJPayHostInfo.aid = optString6;
            CJPayCallBackCenter cJPayCallBackCenter2 = CJPayCallBackCenter.getInstance();
            l.b(cJPayCallBackCenter2, "CJPayCallBackCenter.getInstance()");
            cJPayCallBackCenter2.getGeneralPay().pay((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), optString, optInt, optString2, optString4, optString3, IGeneralPay.FromH5, CJPayHostInfo.INSTANCE.copy(cJPayHostInfo), (IGeneralPay.IGeneralPayCallback) ZeusTransformUtils.preCheckCast(new IGeneralPay.IGeneralPayCallback(hashMap, iCJPayXBridgeCallback) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayTTPayMethod$callNative$1
                final /* synthetic */ ICJPayXBridgeCallback $callback;
                final /* synthetic */ HashMap $ret;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.$callback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay.IGeneralPayCallback
                public final void onResult(int i, String str) {
                    try {
                        ((Map) ZeusTransformUtils.preCheckCast(this.$ret, Map.class, "com.byted.broadcast.lite")).put("code", Integer.valueOf(i));
                        Map map = (Map) ZeusTransformUtils.preCheckCast(this.$ret, Map.class, "com.byted.broadcast.lite");
                        l.b(str, NotificationCompat.CATEGORY_MESSAGE);
                        map.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        this.$callback.success((Map) ZeusTransformUtils.preCheckCast(this.$ret, Map.class, "com.byted.broadcast.lite"));
                    } catch (Exception unused) {
                        this.$callback.fail((Map) ZeusTransformUtils.preCheckCast(this.$ret, Map.class, "com.byted.broadcast.lite"));
                    }
                    CJPayCallBackCenter.getInstance().releaseAll();
                }
            }, IGeneralPay.IGeneralPayCallback.class, "com.byted.broadcast.lite"));
            return;
        }
        iCJPayXBridgeCallback.fail((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }
}
