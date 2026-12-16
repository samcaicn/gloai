package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.eventbus.Observer;
import com.android.ttcjpaysdk.base.framework.event.CJPayConfirmAfterGetFaceDataEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityEvent;
import com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean;
import com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule;
import com.android.ttcjpaysdk.base.h5.utils.CJPayXBridgeUtils;
import com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView;
import com.android.ttcjpaysdk.base.h5.xbridge.annotation.CJPayXBridgeMethod;
import com.android.ttcjpaysdk.base.serverevent.mssdk.CJPayMSSDKManager;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayAliPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayAlipayAuthService;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintService;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintStateCallback;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintSwitchCallback;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.ICJPayOCRService;
import com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.settings.abtest.CJPayABExperimentKeys;
import com.android.ttcjpaysdk.base.settings.abtest.CJPayABExperimentUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.bdcaijing.tfccsmsdk.Tfcc;
import com.byted.broadcast.lite.R;
import com.bytedance.sdk.bridge.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayXBridge implements Observer {
    private HashMap<String, ICJPayXBridgeCallback> callbackMap = new HashMap<>();

    @Override // com.android.ttcjpaysdk.base.eventbus.Observer
    public void onEvent(BaseEvent baseEvent) {
        if (ZeusTransformUtils.instanceOf(baseEvent, CJPayConfirmAfterGetFaceDataEvent.class) && ((CJPayConfirmAfterGetFaceDataEvent) ZeusTransformUtils.preCheckCast(baseEvent, CJPayConfirmAfterGetFaceDataEvent.class, "com.byted.broadcast.lite")).isFromBullet()) {
            HashMap hashMap = new HashMap();
            hashMap.put("code", 0);
            ((ICJPayXBridgeCallback) ZeusTransformUtils.preCheckCast(this.callbackMap.get("ttcjpay.facepp"), ICJPayXBridgeCallback.class, "com.byted.broadcast.lite")).success(hashMap);
            EventManager.INSTANCE.unregister(this);
        }
        if (ZeusTransformUtils.instanceOf(baseEvent, CJPayFinishH5ActivityEvent.class) && ((CJPayFinishH5ActivityEvent) ZeusTransformUtils.preCheckCast(baseEvent, CJPayFinishH5ActivityEvent.class, "com.byted.broadcast.lite")).isFromBullet()) {
            ((ICJPayXBridgeCallback) ZeusTransformUtils.preCheckCast(this.callbackMap.get("ttcjpay.facepp"), ICJPayXBridgeCallback.class, "com.byted.broadcast.lite")).fail(new HashMap());
            EventManager.INSTANCE.unregister(this);
        }
    }

    @Override // com.android.ttcjpaysdk.base.eventbus.Observer
    public Class<? extends BaseEvent>[] listEvents() {
        return new Class[]{CJPayFinishH5ActivityEvent.class, CJPayConfirmAfterGetFaceDataEvent.class};
    }

    @CJPayXBridgeMethod("ttcjpay.encrypt")
    public void encrypt(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        new Handler(Looper.getMainLooper()).post(new Runnable(this, jSONObject.optString("data"), jSONObject.optString("public_key"), iCJPayXBridgeCallback2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.1
            final /* synthetic */ CJPayXBridge this$0;
            final /* synthetic */ ICJPayXBridgeCallback val$callback;
            final /* synthetic */ String val$data;
            final /* synthetic */ String val$publicKey;

            {
                ICJPayXBridgeCallback iCJPayXBridgeCallback3 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback2, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$callback = iCJPayXBridgeCallback3;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(this.val$data)) {
                    return;
                }
                int[] iArr = new int[1];
                String encodeToString = Base64.encodeToString(this.val$data.getBytes(), 2);
                if (TextUtils.isEmpty(encodeToString)) {
                    return;
                }
                String a2 = new Tfcc().a(TextUtils.isEmpty(this.val$publicKey) ? new String(CJPayBasicUtils.getTfccKey()) : this.val$publicKey, encodeToString, iArr);
                if (TextUtils.isEmpty(a2)) {
                    return;
                }
                String str = "";
                String replaceAll = a2.replace('+', '-').replace('/', '_').replaceAll("=", "");
                HashMap hashMap = new HashMap();
                int i = 0;
                try {
                    if (iArr[0] != Tfcc.a.VXERR_OK.a()) {
                        i = iArr[0];
                    }
                    hashMap.put("code", Integer.valueOf(i));
                    HashMap hashMap2 = new HashMap();
                    if (!TextUtils.isEmpty(replaceAll)) {
                        str = replaceAll;
                    }
                    hashMap2.put("value", str);
                    hashMap.put("data", hashMap2);
                    this.val$callback.success(hashMap);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @CJPayXBridgeMethod("ttcjpay.isAppInstalled")
    public void checkAppInstall(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        String str;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString("open_url");
        if (!TextUtils.isEmpty(optString)) {
            if (TextUtils.equals("weixin://", optString)) {
                str = "com.tencent.mm";
            } else {
                str = TextUtils.equals("cmbmobilebank://", optString) ? "cmb.pb" : "com.eg.android.AlipayGphone";
            }
            boolean checkAppInstalled = CJPayBasicUtils.checkAppInstalled(context2, str);
            HashMap hashMap = new HashMap();
            try {
                hashMap.put("installed", Integer.valueOf(checkAppInstalled ? 1 : 0));
                iCJPayXBridgeCallback2.success(hashMap);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        HashMap hashMap2 = new HashMap();
        try {
            hashMap2.put("errorMsg", "open_url is required");
            hashMap2.put("errorCode", "-1");
            iCJPayXBridgeCallback2.fail(hashMap2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @CJPayXBridgeMethod("ttcjpay.ocr")
    public void ocrService(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        ICJPayOCRService iCJPayOCRService = (ICJPayOCRService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayOCRService.class), ICJPayOCRService.class, "com.byted.broadcast.lite");
        if (iCJPayOCRService == null) {
            return;
        }
        String optString = jSONObject.optString("merchantId");
        String optString2 = jSONObject.optString(CJOuterPayManager.KEY_APP_ID);
        String optString3 = jSONObject.optString("did");
        String optString4 = jSONObject.optString("aid");
        String optString5 = jSONObject.optString("rule");
        String optString6 = jSONObject.optString("track_base_param");
        HashMap<String, String> convertJsonToMap = CJPayXBridgeUtils.convertJsonToMap(jSONObject.optJSONObject("riskInfoParams"));
        CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
        cJPayHostInfo.merchantId = optString;
        cJPayHostInfo.appId = optString2;
        CJPayHostInfo.did = optString3;
        CJPayHostInfo.aid = optString4;
        cJPayHostInfo.setRiskInfoParams(convertJsonToMap);
        Map<String, String> riskInfoParams = cJPayHostInfo.getRiskInfoParams();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("risk_str", new JSONObject(riskInfoParams));
            iCJPayOCRService.startOCR(context2, optString, optString2, optString5, optString6, jSONObject2.toString(), CJPayHostInfo.toJson(cJPayHostInfo), new ICJPayServiceRetCallBack(this, iCJPayXBridgeCallback2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.2
                final /* synthetic */ CJPayXBridge this$0;
                final /* synthetic */ ICJPayXBridgeCallback val$callback;

                {
                    ICJPayXBridgeCallback iCJPayXBridgeCallback3 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback2, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$callback = iCJPayXBridgeCallback3;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack
                public void onResult(String str, byte[] bArr) {
                    try {
                        JSONObject jSONObject3 = new JSONObject(str);
                        String optString7 = jSONObject3.optString("type");
                        String optString8 = jSONObject3.optString("result");
                        String optString9 = jSONObject3.optString("cropped_img");
                        HashMap hashMap = new HashMap();
                        if ("0".equals(optString7)) {
                            hashMap.put("code", 0);
                            hashMap.put("data", optString8);
                            hashMap.put("cropped_img", optString9);
                            this.val$callback.success(hashMap);
                        } else if ("1".equals(optString7)) {
                            hashMap.put("code", 1);
                            this.val$callback.success(hashMap);
                        } else if ("2".equals(optString7)) {
                            hashMap.put("code", 2);
                            this.val$callback.success(hashMap);
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @CJPayXBridgeMethod("ttcjpay.openAppByScheme")
    public void openAppBySchema(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            String optString = jSONObject.optString("app_scheme");
            Intent intent = new Intent();
            intent.setData(Uri.parse(optString));
            intent.setAction("android.intent.action.VIEW");
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
        } catch (Exception unused) {
        }
    }

    @CJPayXBridgeMethod("ttcjpay.closeCallback")
    public void executeCloseAndCallback(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            String optString = jSONObject.optString(NotificationCompat.CATEGORY_SERVICE, "");
            String optString2 = jSONObject.optString("code", "");
            String optString3 = jSONObject.optString("data", "");
            String optString4 = jSONObject.optString("amount", "");
            String optString5 = jSONObject.optString("success_desc", "");
            String optString6 = jSONObject.optString("fail_desc", "");
            String optString7 = jSONObject.optString("callback_id", "");
            String optString8 = jSONObject.optString("ext", "");
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                new CJJSBModule((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), new CJJSBModuleView() { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.3
                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void closeWebView(int i) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void closeWebviews(List<String> list) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void disableHistory() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void executeBackBlock(String str, String str2, int i, String str3, String str4, String str5) {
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
                    public Intent getViewOpenIntent(CJWebviewInfoBean cJWebviewInfoBean, CJPayHostInfo cJPayHostInfo) {
                        return null;
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void hideLoadingView() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public boolean isSupportScheme(String str) {
                        return false;
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void loginFailure(d dVar) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void onExecuteCloseCallback(String str) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void openPageByscheme(CJWebviewInfoBean cJWebviewInfoBean) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void sendPageStatus(int i, String str, String str2) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void setBlockNativeBack() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void showLoadingView() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void upateSwitchDragback(int i) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void updateWebViewVisibility() {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public void updateWebviewInfo(String str) {
                    }

                    @Override // com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView
                    public Map<String, String> updateWebviewTitle(String str, String str2) {
                        return null;
                    }
                }).executeCloseAndCallback(optString, optString2, optString3, optString4, optString5, optString6, optString7, optString8);
            }
        } catch (Exception unused) {
        }
    }

    @CJPayXBridgeMethod("ttcjpay.facepp")
    public void checkFaceByFacePP(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        this.callbackMap.put("ttcjpay.facepp", iCJPayXBridgeCallback2);
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString("url");
        String optString2 = jSONObject.optString("returnUrl");
        if (iCJPayH5Service != null && !TextUtils.isEmpty(optString)) {
            EventManager.INSTANCE.register(this);
            HashMap hashMap = new HashMap();
            hashMap.put("return_url", optString2);
            hashMap.put("clientSource", String.valueOf(1003));
            iCJPayH5Service.startH5(new H5ParamBuilder().setContext(context2).setUrl(optString).setTitle(context2.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_face_check, "string", "cj_pay_face_check"))).setDisableH5History(true).setEnterFrom(CJPayFinishH5ActivityEvent.ENTER_FROM_FACE_PLUS_CHECK_BULLET).setExtendParams(hashMap));
            return;
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("errorMsg", "loadUrl is null");
        iCJPayXBridgeCallback2.fail(hashMap2);
    }

    @CJPayXBridgeMethod("ttcjpay.faceVerification")
    public void checkFaceByAILab(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("scene", jSONObject.optString("scene"));
        hashMap.put("ticket", jSONObject.optString("ticket"));
        hashMap.put("mode", jSONObject.optString("mode"));
        hashMap.put("cert_app_id", jSONObject.optString("cert_app_id"));
        CJPayCallBackCenter.getInstance().doFaceLive((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), hashMap, new TTCJPayDoFaceLive.TTCJPayFaceLiveCallback(this, iCJPayXBridgeCallback2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.4
            final /* synthetic */ CJPayXBridge this$0;
            final /* synthetic */ ICJPayXBridgeCallback val$callback;

            {
                ICJPayXBridgeCallback iCJPayXBridgeCallback3 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback2, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$callback = iCJPayXBridgeCallback3;
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.TTCJPayFaceLiveCallback
            public void onResult(JSONObject jSONObject2) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    int optInt = jSONObject2.optInt("errorCode");
                    String optString = jSONObject2.optString("errorMsg");
                    jSONObject3.put("code", optInt);
                    jSONObject3.put("errMsg", optString);
                    jSONObject3.put("ticket", jSONObject2.optString("ticket"));
                    jSONObject3.put("faceData", jSONObject2.has("jsonData") ? jSONObject2.optJSONObject("jsonData").optString("sdk_data") : "");
                } catch (Exception unused) {
                }
                HashMap hashMap2 = new HashMap();
                hashMap2.put("data", jSONObject3);
                this.val$callback.success(hashMap2);
            }
        });
    }

    @CJPayXBridgeMethod("ttcjpay.ttpay")
    public void ttpay(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString("sdk_info");
        int optInt = jSONObject.optInt(NotificationCompat.CATEGORY_SERVICE, -1);
        String optString2 = jSONObject.optString("sub_way", "");
        String optString3 = jSONObject.optString("ext", "{}");
        String optString4 = jSONObject.optString("referer", "");
        String optString5 = jSONObject.optString("did");
        String optString6 = jSONObject.optString("aid");
        HashMap<String, String> convertJsonToMap = CJPayXBridgeUtils.convertJsonToMap(jSONObject.optJSONObject("riskInfoParams"));
        HashMap hashMap = new HashMap();
        if (CJPayCallBackCenter.getInstance().getGeneralPay() != null) {
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            cJPayHostInfo.setContext(context2);
            cJPayHostInfo.setRiskInfoParams(convertJsonToMap);
            CJPayHostInfo.did = optString5;
            CJPayHostInfo.aid = optString6;
            CJPayCallBackCenter.getInstance().getGeneralPay().pay((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), optString, optInt, optString2, optString4, optString3, IGeneralPay.FromH5, CJPayHostInfo.copy(cJPayHostInfo), new IGeneralPay.IGeneralPayCallback(this, hashMap, iCJPayXBridgeCallback2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.5
                final /* synthetic */ CJPayXBridge this$0;
                final /* synthetic */ ICJPayXBridgeCallback val$callback;
                final /* synthetic */ HashMap val$ret;

                {
                    ICJPayXBridgeCallback iCJPayXBridgeCallback3 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback2, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$callback = iCJPayXBridgeCallback3;
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay.IGeneralPayCallback
                public void onResult(int i, String str) {
                    try {
                        this.val$ret.put("code", Integer.valueOf(i));
                        this.val$ret.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        this.val$callback.success(this.val$ret);
                    } catch (Exception unused) {
                        this.val$callback.fail(this.val$ret);
                    }
                    CJPayCallBackCenter.getInstance().releaseAll();
                }
            });
            return;
        }
        iCJPayXBridgeCallback2.fail(hashMap);
    }

    @CJPayXBridgeMethod("ttcjpay.bioPaymentShowState")
    public void bioShowState(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString(CJOuterPayManager.KEY_APP_ID);
        String optString2 = jSONObject.optString("merchantId");
        String optString3 = jSONObject.optString("did");
        String optString4 = jSONObject.optString("uid");
        String optString5 = jSONObject.optString("aid");
        jSONObject.optString("timestamp");
        jSONObject.optString("signType");
        jSONObject.optString("sign");
        HashMap<String, String> convertJsonToMap = CJPayXBridgeUtils.convertJsonToMap(jSONObject.optJSONObject("riskInfoParams"));
        HashMap hashMap = new HashMap();
        ICJPayFingerprintService iCJPayFingerprintService = (ICJPayFingerprintService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFingerprintService.class), ICJPayFingerprintService.class, "com.byted.broadcast.lite");
        if (iCJPayFingerprintService != null) {
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            cJPayHostInfo.merchantId = optString2;
            cJPayHostInfo.appId = optString;
            cJPayHostInfo.setRiskInfoParams(convertJsonToMap);
            if (!TextUtils.isEmpty(optString4)) {
                CJPayHostInfo.uid = optString4;
            }
            if (!TextUtils.isEmpty(optString3)) {
                CJPayHostInfo.did = optString3;
            }
            if (!TextUtils.isEmpty(optString5)) {
                CJPayHostInfo.aid = optString5;
            }
            iCJPayFingerprintService.queryFingerprintState(context2, optString4, new ICJPayFingerprintStateCallback(this, hashMap, iCJPayXBridgeCallback2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.6
                final /* synthetic */ CJPayXBridge this$0;
                final /* synthetic */ ICJPayXBridgeCallback val$callback;
                final /* synthetic */ HashMap val$ret;

                {
                    ICJPayXBridgeCallback iCJPayXBridgeCallback3 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback2, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$callback = iCJPayXBridgeCallback3;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayFingerprintStateCallback
                public void onGetState(boolean z) {
                    String str = "1";
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("show", "1");
                        if (!z) {
                            str = "0";
                        }
                        jSONObject2.put("open", str);
                        jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "");
                        jSONObject2.put("bioType", "2");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    this.val$ret.put("data", jSONObject2);
                    this.val$callback.success(this.val$ret);
                }
            }, CJPayHostInfo.toJson(cJPayHostInfo));
            return;
        }
        iCJPayXBridgeCallback2.fail(hashMap);
    }

    @CJPayXBridgeMethod("ttcjpay.switchBioPaymentState")
    public void bioSwitchState(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString(CJOuterPayManager.KEY_APP_ID);
        String optString2 = jSONObject.optString("merchantId");
        String optString3 = jSONObject.optString("did");
        String optString4 = jSONObject.optString("uid");
        String optString5 = jSONObject.optString("open");
        jSONObject.optString("signType");
        jSONObject.optString("sign");
        jSONObject.optString("timestamp");
        HashMap<String, String> convertJsonToMap = CJPayXBridgeUtils.convertJsonToMap(jSONObject.optJSONObject("riskInfoParams"));
        HashMap hashMap = new HashMap();
        ICJPayFingerprintService iCJPayFingerprintService = (ICJPayFingerprintService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFingerprintService.class), ICJPayFingerprintService.class, "com.byted.broadcast.lite");
        if (iCJPayFingerprintService != null) {
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            cJPayHostInfo.merchantId = optString2;
            cJPayHostInfo.appId = optString;
            cJPayHostInfo.setRiskInfoParams(convertJsonToMap);
            if (!TextUtils.isEmpty(optString4)) {
                CJPayHostInfo.uid = optString4;
            }
            if (!TextUtils.isEmpty(optString3)) {
                CJPayHostInfo.did = optString3;
            }
            ICJPayFingerprintSwitchCallback iCJPayFingerprintSwitchCallback = new ICJPayFingerprintSwitchCallback(this, context2, hashMap, iCJPayXBridgeCallback2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.7
                final /* synthetic */ CJPayXBridge this$0;
                final /* synthetic */ ICJPayXBridgeCallback val$callback;
                final /* synthetic */ Context val$context;
                final /* synthetic */ HashMap val$ret;

                {
                    Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                    ICJPayXBridgeCallback iCJPayXBridgeCallback3 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback2, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$context = ZeusTransformUtils.wrapperContext(context3, "com.byted.broadcast.lite");
                    this.val$ret = hashMap;
                    this.val$callback = iCJPayXBridgeCallback3;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayFingerprintSwitchCallback
                public void onResult(boolean z, boolean z2, String str, int i) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("code", z ? "0" : "1");
                        jSONObject2.put("bioPaymentState", z2 ? "1" : "0");
                        jSONObject2.put("style", i);
                        if (z) {
                            if (z2) {
                                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, this.val$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_enable_succeeded_tips, "string", "cj_pay_fingerprint_enable_succeeded_tips")));
                            } else {
                                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, this.val$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_disable_succeeded, "string", "cj_pay_fingerprint_disable_succeeded")));
                            }
                        } else if (!TextUtils.isEmpty(str)) {
                            jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, str);
                        } else if (!z2) {
                            jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, this.val$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_enable_failed, "string", "cj_pay_fingerprint_enable_failed")));
                        } else {
                            jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, this.val$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_disable_failed, "string", "cj_pay_fingerprint_disable_failed")));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    this.val$ret.put("data", jSONObject2);
                    this.val$callback.success(this.val$ret);
                }
            };
            if ("1".equals(optString5)) {
                iCJPayFingerprintService.openFingerprint(context2, optString4, iCJPayFingerprintSwitchCallback, CJPayHostInfo.toJson(cJPayHostInfo));
                return;
            } else {
                iCJPayFingerprintService.closeFingerprint(context2, optString4, iCJPayFingerprintSwitchCallback);
                return;
            }
        }
        iCJPayXBridgeCallback2.fail(hashMap);
    }

    @CJPayXBridgeMethod("ttcjpay.authAlipay")
    public void authAlipay(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString("infoStr");
        HashMap hashMap = new HashMap();
        if (CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class) != null && !TextUtils.isEmpty(optString)) {
            ((ICJPayAlipayAuthService) ZeusTransformUtils.preCheckCast((ICJPayAlipayAuthService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAlipayAuthService.class, "com.byted.broadcast.lite"), ICJPayAlipayAuthService.class, "com.byted.broadcast.lite")).authAlipay((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), optString, true, new TTCJPayAlipayAuthCallback(this, hashMap, iCJPayXBridgeCallback2) { // from class: com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge.8
                final /* synthetic */ CJPayXBridge this$0;
                final /* synthetic */ ICJPayXBridgeCallback val$callback;
                final /* synthetic */ HashMap val$ret;

                {
                    ICJPayXBridgeCallback iCJPayXBridgeCallback3 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback2, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$callback = iCJPayXBridgeCallback3;
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback
                public void onAuthResult(Map<String, String> map) {
                    Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        Iterator it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                            jSONObject2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                        }
                        this.val$ret.put("data", jSONObject2);
                        this.val$callback.success(this.val$ret);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        this.val$callback.fail(this.val$ret);
                    }
                }
            });
        } else {
            iCJPayXBridgeCallback2.fail(hashMap);
        }
    }

    @CJPayXBridgeMethod("ttcjpay.deviceInfo")
    public void deviceInfo(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString("did");
        String optString2 = jSONObject.optString("aid");
        HashMap hashMap = new HashMap();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("device_id", optString);
            jSONObject2.put("device_platform", "android");
            jSONObject2.put("device_type", Build.MODEL);
            jSONObject2.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject2.put("os_version", Build.VERSION.RELEASE);
            jSONObject2.put("ac", CJPayBasicUtils.getNetworkState(CJPayHostInfo.applicationContext));
            jSONObject2.put("brand", Build.MANUFACTURER);
            jSONObject2.put("resolution", CJPayBasicUtils.getScreenHeight(context2) + "*" + CJPayBasicUtils.getScreenWidth(context2));
            jSONObject2.put("platform", UserInfo.PWD_NOT_CHECK_PWD);
            jSONObject2.put("app_name", CJPayBasicUtils.getAppName(context2));
            jSONObject2.put("aid", optString2);
            jSONObject2.put("version_name", CJPayBasicUtils.getAppVersionName(context2));
            jSONObject2.put("version_code", String.valueOf(CJPayBasicUtils.getAppVersionCode(context2)));
            jSONObject2.put("sdk_version", CJPayBasicUtils.getRealVersion());
            jSONObject2.put("host", CJPayParamsUtils.getHostDomainInfo());
            hashMap.put("data", jSONObject2);
            iCJPayXBridgeCallback2.success(hashMap);
        } catch (JSONException e) {
            e.printStackTrace();
            iCJPayXBridgeCallback2.fail(hashMap);
        }
    }

    @CJPayXBridgeMethod("ttcjpay.goSettings")
    public void goSettings(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ZeusTransformUtils.startActivity(context2, new Intent("android.settings.SETTINGS"), "com.byted.broadcast.lite");
    }

    @CJPayXBridgeMethod("ttcjpay.abTest")
    public void getABTest(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Object obj;
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        String optString = jSONObject.optString("ab_setting_key");
        HashMap hashMap = new HashMap();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Map<String, Object> aLLExperimentWithoutExposure = CJPayABExperimentKeys.INSTANCE.getALLExperimentWithoutExposure();
            if (aLLExperimentWithoutExposure != null && aLLExperimentWithoutExposure.size() > 0 && !TextUtils.isEmpty(optString) && (obj = aLLExperimentWithoutExposure.get(optString)) != null) {
                CJPayABExperimentUtils.exposureWithKey(optString);
                jSONObject2.put("ab_setting_value", obj);
            }
            hashMap.put("data", jSONObject2);
            iCJPayXBridgeCallback2.success(hashMap);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @CJPayXBridgeMethod("ttcjpay.sendDeviceInfo")
    public void sendDeviceInfo(Context context, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        CJPayMSSDKManager.report(jSONObject.optString("scene"));
    }
}
