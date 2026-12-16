package com.bytedance.sdk.bridge;

import com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.sdk.bridge.annotation.BridgePrivilege;
import com.bytedance.sdk.bridge.annotation.BridgeSyncType;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BridgeIndex_base_h5 implements k {
    private static Map<Class<?>, m> sSubscriberInfoMap = new HashMap();
    private static Map<String, Class<?>> sClassNameMap = new HashMap();

    public void putSubscriberInfoMap(Class<?> cls) {
        if (cls.equals(CJJSBModule.class)) {
            try {
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("deviceInfo", IBridgeContext.class), "ttcjpay.deviceInfo", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("closeWebView", String.class), "ttcjpay.closeWebview", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "id", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("disallowCapture", Integer.TYPE), "ttcjpay.disallowCapture", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, Integer.TYPE, "disallow", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openModalView", String.class, Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE), "ttcjpay.CJModalView", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "url", "", false), new g(0, Integer.TYPE, "enable_animation", 0, false), new g(0, Integer.TYPE, "fullpage", 0, false), new g(0, String.class, "background_color", "", false), new g(0, Integer.TYPE, "show_loading", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openH5", String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, Integer.TYPE), "ttcjpay.goH5", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, AppConstants.BUNDLE_TITLE, "", false), new g(0, String.class, "url", "", false), new g(0, String.class, AppConstants.BUNDLE_HIDE_STATUS_BAR, "", false), new g(0, String.class, "background_color", "", false), new g(0, String.class, "status_bar_text_style", "", false), new g(0, String.class, "back_button_color", "", false), new g(0, String.class, "back_button_icon", "", false), new g(0, String.class, "title_text_color", "", false), new g(0, String.class, "title_bar_bg_color", "", false), new g(0, String.class, "hide_title_bar", "", false), new g(0, String.class, "canvas_mode", "", false), new g(0, Integer.TYPE, "show_loading", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setWebViewInfo", String.class), "ttcjpay.setWebviewInfo", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "id", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("switchDragBack", Integer.TYPE), "ttcjpay.disableDragBack", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, Integer.TYPE, "disable", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("gotoCJUIComponent", String.class, String.class, String.class, String.class, String.class), "ttcjpay.CJUIComponent", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "id", "", false), new g(0, String.class, "merchant_id", "", false), new g(0, String.class, "app_id", "", false), new g(0, String.class, Api.KEY_UID, "", false), new g(0, String.class, "mid", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeBackBlock", String.class, String.class, Integer.TYPE, String.class, String.class, String.class), "ttcjpay.backBlock", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, AppConstants.BUNDLE_TITLE, "", false), new g(0, String.class, "context", "", false), new g(0, Integer.TYPE, "policy", 0, false), new g(0, String.class, "confirm", "", false), new g(0, String.class, "cancel", "", false), new g(0, String.class, "enable_animation", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("notifyWebViewVisibility", new Class[0]), "ttcjpay.setVisible", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[0]);
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeCloseAndCallback", String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.closeCallback", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "service", "", false), new g(0, String.class, "code", "", false), new g(0, String.class, "data", "", false), new g(0, String.class, "amount", "", false), new g(0, String.class, "success_desc", "", false), new g(0, String.class, "fail_desc", "", false), new g(0, String.class, "callback_id", "", false), new g(0, String.class, "ext", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executePay", IBridgeContext.class, String.class), "ttcjpay.pay", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "data", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goMerchant", String.class, String.class, String.class, String.class, String.class), "ttcjpay.goMerchant", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "service", "", false), new g(0, String.class, "data", "", false), new g(0, String.class, "response", "", false), new g(0, String.class, "sign", "", false), new g(0, String.class, "sign_type", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("showLoading", new Class[0]), "ttcjpay.showLoading", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[0]);
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("hideLoading", new Class[0]), "ttcjpay.hideLoading", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[0]);
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openPage", String.class, String.class), "ttcjpay.openPage", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "goto_type", "", false), new g(0, String.class, "url", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getAppIsInstalled", IBridgeContext.class, String.class), "ttcjpay.isAppInstalled", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, AppConstants.KEY_OPEN_URL, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("checkAppInstalled", IBridgeContext.class, String.class), "ttcjpay.checkAppInstalled", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, AppConstants.KEY_OPEN_URL, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("openAppByScheme", IBridgeContext.class, String.class), "ttcjpay.openAppByScheme", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "app_scheme", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setDisableHistory", new Class[0]), "ttcjpay.disableHistory", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[0]);
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeSendNotification", String.class, String.class), "ttcjpay.sendNotification", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "data", "", false), new g(0, String.class, "type", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("closeCurrentActivity", Integer.TYPE), "ttcjpay.close", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, Integer.TYPE, "disable_animation", 0, false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendLog", String.class, String.class), "ttcjpay.sendLog", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, Api.KEY_V1, "", false), new g(0, String.class, Api.COL_PARAM, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getABTest", IBridgeContext.class, String.class), "ttcjpay.abTest", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "ab_setting_key", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("request", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.request", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "url", "", false), new g(0, String.class, "method", "", false), new g(0, String.class, "dataType", "", false), new g(0, String.class, Api.COL_PARAM, "", false), new g(0, String.class, Api.KEY_HEADER, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("callHostApp", IBridgeContext.class, String.class, String.class), "ttcjpay.callHostApp", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "method", "", false), new g(0, String.class, "data", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("notifyOrderResult", String.class, String.class, String.class, String.class, String.class), "ttcjpay.notifyOrderResult", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "service", "", false), new g(0, String.class, "data", "", false), new g(0, String.class, "response", "", false), new g(0, String.class, "sign", "", false), new g(0, String.class, "sign_type", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeEncrypt", IBridgeContext.class, String.class, String.class), "ttcjpay.encrypt", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "data", "", false), new g(0, String.class, "public_key", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("executeDecrypt", IBridgeContext.class, String.class), "ttcjpay.decrypt", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "data", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("loginFailure", IBridgeContext.class), "ttcjpay.login", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goSettings", new Class[0]), "ttcjpay.goSettings", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[0]);
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("payInfo", IBridgeContext.class), "ttcjpay.payInfo", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("updatePayTypeInfo", String.class, String.class, String.class, String.class), "ttcjpay.updatePayTypeInfo", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(0, String.class, "default_pay_channel", "", false), new g(0, String.class, "pay_channels", "", false), new g(0, String.class, "app_id", "", false), new g(0, String.class, "merchant_id", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("requestWXH5Payment", IBridgeContext.class, String.class, String.class), "ttcjpay.requestWXH5Payment", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "url", "", false), new g(0, String.class, AppConstants.BUNDLE_REFERER, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("supportFile", IBridgeContext.class), "ttcjpay.supportFile", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("setWebViewText", IBridgeContext.class, String.class, String.class), "ttcjpay.setTitle", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, AppConstants.BUNDLE_TITLE, "", false), new g(0, String.class, "subTitle", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("authAlipay", IBridgeContext.class, String.class), "ttcjpay.authAlipay", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "infoStr", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("showToast", IBridgeContext.class, String.class), "ttcjpay.showToast", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "message", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goRecharge", IBridgeContext.class, String.class), "ttcjpay.goRecharge", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, Api.COL_PARAM, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goWithdraw", IBridgeContext.class, String.class), "ttcjpay.goWithdraw", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, Api.COL_PARAM, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("goMyBankCard", IBridgeContext.class, String.class), "ttcjpay.goMyBankCard", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, Api.COL_PARAM, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("switchBioPaymentState", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.switchBioPaymentState", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "appId", "", false), new g(0, String.class, "signType", "", false), new g(0, String.class, "sign", "", false), new g(0, String.class, Api.KEY_UID, "", false), new g(0, String.class, "merchantId", "", false), new g(0, String.class, "did", "", false), new g(0, String.class, "timestamp", "", false), new g(0, String.class, "open", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("bioPaymentShowState", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.bioPaymentShowState", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "appId", "", false), new g(0, String.class, "signType", "", false), new g(0, String.class, "sign", "", false), new g(0, String.class, Api.KEY_UID, "", false), new g(0, String.class, "merchantId", "", false), new g(0, String.class, "did", "", false), new g(0, String.class, "timestamp", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("prefetchData", IBridgeContext.class, String.class), "ttcjpay.prefetchData", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "path", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("doOCR", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.ocr", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "type", "", false), new g(0, String.class, "merchant_id", "", false), new g(0, String.class, "app_id", "", false), new g(0, String.class, "rule", "", false), new g(0, String.class, "track_base_param", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendMonitor", IBridgeContext.class, String.class, String.class, String.class, String.class), "ttcjpay.sendMonitor", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, Api.KEY_V1, "", false), new g(0, String.class, Api.COL_PARAM, "", false), new g(0, String.class, Api.COL_CAT, "", false), new g(0, String.class, "metric", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("faceVerification", IBridgeContext.class, String.class, String.class, String.class, String.class), "ttcjpay.faceVerification", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "scene", "", false), new g(0, String.class, "ticket", "", false), new g(0, String.class, "mode", "", false), new g(0, String.class, "cert_app_id", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("loginAPI", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.loginAPI", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "merchant_id", "", false), new g(0, String.class, "app_id", "", false), new g(0, String.class, "tagAid", "", false), new g(0, String.class, "loginMode", "", false), new g(0, String.class, "loginExt", "", false), new g(0, String.class, "track_base_params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("authRealName", IBridgeContext.class, String.class, String.class, String.class, String.class, String.class, String.class), "ttcjpay.CJAuth", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "app_id", "", false), new g(0, String.class, "merchant_id", "", false), new g(0, String.class, "log_data", "", false), new g(0, String.class, "theme", "", false), new g(0, String.class, "scene", "", false), new g(0, String.class, "style", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("pay", IBridgeContext.class, String.class, String.class, Integer.TYPE, String.class, String.class), "ttcjpay.ttpay", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "sdk_info", "", false), new g(0, String.class, "ext", "", false), new g(0, Integer.TYPE, "service", 0, false), new g(0, String.class, "sub_way", "", false), new g(0, String.class, AppConstants.BUNDLE_REFERER, "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("getPhoneInfo", IBridgeContext.class), "ttcjpay.getPhoneInfo", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("blockNativeBack", new Class[0]), "ttcjpay.blockNativeBack", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[0]);
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("signAliPay", IBridgeContext.class, String.class), "ttcjpay.signAlipay", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "sign_params", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("doFaceWithKS", IBridgeContext.class, String.class, String.class), "ttcjpay.facepp", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "url", "", false), new g(0, String.class, "return_url", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendPageStatus", IBridgeContext.class, Integer.TYPE, String.class, String.class), "ttcjpay.sendPageStatus", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, Integer.TYPE, "code", 0, false), new g(0, String.class, "url", "", false), new g(0, String.class, "err_msg", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("sendDeviceInfo", IBridgeContext.class, String.class), "ttcjpay.sendDeviceInfo", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "scene", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("downloadPdfFile", IBridgeContext.class, String.class, String.class), "ttcjpay.downloadFile", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "download_url", "", false), new g(0, String.class, "file_name", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("chooseMedia", IBridgeContext.class, String.class, String.class), "ttcjpay.chooseMedia", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "camera_type", "", false), new g(0, String.class, "source_type", "", false)});
                putSubscriberInfo(CJJSBModule.class, CJJSBModule.class.getDeclaredMethod("uploadMedia", IBridgeContext.class, String.class, String.class, String.class, String.class, Integer.TYPE, String.class), "ttcjpay.uploadMedia", BridgePrivilege.PROTECTED, BridgeSyncType.ASYNC, new g[]{new g(1), new g(0, String.class, "file_path", "", false), new g(0, String.class, Api.KEY_HEADER, "", false), new g(0, String.class, Api.COL_PARAM, "", false), new g(0, String.class, "public_key", "", false), new g(0, Integer.TYPE, "compress_limit", Integer.valueOf(CongestionController.MAX_REQUEST_FREQUENCY_REALTIME), false), new g(0, String.class, "url", "", false)});
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
                sSubscriberInfoMap.remove(CJJSBModule.class);
            }
        }
    }

    private static void putSubscriberInfo(Class<?> cls, Method method, String str, String str2, String str3, g[] gVarArr) {
        m mVar;
        method.setAccessible(true);
        if (sSubscriberInfoMap.containsKey(cls)) {
            mVar = (m) ZeusTransformUtils.preCheckCast(sSubscriberInfoMap.get(cls), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            m mVar2 = new m();
            sSubscriberInfoMap.put(cls, mVar2);
            mVar = mVar2;
        }
        mVar.a(str, new f(method, str, str2, str3, gVarArr));
    }

    @Override // com.bytedance.sdk.bridge.k
    public void getSubscriberInfoMap(Map<Class<?>, m> map, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (sClassNameMap.isEmpty()) {
            getSubscriberClassMap();
        }
        if (sClassNameMap.containsKey(str)) {
            putSubscriberInfoMap((Class) ZeusTransformUtils.preCheckCast(sClassNameMap.get(str), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        map2.putAll(sSubscriberInfoMap);
    }

    private void getSubscriberClassMap() {
        try {
            sClassNameMap.put("ttcjpay.deviceInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.closeWebview", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.disallowCapture", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.CJModalView", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goH5", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setWebviewInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.disableDragBack", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.CJUIComponent", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.backBlock", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setVisible", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.closeCallback", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.pay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goMerchant", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.showLoading", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.hideLoading", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.openPage", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.isAppInstalled", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.checkAppInstalled", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.openAppByScheme", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.disableHistory", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendNotification", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.close", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendLog", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.abTest", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.request", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.callHostApp", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.notifyOrderResult", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.encrypt", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.decrypt", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.login", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goSettings", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.payInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.updatePayTypeInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.requestWXH5Payment", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.supportFile", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.setTitle", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.authAlipay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.showToast", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goRecharge", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goWithdraw", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.goMyBankCard", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.switchBioPaymentState", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.bioPaymentShowState", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.prefetchData", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.ocr", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendMonitor", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.faceVerification", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.loginAPI", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.CJAuth", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.ttpay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.getPhoneInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.blockNativeBack", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.signAlipay", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.facepp", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendPageStatus", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.sendDeviceInfo", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.downloadFile", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.chooseMedia", CJJSBModule.class);
            sClassNameMap.put("ttcjpay.uploadMedia", CJJSBModule.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.bytedance.sdk.bridge.k
    public void getSubscriberClassMap(Map<String, Class<?>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        getSubscriberClassMap();
        map2.putAll(sClassNameMap);
    }
}
