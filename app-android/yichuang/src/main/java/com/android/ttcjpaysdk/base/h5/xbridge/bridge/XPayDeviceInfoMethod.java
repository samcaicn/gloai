package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.content.Context;
import android.os.Build;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: XPayDeviceInfoMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayDeviceInfoMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "()V", "name", "", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayDeviceInfoMethod extends IXPayBaseMethod {
    private final String name = "ttcjpay.deviceInfo";

    public String getName() {
        return this.name;
    }

    @Override // com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod
    public void callNative(Context context, JSONObject params, ICJPayXBridgeCallback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        l.d(iCJPayXBridgeCallback, "callback");
        String optString = params.optString("did");
        l.b(optString, "params.optString(\"did\")");
        String optString2 = params.optString("aid");
        l.b(optString2, "params.optString(\"aid\")");
        HashMap hashMap = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", optString);
            jSONObject.put("device_platform", "android");
            jSONObject.put("device_type", Build.MODEL);
            jSONObject.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("ac", CJPayBasicUtils.getNetworkState(CJPayHostInfo.applicationContext));
            jSONObject.put("brand", Build.MANUFACTURER);
            jSONObject.put("resolution", String.valueOf(CJPayBasicUtils.getScreenHeight(context2)) + "*" + CJPayBasicUtils.getScreenWidth(context2));
            jSONObject.put("platform", UserInfo.PWD_NOT_CHECK_PWD);
            jSONObject.put("app_name", CJPayBasicUtils.getAppName(context2));
            jSONObject.put("aid", optString2);
            jSONObject.put("version_name", CJPayBasicUtils.getAppVersionName(context2));
            jSONObject.put("version_code", String.valueOf(CJPayBasicUtils.getAppVersionCode(context2)));
            jSONObject.put("sdk_version", CJPayBasicUtils.getRealVersion());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("data", jSONObject);
            iCJPayXBridgeCallback.success((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        } catch (JSONException e) {
            e.printStackTrace();
            iCJPayXBridgeCallback.fail((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
    }
}
