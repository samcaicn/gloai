package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean;
import com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule;
import com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.bytedance.sdk.bridge.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: XPayCloseCallbackMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayCloseCallbackMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "()V", "name", "", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "params", "Lorg/json/JSONObject;", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayCloseCallbackMethod extends IXPayBaseMethod {
    public String getName() {
        return "ttcjpay.closeCallback";
    }

    @Override // com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod
    public void callNative(Context context, JSONObject params, ICJPayXBridgeCallback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        l.d(iCJPayXBridgeCallback, "callback");
        try {
            String optString = params.optString(NotificationCompat.CATEGORY_SERVICE, "");
            l.b(optString, "params.optString(\"service\", \"\")");
            String optString2 = params.optString("code", "");
            l.b(optString2, "params.optString(\"code\", \"\")");
            String optString3 = params.optString("data", "");
            l.b(optString3, "params.optString(\"data\", \"\")");
            String optString4 = params.optString("amount", "");
            l.b(optString4, "params.optString(\"amount\", \"\")");
            String optString5 = params.optString("success_desc", "");
            l.b(optString5, "params.optString(\"success_desc\", \"\")");
            String optString6 = params.optString("fail_desc", "");
            l.b(optString6, "params.optString(\"fail_desc\", \"\")");
            String optString7 = params.optString("callback_id", "");
            l.b(optString7, "params.optString(\"callback_id\", \"\")");
            String optString8 = params.optString("ext", "");
            l.b(optString8, "params.optString(\"ext\", \"\")");
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                new CJJSBModule((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), (CJJSBModuleView) ZeusTransformUtils.preCheckCast(new CJJSBModuleView() { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayCloseCallbackMethod$callNative$cjjsbModule$1
                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void closeWebView(int disableAnimation) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void closeWebviews(List<String> idList) {
                        l.d((List) ZeusTransformUtils.wrapperContextForParams(idList, List.class, "com.byted.broadcast.lite"), "idList");
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void disableHistory() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void executeBackBlock(String title, String context3, int policy, String confirm, String cancel, String enableAnimation) {
                        l.d(title, "title");
                        l.d(context3, "context");
                        l.d(confirm, "confirm");
                        l.d(cancel, "cancel");
                        l.d(enableAnimation, "enableAnimation");
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public String getAppId() {
                        return null;
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public CJPayHostInfo getHostInfo() {
                        return null;
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public String getMerchantId() {
                        return null;
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public Intent getViewOpenIntent(CJWebviewInfoBean webviewInfoBean, CJPayHostInfo hostInfo) {
                        l.d(webviewInfoBean, "webviewInfoBean");
                        l.d(hostInfo, "hostInfo");
                        return null;
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void hideLoadingView() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public boolean isSupportScheme(String url) {
                        l.d(url, "url");
                        return false;
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void loginFailure(d dVar) {
                        l.d((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), "bridgeContext");
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void onExecuteCloseCallback(String service) {
                        l.d(service, NotificationCompat.CATEGORY_SERVICE);
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void openPageByscheme(CJWebviewInfoBean webviewInfoBean) {
                        l.d(webviewInfoBean, "webviewInfoBean");
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void sendPageStatus(int code, String url, String errMsg) {
                        l.d(url, "url");
                        l.d(errMsg, "errMsg");
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void setBlockNativeBack() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void showLoadingView() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void upateSwitchDragback(int disable) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void updateWebViewVisibility() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void updateWebviewInfo(String id) {
                        l.d(id, "id");
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public Map<String, String> updateWebviewTitle(String title, String subTitle) {
                        l.d(title, "title");
                        l.d(subTitle, "subTitle");
                        return null;
                    }
                }, CJJSBModuleView.class, "com.byted.broadcast.lite")).executeCloseAndCallback(optString, optString2, optString3, optString4, optString5, optString6, optString7, optString8);
            }
        } catch (Exception unused) {
        }
    }
}
