package com.android.ttcjpaysdk.base.h5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.h5.scheme.CJPayH5Scheme;
import com.android.ttcjpaysdk.base.h5.utils.CallbackUtils;
import com.android.ttcjpaysdk.base.h5.xbridge.annotation.CJPayXBridgeMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.CJPayXBridge;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayABTestMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayAuthAliPayMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayBioShowStateMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayBioSwitchStateMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayCheckAppInstallMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayCloseCallbackMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayDeviceInfoMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayEncryptMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayFacePPMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayFaceVerificationMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayGoSettingsMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayOCRMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayOpenSchemaMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPaySendDeviceInfoMethod;
import com.android.ttcjpaysdk.base.h5.xbridge.bridge.XPayTTPayMethod;
import com.android.ttcjpaysdk.base.log.CJLogger;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.annotation.CJPayModuleEntryReport;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.service.bean.H5SchemeParamBuilder;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNamePasswordCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.bytedance.ies.xbridge.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayH5Provider implements ICJPayH5Service {
    @Override // com.android.ttcjpaysdk.base.service.ICJPayService
    public String getPackageName() {
        return "com.android.ttcjpaysdk.base.h5";
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    @CJPayModuleEntryReport
    public void startH5(H5ParamBuilder h5ParamBuilder) {
        Intent intent = CJPayH5Activity.getIntent(h5ParamBuilder);
        if (intent == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        handleContextNotActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), intent);
        ZeusTransformUtils.startActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), intent, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            CJPayActivityUtils.executeActivityAddOrRemoveAnimation((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    @CJPayModuleEntryReport
    public void startH5CashDesk(H5ParamBuilder h5ParamBuilder) {
        if (h5ParamBuilder == null) {
            return;
        }
        CJPayHostInfo bean = CJPayHostInfo.toBean(h5ParamBuilder.getHostInfo());
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        String url = h5ParamBuilder.getUrl();
        int screenType = h5ParamBuilder.getScreenType();
        if (context != null && bean != null && bean.getRiskInfoParams() != null) {
            if (CJPayBasicUtils.isNetworkAvailable(CJPayHostInfo.applicationContext)) {
                if (TextUtils.isEmpty(url)) {
                    url = CJPayParamsUtils.getIntegratedServerDomain() + "/cashdesk_offline";
                }
                String appendPreloadParamsToH5PayUrl = appendPreloadParamsToH5PayUrl(url, h5ParamBuilder.getOrderInfo(), h5ParamBuilder.getChannelInfo(), h5ParamBuilder.getRiskInfo(), screenType);
                if (!TextUtils.isEmpty(h5ParamBuilder.getCashdeskScene())) {
                    appendPreloadParamsToH5PayUrl = appendPreloadParamsToH5PayUrl + "&cashdesk_scene=" + h5ParamBuilder.getCashdeskScene();
                }
                h5ParamBuilder.setUrl(appendPreloadParamsToH5PayUrl).setNeedTransparentActivity(true).setHideWebView(false).setShowTitleBar(false).setFromDouPlus(true);
                Intent intent = CJPayH5Activity.getIntent(h5ParamBuilder);
                handleContextNotActivity(context, intent);
                ZeusTransformUtils.startActivity(context, intent, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(context, Activity.class)) {
                    if (screenType != 0) {
                        if (screenType == 1) {
                            CJPayActivityUtils.executeActivityAddOrRemoveAnimation((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
                            return;
                        } else if (screenType != 2) {
                            return;
                        }
                    }
                    CJPayActivityUtils.executeActivityFadeInOrOutAnimation((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            CJPayCallBackCenter.getInstance().setResultCode(109).notifyPayResult();
            return;
        }
        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    @CJPayModuleEntryReport
    public void startH5ModalView(H5ParamBuilder h5ParamBuilder) {
        if (h5ParamBuilder == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || !CJPayBasicUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return;
        }
        h5ParamBuilder.setUrl(appendParamsForModalWV(h5ParamBuilder.getUrl(), h5ParamBuilder.getScreenType())).setNeedTransparentActivity(true).setScreenType(h5ParamBuilder.getScreenType()).setReferer(null).setHideWebView(false).setNavigationBarColor("").setFromDouPlus(false).setShowLoading(h5ParamBuilder.isShowLoading()).setHostInfo(h5ParamBuilder.getHostInfo());
        Intent intent = CJPayH5Activity.getIntent(h5ParamBuilder);
        handleContextNotActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), intent);
        ZeusTransformUtils.startActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), intent, "com.byted.broadcast.lite");
        if (h5ParamBuilder.isEnableAnim() && ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            int screenType = h5ParamBuilder.getScreenType();
            if (screenType != 0) {
                if (screenType == 1) {
                    CJPayActivityUtils.executeActivityAddOrRemoveAnimation((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
                    return;
                } else if (screenType != 2) {
                    return;
                }
            }
            CJPayActivityUtils.executeActivityFadeInOrOutAnimation((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5ParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    @CJPayModuleEntryReport
    public void startH5ByScheme(H5SchemeParamBuilder h5SchemeParamBuilder) {
        try {
            new CJPayH5Scheme.Builder().setContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(h5SchemeParamBuilder.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).setSchemeUri(h5SchemeParamBuilder.getUrl()).setHostInfo(h5SchemeParamBuilder.getHostInfo()).setFromBanner(h5SchemeParamBuilder.isFromBanner()).setSchemeParams(h5SchemeParamBuilder.getExtendParams()).setCallbackId(h5SchemeParamBuilder.getCallbackId()).create().openH5ByScheme();
        } catch (Exception unused) {
        }
    }

    private void handleContextNotActivity(Context context, Intent intent) {
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            return;
        }
        intent.setFlags(268435456);
    }

    private String appendPreloadParamsToH5PayUrl(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        StringBuilder appendCommonParamsToUrl = appendCommonParamsToUrl(str, i);
        if (jSONObject != null) {
            appendCommonParamsToUrl.append("&order_info=");
            appendCommonParamsToUrl.append(CJPayBasicUtils.getSafeUrlBase64(Base64.encodeToString(jSONObject.toString().getBytes(), 2)));
        }
        if (jSONObject2 != null) {
            appendCommonParamsToUrl.append("&channel_info=");
            appendCommonParamsToUrl.append(CJPayBasicUtils.getSafeUrlBase64(Base64.encodeToString(jSONObject2.toString().getBytes(), 2)));
        }
        if (jSONObject3 != null) {
            appendCommonParamsToUrl.append("&risk_info=");
            appendCommonParamsToUrl.append(CJPayBasicUtils.getSafeUrlBase64(Base64.encodeToString(jSONObject3.toString().getBytes(), 2)));
        }
        return appendCommonParamsToUrl.toString();
    }

    private StringBuilder appendCommonParamsToUrl(String str, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(!str.contains("?") ? "?fullpage=" : "&fullpage=");
        sb.append(i);
        sb.append("&device_info=");
        sb.append(getStatusHeightWithJson(i));
        return sb;
    }

    private String getStatusHeightWithJson(int i) {
        try {
            Context context = CJPayHostInfo.applicationContext;
            if (context == null) {
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("statusbar_height", (int) (CJPayImmersedStatusBarUtils.getStatusBarHeight(context) / ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDisplayMetrics().density));
            return CJPayBasicUtils.getSafeUrlBase64(Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private String appendParamsForModalWV(String str, int i) {
        StringBuilder sb = new StringBuilder(str);
        if (!TextUtils.isEmpty(str)) {
            Set<String> queryParameterNames = Uri.parse(str).getQueryParameterNames();
            if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                if (!queryParameterNames.contains("fullpage")) {
                    sb.append(!str.contains("?") ? "?fullpage=" : "&fullpage=");
                    sb.append(i);
                }
                if (!queryParameterNames.contains("device_info")) {
                    sb.append("&device_info=");
                    sb.append(getStatusHeightWithJson(i));
                }
            } else {
                sb = appendCommonParamsToUrl(str, i);
            }
        }
        return sb.toString();
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    @CJPayModuleEntryReport
    public void openH5ForWXPay(Activity activity, JSONObject jSONObject, JSONObject jSONObject2) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("mweb_url");
        if (TextUtils.isEmpty(optString)) {
            optString = jSONObject.optString("url");
        }
        startH5(new H5ParamBuilder().setContext(activity2).setUrl(optString + "&redirect_url=" + URLEncoder.encode("https://tp-pay.snssdk.com/ttcjpay/wxh5pay/result")).setNeedTransparentActivity(true).setScreenType(0).setReferer("https://tp-pay.snssdk.com").setHideWebView(true).setNavigationBarColor("").setFromDouPlus(true).setHostInfo(jSONObject2));
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    public void openH5SetPassword(Activity activity, String str, String str2, String str3, TTCJPayRealNamePasswordCallback tTCJPayRealNamePasswordCallback, JSONObject jSONObject) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        TTCJPayRealNamePasswordCallback tTCJPayRealNamePasswordCallback2 = (TTCJPayRealNamePasswordCallback) ZeusTransformUtils.wrapperContextForParams(tTCJPayRealNamePasswordCallback, TTCJPayRealNamePasswordCallback.class, "com.byted.broadcast.lite");
        if (activity2 == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        CallbackUtils.setRealNamePasswordCallback(tTCJPayRealNamePasswordCallback2);
        startH5(new H5ParamBuilder().setContext(activity2).setUrl(appendParamsToH5SetPassword(CJPayParamsUtils.getIntegratedServerDomain() + "/usercenter/setpass", str, str2, str3)).setNeedTransparentActivity(true).setScreenType(1).setReferer(null).setHideWebView(false).setShowTitleBar(false).setNavigationBarColor("").setModalViewBgcolor("").setFromDouPlus(true).setShowLoading(true).setHostInfo(jSONObject));
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    public void handleXBridgeMethod(Context context, String str, JSONObject jSONObject, ICJPayXBridgeCallback iCJPayXBridgeCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(iCJPayXBridgeCallback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("methodname is ");
        sb.append(str);
        sb.append("callback is ");
        sb.append(iCJPayXBridgeCallback2 == null);
        CJLogger.i("xbridge", sb.toString());
        if (context2 == null || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        try {
            CJPayXBridge cJPayXBridge = new CJPayXBridge();
            for (Method method : cJPayXBridge.getClass().getDeclaredMethods()) {
                CJPayXBridgeMethod cJPayXBridgeMethod = (CJPayXBridgeMethod) ZeusTransformUtils.preCheckCast(method.getAnnotation(CJPayXBridgeMethod.class), CJPayXBridgeMethod.class, "com.byted.broadcast.lite");
                if (cJPayXBridgeMethod != null) {
                    String value = cJPayXBridgeMethod.value();
                    CJLogger.i("xbridge", "cj cjPayXBridgeMethod annotation is " + value);
                    if (str.equals(value)) {
                        CJLogger.i("xbridge", "invoke caijing xbridge method " + value);
                        method.invoke(cJPayXBridge, context2, jSONObject, iCJPayXBridgeCallback2);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            CJLogger.i("xbridge", "invoke exception is " + e.getMessage());
        }
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    public void registerXBridgeMethods() {
        try {
            b.a.a(XPayAuthAliPayMethod.class);
            b.a.a(XPayBioShowStateMethod.class);
            b.a.a(XPayBioSwitchStateMethod.class);
            b.a.a(XPayEncryptMethod.class);
            b.a.a(XPayOCRMethod.class);
            b.a.a(XPayOpenSchemaMethod.class);
            b.a.a(XPayFacePPMethod.class);
            b.a.a(XPayFaceVerificationMethod.class);
            b.a.a(XPayTTPayMethod.class);
            b.a.a(XPayCheckAppInstallMethod.class);
            b.a.a(XPayDeviceInfoMethod.class);
            b.a.a(XPayCloseCallbackMethod.class);
            b.a.a(XPayGoSettingsMethod.class);
            b.a.a(XPayABTestMethod.class);
            b.a.a(XPaySendDeviceInfoMethod.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    public Map<String, Class> getXBridgeMethods() {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put("ttcjpay.authAlipay", XPayAuthAliPayMethod.class);
            hashMap.put("ttcjpay.bioPaymentShowState", XPayBioShowStateMethod.class);
            hashMap.put("ttcjpay.switchBioPaymentState", XPayBioSwitchStateMethod.class);
            hashMap.put("ttcjpay.encrypt", XPayEncryptMethod.class);
            hashMap.put("ttcjpay.ocr", XPayOCRMethod.class);
            hashMap.put("ttcjpay.openAppByScheme", XPayOpenSchemaMethod.class);
            hashMap.put("ttcjpay.facepp", XPayFacePPMethod.class);
            hashMap.put("ttcjpay.faceVerification", XPayFaceVerificationMethod.class);
            hashMap.put("ttcjpay.ttpay", XPayTTPayMethod.class);
            hashMap.put("ttcjpay.isAppInstalled", XPayCheckAppInstallMethod.class);
            hashMap.put("ttcjpay.deviceInfo", XPayDeviceInfoMethod.class);
            hashMap.put("ttcjpay.closeCallback", XPayCloseCallbackMethod.class);
            hashMap.put("ttcjpay.goSettings", XPayGoSettingsMethod.class);
            hashMap.put("ttcjpay.abTest", XPayABTestMethod.class);
            hashMap.put("ttcjpay.sendDeviceInfo", XPaySendDeviceInfoMethod.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return hashMap;
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    public void handleCloseCallback(Context context, JSONObject jSONObject) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CJLogger.i("rifleBridge", "handleCloseCallback");
        new CJPayXBridge().executeCloseAndCallback(context2, jSONObject, null);
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    public boolean isWhiteUrl(String str) {
        return CJPayJsDomainUtils.isWhiteUrl(str);
    }

    private String appendParamsToH5SetPassword(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append("?app_id=");
        sb.append(str3);
        sb.append("&merchant_id=");
        sb.append(str2);
        sb.append("&service=43");
        sb.append("&device_info=");
        sb.append(getStatusHeightWithJson(1));
        try {
            sb.append("&channel_order_info=");
            sb.append(CJPayBasicUtils.getSafeUrlBase64(Base64.encodeToString(new JSONObject(str4).toString().getBytes(), 2)));
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return sb.toString();
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayH5Service
    @CJPayModuleEntryReport
    public void openH5ForWxIndependentSign(Activity activity, String str, String str2, JSONObject jSONObject) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (activity2 == null || TextUtils.isEmpty(str)) {
            return;
        }
        H5ParamBuilder hostInfo = new H5ParamBuilder().setContext(activity2).setUrl(str).setNeedTransparentActivity(true).setScreenType(0).setHideWebView(true).setNavigationBarColor("").setFromWxIndependentSign(true).setHostInfo(jSONObject);
        if (!TextUtils.isEmpty(str2)) {
            if (!str2.startsWith("http:") && !str2.startsWith("https:")) {
                str2 = "https://" + str2;
            }
            hostInfo.setReferer(str2);
        }
        startH5(hostInfo);
    }
}
