package com.android.ttcjpaysdk.base.h5.jsb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.URLUtil;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.framework.CJPayActivityManager;
import com.android.ttcjpaysdk.base.framework.event.CJOuterPayFinishedEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayAddBankCardSucceedEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayConfirmAgainEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllH5Event;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivateEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishPayAfterUseEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayForgetPasswordCardEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayForgetPwdVerifyTokenEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayLogoutAccountEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayLynxAuthOpenAccountEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayOpenAccountByIncomeFinishedEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayPasswordChangeEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayPayNewCardAgainEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPaySelectCountryNameEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayUntiedBankCardSucceedEvent;
import com.android.ttcjpaysdk.base.framework.event.UnionLoginFinishEvent;
import com.android.ttcjpaysdk.base.h5.CJPayH5Activity;
import com.android.ttcjpaysdk.base.h5.CJPayJsDomainUtils;
import com.android.ttcjpaysdk.base.h5.CJPayOpenPageUtils;
import com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean;
import com.android.ttcjpaysdk.base.h5.event.CJPayLiveDetectionSuccessEvent;
import com.android.ttcjpaysdk.base.h5.event.CJPayWebViewNotificationEvent;
import com.android.ttcjpaysdk.base.h5.utils.CJPayPreFetchDataManager;
import com.android.ttcjpaysdk.base.h5.utils.CallbackUtils;
import com.android.ttcjpaysdk.base.h5.utils.IGetDataCallback;
import com.android.ttcjpaysdk.base.h5.utils.ReportUtils;
import com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.network.ICJPayCallback;
import com.android.ttcjpaysdk.base.network.ICJPayDownloadFileCallback;
import com.android.ttcjpaysdk.base.serverevent.mssdk.CJPayMSSDKManager;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayAliPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayAlipayAuthService;
import com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintService;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintStateCallback;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintSwitchCallback;
import com.android.ttcjpaysdk.base.service.ICJPayFrontMyBankCardService;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayLoginService;
import com.android.ttcjpaysdk.base.service.ICJPayOCRService;
import com.android.ttcjpaysdk.base.service.ICJPayRealNameAuthService;
import com.android.ttcjpaysdk.base.service.ICJPayRechargeService;
import com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayThirdPartyPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayWithdrawService;
import com.android.ttcjpaysdk.base.service.bean.CJPayProcessInfoBean;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.settings.abtest.CJPayABExperimentKeys;
import com.android.ttcjpaysdk.base.settings.abtest.CJPayABExperimentUtils;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.base.utils.CJPayThreadUtils;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.network.ITTCJPayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.ITTCJPayPhoneCarrierService;
import com.android.ttcjpaysdk.ttcjpayapi.OnTTCJPayAuthTokenResult;
import com.android.ttcjpaysdk.ttcjpayapi.OnTTCJPayMaskedPhoneResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNameAuthCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNamePasswordCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.bdcaijing.tfccsmsdk.Tfcc;
import com.byted.broadcast.lite.R;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.c.a;
import com.ss.android.caijing.cjpay.env.permission.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJJSBModule {
    public static final String CLOSED = "CLOSED";
    private static final String EXPOSURE_LIBRA_EXPERIMENT = "exposureLibraExperiment";
    public static final String FAIL = "FAIL";
    public static final String INIT = "INIT";
    private static final String LIBRA_EXPERIMENT_KEY = "libraExperimentKey";
    public static final String PROCESSING = "PROCESSING";
    public static final String REEXCHANGE = "REEXCHANGE";
    public static final String REVIEWING = "REVIEWING";
    public static final String SUCCESS = "SUCCESS";
    public static final String TIMEOUT = "TIMEOUT";
    public static final String TT_CJ_PAY_BANK_CARD_URL = "/usercenter/cards";
    public static final String TT_CJ_PAY_FORGOT_PASSWORD_URL = "/usercenter/bindphone/forgetPass";
    public Activity context;
    public CJJSBModuleView jsbModuleView;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnDownloadFileListener {
        void onResult(boolean z);
    }

    @BridgeMethod("ttcjpay.updatePayTypeInfo")
    public void updatePayTypeInfo(@BridgeParam("default_pay_channel") String str, @BridgeParam("pay_channels") String str2, @BridgeParam("app_id") String str3, @BridgeParam("merchant_id") String str4) {
    }

    static /* synthetic */ void access$100(CJJSBModule cJJSBModule, d dVar) {
        cJJSBModule.notifyGetPhoneError((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
    }

    static /* synthetic */ void access$200(CJJSBModule cJJSBModule, String str, String str2, OnDownloadFileListener onDownloadFileListener) {
        cJJSBModule.download(str, str2, (OnDownloadFileListener) ZeusTransformUtils.wrapperContextForParams(onDownloadFileListener, OnDownloadFileListener.class, "com.byted.broadcast.lite"));
    }

    public CJJSBModule(Activity activity, CJJSBModuleView cJJSBModuleView) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        CJJSBModuleView cJJSBModuleView2 = (CJJSBModuleView) ZeusTransformUtils.wrapperContextForParams(cJJSBModuleView, CJJSBModuleView.class, "com.byted.broadcast.lite");
        this.context = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
        this.jsbModuleView = cJJSBModuleView2;
    }

    public void release() {
        this.context = ZeusTransformUtils.wrapperContext2Activity((Object) null, "com.byted.broadcast.lite");
        this.jsbModuleView = null;
    }

    @BridgeMethod("ttcjpay.deviceInfo")
    public void deviceInfo(@BridgeContext d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        try {
            String str = CJPayHostInfo.aid;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = CJPayHostInfo.did;
            if (str3 != null) {
                str2 = str3;
            }
            jSONObject.put("device_id", str2);
            jSONObject.put("did", str2);
            jSONObject.put("device_platform", "android");
            jSONObject.put("device_type", Build.MODEL);
            jSONObject.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("ac", CJPayBasicUtils.getNetworkState(CJPayHostInfo.applicationContext));
            jSONObject.put("brand", Build.MANUFACTURER);
            jSONObject.put("resolution", CJPayBasicUtils.getScreenHeight(this.context) + "*" + CJPayBasicUtils.getScreenWidth(this.context));
            jSONObject.put("platform", UserInfo.PWD_NOT_CHECK_PWD);
            jSONObject.put("app_name", CJPayBasicUtils.getAppName(this.context));
            jSONObject.put("aid", str);
            jSONObject.put("version_name", CJPayBasicUtils.getAppVersionName(this.context));
            jSONObject.put("version_code", String.valueOf(CJPayBasicUtils.getAppVersionCode(this.context)));
            jSONObject.put("host", CJPayParamsUtils.getHostDomainInfo());
            if (this.jsbModuleView.getHostInfo() != null && this.jsbModuleView.getHostInfo().getRiskInfoParams() != null) {
                Iterator<Map.Entry<String, String>> it = this.jsbModuleView.getHostInfo().getRiskInfoParams().entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                }
            }
            dVar2.a(b.a.a(jSONObject));
        } catch (JSONException e) {
            e.printStackTrace();
            dVar2.a(b.a.a());
        }
        ReportUtils.uploadLog("ttcjpay.deviceInfo", new HashMap(), this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.closeWebview")
    public void closeWebView(@BridgeParam("id") String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add((String) ZeusTransformUtils.preCheckCast(jSONArray.get(i), String.class, "com.byted.broadcast.lite"));
            }
        } catch (Exception unused) {
        }
        this.jsbModuleView.closeWebviews(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("id", str);
        ReportUtils.uploadLog("ttcjpay.closeWebview", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.disallowCapture")
    public void disallowCapture(@BridgeParam("disallow") int i) {
        if (i == 1) {
            CJPayActivityManager.disallowCaptureScreen(this.context);
            ((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite")).setAllowCapture(false);
        } else {
            CJPayActivityManager.allowCaptureScreen(this.context);
            ((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite")).setAllowCapture(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0092, code lost:
    
        if (r1 != 2) goto L34;
     */
    @com.bytedance.sdk.bridge.annotation.BridgeMethod("ttcjpay.CJModalView")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void openModalView(@com.bytedance.sdk.bridge.annotation.BridgeParam("url") java.lang.String r7, @com.bytedance.sdk.bridge.annotation.BridgeParam("enable_animation") int r8, @com.bytedance.sdk.bridge.annotation.BridgeParam("fullpage") int r9, @com.bytedance.sdk.bridge.annotation.BridgeParam("background_color") java.lang.String r10, @com.bytedance.sdk.bridge.annotation.BridgeParam("show_loading") int r11) {
        /*
            r6 = this;
            com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView r0 = r6.jsbModuleView
            boolean r0 = r0.isSupportScheme(r7)
            if (r0 == 0) goto L2a
            android.net.Uri r0 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> La0
            com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean r1 = new com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean     // Catch: java.lang.Exception -> La0
            r1.<init>(r0)     // Catch: java.lang.Exception -> La0
            r1.enableAnimation = r8     // Catch: java.lang.Exception -> La0
            r1.fullPage = r9     // Catch: java.lang.Exception -> La0
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: java.lang.Exception -> La0
            if (r0 != 0) goto L1d
            r0 = r10
            goto L1f
        L1d:
            java.lang.String r0 = r1.backgroundColor     // Catch: java.lang.Exception -> La0
        L1f:
            r1.backgroundColor = r0     // Catch: java.lang.Exception -> La0
            r1.showLoading = r11     // Catch: java.lang.Exception -> La0
            com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView r0 = r6.jsbModuleView     // Catch: java.lang.Exception -> La0
            r0.openPageByscheme(r1)     // Catch: java.lang.Exception -> La0
            goto La0
        L2a:
            boolean r0 = com.bytedance.sdk.bridge.js.c.a.a(r7)
            java.lang.String r1 = ""
            if (r0 == 0) goto L33
            r7 = r1
        L33:
            r0 = 1
            if (r8 != r0) goto L38
            r2 = 1
            goto L39
        L38:
            r2 = 0
        L39:
            boolean r3 = com.bytedance.sdk.bridge.js.c.a.a(r10)
            if (r3 == 0) goto L40
            r10 = r1
        L40:
            com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean r3 = new com.android.ttcjpaysdk.base.h5.bean.CJWebviewInfoBean
            r3.<init>()
            r3.enableAnimation = r8
            r3.url = r7
            r3.fullPage = r9
            r3.backgroundColor = r10
            r3.showLoading = r11
            r3.isNeedTransparant = r0
            r4 = 0
            r3.title = r4
            java.lang.String r4 = "0"
            r3.hideTitleBar = r4
            r3.hideStatusBar = r4
            r3.backgroundColor = r1
            r3.backButtonColor = r1
            android.app.Activity r1 = r6.context
            boolean r1 = com.android.ttcjpaysdk.base.utils.CJPayBasicUtils.isNetworkAvailable(r1)
            if (r1 == 0) goto La0
            int r1 = r3.fullPage
            java.lang.String r1 = r6.appendParamsForModalWV(r7, r1)
            r3.url = r1
            com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView r1 = r6.jsbModuleView
            com.android.ttcjpaysdk.base.CJPayHostInfo r4 = r1.getHostInfo()
            android.content.Intent r1 = r1.getViewOpenIntent(r3, r4)
            android.app.Activity r4 = r6.context
            java.lang.String r5 = "com.byted.broadcast.lite"
            com.volcengine.zeus.transform.ZeusTransformUtils.startActivity(r4, r1, r5)
            if (r2 == 0) goto La0
            android.app.Activity r1 = r6.context
            java.lang.Class<android.app.Activity> r2 = android.app.Activity.class
            boolean r1 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r1, r2)
            if (r1 == 0) goto La0
            int r1 = r3.fullPage
            if (r1 == 0) goto L9b
            if (r1 == r0) goto L95
            r0 = 2
            if (r1 == r0) goto L9b
            goto La0
        L95:
            android.app.Activity r0 = r6.context
            com.android.ttcjpaysdk.base.utils.CJPayActivityUtils.executeActivityAddOrRemoveAnimation(r0)
            goto La0
        L9b:
            android.app.Activity r0 = r6.context
            com.android.ttcjpaysdk.base.utils.CJPayActivityUtils.executeActivityFadeInOrOutAnimation(r0)
        La0:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "url"
            r0.put(r1, r7)
            java.lang.String r7 = java.lang.String.valueOf(r8)
            java.lang.String r8 = "enable_animation"
            r0.put(r8, r7)
            java.lang.String r7 = java.lang.String.valueOf(r9)
            java.lang.String r8 = "fullpage"
            r0.put(r8, r7)
            java.lang.String r7 = "background_color"
            r0.put(r7, r10)
            java.lang.String r7 = java.lang.String.valueOf(r11)
            java.lang.String r8 = "show_loading"
            r0.put(r8, r7)
            com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView r7 = r6.jsbModuleView
            java.lang.String r7 = r7.getMerchantId()
            com.android.ttcjpaysdk.base.h5.view.CJJSBModuleView r8 = r6.jsbModuleView
            java.lang.String r8 = r8.getAppId()
            java.lang.String r9 = "ttcjpay.CJModalView"
            com.android.ttcjpaysdk.base.h5.utils.ReportUtils.uploadLog(r9, r0, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.openModalView(java.lang.String, int, int, java.lang.String, int):void");
    }

    @BridgeMethod("ttcjpay.goH5")
    public void openH5(@BridgeParam("title") String str, @BridgeParam("url") String str2, @BridgeParam("hide_status_bar") String str3, @BridgeParam("background_color") String str4, @BridgeParam("status_bar_text_style") String str5, @BridgeParam("back_button_color") String str6, @BridgeParam("back_button_icon") String str7, @BridgeParam("title_text_color") String str8, @BridgeParam("title_bar_bg_color") String str9, @BridgeParam("hide_title_bar") String str10, @BridgeParam("canvas_mode") String str11, @BridgeParam("show_loading") int i) {
        int i2;
        try {
            i2 = Integer.parseInt(str11);
        } catch (Exception unused) {
            i2 = 0;
        }
        if (this.jsbModuleView.isSupportScheme(str2)) {
            CJWebviewInfoBean cJWebviewInfoBean = new CJWebviewInfoBean(Uri.parse(str2));
            cJWebviewInfoBean.title = !TextUtils.isEmpty(str) ? str : cJWebviewInfoBean.title;
            cJWebviewInfoBean.hideStatusBar = !TextUtils.isEmpty(str3) ? str3 : cJWebviewInfoBean.hideStatusBar;
            if (TextUtils.isEmpty(str4)) {
                str4 = cJWebviewInfoBean.backgroundColor;
            }
            cJWebviewInfoBean.backgroundColor = str4;
            cJWebviewInfoBean.statusBarTextStyle = !TextUtils.isEmpty(str5) ? str5 : cJWebviewInfoBean.statusBarTextStyle;
            cJWebviewInfoBean.backButtonColor = !TextUtils.isEmpty(str6) ? str6 : cJWebviewInfoBean.backButtonColor;
            cJWebviewInfoBean.backButtonIcon = !TextUtils.isEmpty(str7) ? str7 : cJWebviewInfoBean.backButtonIcon;
            cJWebviewInfoBean.titleTextColor = !TextUtils.isEmpty(str8) ? str8 : cJWebviewInfoBean.titleTextColor;
            cJWebviewInfoBean.titleBarBgColor = !TextUtils.isEmpty(str9) ? str9 : cJWebviewInfoBean.titleBarBgColor;
            cJWebviewInfoBean.hideTitleBar = !TextUtils.isEmpty(str10) ? str10 : cJWebviewInfoBean.hideTitleBar;
            if (i2 == 0) {
                i2 = cJWebviewInfoBean.canvasMode;
            }
            cJWebviewInfoBean.canvasMode = i2;
            cJWebviewInfoBean.showLoading = i;
            this.jsbModuleView.openPageByscheme(cJWebviewInfoBean);
        } else {
            if (a.a(str3)) {
                str3 = "0";
            }
            if (a.a(str4)) {
                str4 = "";
            }
            if (a.a(str6)) {
                str6 = "";
            }
            CJWebviewInfoBean cJWebviewInfoBean2 = new CJWebviewInfoBean();
            cJWebviewInfoBean2.url = str2;
            cJWebviewInfoBean2.title = str;
            cJWebviewInfoBean2.hideStatusBar = str3;
            cJWebviewInfoBean2.backgroundColor = str4;
            cJWebviewInfoBean2.statusBarTextStyle = str5;
            cJWebviewInfoBean2.backButtonColor = str6;
            cJWebviewInfoBean2.backButtonIcon = str7;
            cJWebviewInfoBean2.titleTextColor = str8;
            cJWebviewInfoBean2.titleBarBgColor = str9;
            cJWebviewInfoBean2.hideTitleBar = str10;
            cJWebviewInfoBean2.isNeedTransparant = false;
            cJWebviewInfoBean2.canvasMode = i2;
            CJJSBModuleView cJJSBModuleView = this.jsbModuleView;
            ZeusTransformUtils.startActivity(this.context, cJJSBModuleView.getViewOpenIntent(cJWebviewInfoBean2, cJJSBModuleView.getHostInfo()), "com.byted.broadcast.lite");
            CJPayActivityUtils.executeActivityAddOrRemoveAnimation(this.context);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("title", str);
        hashMap.put("url", str2);
        hashMap.put("hide_status_bar", str3);
        hashMap.put("status_bar_text_style", str5);
        hashMap.put("back_button_color", str6);
        hashMap.put("back_button_icon", str7);
        hashMap.put("title_text_color", str8);
        hashMap.put("title_bar_bg_color", str9);
        hashMap.put("hide_title_bar", str10);
        ReportUtils.uploadLog("ttcjpay.goH5", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.setWebviewInfo")
    public void setWebViewInfo(@BridgeParam("id") String str) {
        this.jsbModuleView.updateWebviewInfo(str);
        HashMap hashMap = new HashMap();
        hashMap.put("id", str);
        ReportUtils.uploadLog("ttcjpay.setWebviewInfo", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.disableDragBack")
    public void switchDragBack(@BridgeParam("disable") int i) {
        this.jsbModuleView.upateSwitchDragback(i);
        HashMap hashMap = new HashMap();
        hashMap.put("disable", String.valueOf(i));
        ReportUtils.uploadLog("ttcjpay.disableDragBack", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.CJUIComponent")
    public void gotoCJUIComponent(@BridgeParam("id") String str, @BridgeParam("merchant_id") String str2, @BridgeParam("app_id") String str3, @BridgeParam("uid") String str4, @BridgeParam("mid") String str5) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            CJPayHostInfo copy = CJPayHostInfo.copy(this.jsbModuleView.getHostInfo());
            copy.merchantId = str2;
            copy.appId = str3;
            str.hashCode();
            if (str.equals("ResetPass")) {
                try {
                    if (!TextUtils.isEmpty(str4)) {
                        openH5ForgotPassword(this.context, copy);
                    }
                } catch (Exception unused) {
                    openH5ForgotPassword(this.context, copy);
                }
            } else if (str.equals("CardList")) {
                try {
                    openH5BankCard(this.context, copy);
                } catch (Exception unused2) {
                    openH5BankCard(this.context, copy);
                }
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("id", str);
        hashMap.put("merchant_id", str2);
        hashMap.put("app_id", str3);
        hashMap.put("uid", str4);
        hashMap.put("mid", str5);
        ReportUtils.uploadLog("ttcjpay.CJUIComponent", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    private static void openH5ForgotPassword(Activity activity, CJPayHostInfo cJPayHostInfo) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        String str = CJPayParamsUtils.getBDServerDomain() + TT_CJ_PAY_FORGOT_PASSWORD_URL + "?merchant_id=" + (cJPayHostInfo != null ? cJPayHostInfo.merchantId : "") + "&app_id=" + (cJPayHostInfo != null ? cJPayHostInfo.appId : "") + "&service=21";
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5(new H5ParamBuilder().setContext(activity2).setUrl(str).setTitle("").setHostInfo(CJPayHostInfo.toJson(cJPayHostInfo)));
        }
    }

    private static void openH5BankCard(Activity activity, CJPayHostInfo cJPayHostInfo) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        String str = CJPayParamsUtils.getBDServerDomain() + TT_CJ_PAY_BANK_CARD_URL + "?merchant_id=" + (cJPayHostInfo != null ? cJPayHostInfo.merchantId : "") + "&app_id=" + (cJPayHostInfo != null ? cJPayHostInfo.appId : "");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5(new H5ParamBuilder().setContext(activity2).setUrl(str).setTitle("").setHostInfo(CJPayHostInfo.toJson(cJPayHostInfo)));
        }
    }

    @BridgeMethod("ttcjpay.backBlock")
    public void executeBackBlock(@BridgeParam("title") String str, @BridgeParam("context") String str2, @BridgeParam("policy") int i, @BridgeParam("confirm") String str3, @BridgeParam("cancel") String str4, @BridgeParam("enable_animation") String str5) {
        this.jsbModuleView.executeBackBlock(str, str2, i, str3, str4, str5);
        HashMap hashMap = new HashMap();
        hashMap.put("title", str);
        hashMap.put("context", str2);
        hashMap.put("policy", String.valueOf(i));
        hashMap.put("confirm", str3);
        hashMap.put("cancel", str4);
        hashMap.put("enableAnimation", str5);
        ReportUtils.uploadLog("ttcjpay.backBlock", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.setVisible")
    public void notifyWebViewVisibility() {
        this.jsbModuleView.updateWebViewVisibility();
        ReportUtils.uploadLog("ttcjpay.setVisible", new HashMap(), this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @BridgeMethod("ttcjpay.closeCallback")
    public void executeCloseAndCallback(@BridgeParam("service") String str, @BridgeParam("code") String str2, @BridgeParam("data") String str3, @BridgeParam("amount") String str4, @BridgeParam("success_desc") String str5, @BridgeParam("fail_desc") String str6, @BridgeParam("callback_id") String str7, @BridgeParam("ext") String str8) {
        char c2;
        char c3;
        char c4;
        int i;
        String str9;
        if (!a.a(str)) {
            CJJSBModuleView cJJSBModuleView = this.jsbModuleView;
            if (cJJSBModuleView != null) {
                cJJSBModuleView.onExecuteCloseCallback(str);
            }
            str.hashCode();
            switch (str.hashCode()) {
                case -2040487591:
                    if (str.equals("SDKBindNewCard")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -1374145405:
                    if (str.equals("openAccount")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -840745386:
                    if (str.equals("unbind")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -530800404:
                    if (str.equals("conflictCancel")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -24412918:
                    if (str.equals("resetPassword")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1568:
                    if (str.equals("11")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1569:
                    if (str.equals("12")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1574:
                    if (str.equals("17")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1663:
                    if (str.equals("43")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1722:
                    if (str.equals("60")) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1724:
                    if (str.equals("62")) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1823:
                    if (str.equals("98")) {
                        c2 = 11;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1824:
                    if (str.equals("99")) {
                        c2 = '\f';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 48625:
                    if (str.equals("100")) {
                        c2 = '\r';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 48687:
                    if (str.equals("120")) {
                        c2 = 14;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 48688:
                    if (str.equals("121")) {
                        c2 = 15;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 48689:
                    if (str.equals("122")) {
                        c2 = 16;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 48691:
                    if (str.equals("124")) {
                        c2 = 17;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 49586:
                    if (str.equals("200")) {
                        c2 = 18;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 172013305:
                    if (str.equals("select_nationality")) {
                        c2 = 19;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 601097921:
                    if (str.equals("02001110")) {
                        c2 = 20;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1786838425:
                    if (str.equals("union_login_finish")) {
                        c2 = 21;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1860803526:
                    if (str.equals("credit_pay_notify")) {
                        c2 = 22;
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            String str10 = "";
            switch (c2) {
                case 0:
                    EventManager.INSTANCE.notify(new CJPayAddBankCardSucceedEvent());
                    break;
                case 1:
                    EventManager.INSTANCE.notify(new CJPayOpenAccountByIncomeFinishedEvent());
                    EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    break;
                case 2:
                    int i2 = 0;
                    try {
                        JSONObject jSONObject = new JSONObject(str3);
                        i2 = jSONObject.optInt("showToast");
                        str10 = jSONObject.optString("toastMsg");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    EventManager.INSTANCE.notify(new CJPayUntiedBankCardSucceedEvent(i2, str10));
                    EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    break;
                case 3:
                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_INDEPENDENT_BIND_CARD_RESULT_CANCELED).notifyPayResult();
                    this.jsbModuleView.closeWebView(0);
                    CJPayActivityManager.INSTANCE.finishBindCard(this.context);
                    break;
                case 4:
                    EventManager.INSTANCE.notify(new CJPayPasswordChangeEvent());
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            if (new JSONObject(str3).optInt("card") == 1) {
                                EventManager.INSTANCE.notify(new CJPayForgetPasswordCardEvent());
                                break;
                            }
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                            break;
                        }
                    }
                    break;
                case 5:
                    break;
                case 6:
                    HashMap hashMap = new HashMap();
                    hashMap.put(NotificationCompat.CATEGORY_SERVICE, str);
                    hashMap.put("code", str2);
                    hashMap.put("data", str3);
                    if ("0".equals(str2)) {
                        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_CALLBACK).setCallBackInfo(hashMap);
                        EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                        break;
                    } else if ("1".equals(str2)) {
                        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_CALLBACK).setCallBackInfo(hashMap);
                        break;
                    }
                    break;
                case 7:
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put(NotificationCompat.CATEGORY_SERVICE, str);
                    hashMap2.put("code", str2);
                    hashMap2.put("data", str3);
                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_CALLBACK).setCallBackInfo(hashMap2);
                    break;
                case '\b':
                    if ("0".equals(str2)) {
                        if (CallbackUtils.getRealNamePasswordCallback() != null) {
                            CallbackUtils.getRealNamePasswordCallback().onSetPasswordResult(TTCJPayRealNamePasswordCallback.PasswordResult.SET_PASSWORD_SUCCESS);
                        }
                        EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                        break;
                    }
                    break;
                case '\t':
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            String optString = new JSONObject(str3).optString(NotificationCompat.CATEGORY_STATUS);
                            switch (optString.hashCode()) {
                                case -1149187101:
                                    if (optString.equals("SUCCESS")) {
                                        c3 = 7;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -1015328406:
                                    if (optString.equals("REVIEWING")) {
                                        c3 = 5;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -617110186:
                                    if (optString.equals("REEXCHANGE")) {
                                        c3 = 2;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case -595928767:
                                    if (optString.equals("TIMEOUT")) {
                                        c3 = 4;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 2150174:
                                    if (optString.equals("FAIL")) {
                                        c3 = 3;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 2252048:
                                    if (optString.equals("INIT")) {
                                        c3 = 0;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 907287315:
                                    if (optString.equals("PROCESSING")) {
                                        c3 = 6;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                case 1990776172:
                                    if (optString.equals("CLOSED")) {
                                        c3 = 1;
                                        break;
                                    }
                                    c3 = 65535;
                                    break;
                                default:
                                    c3 = 65535;
                                    break;
                            }
                            switch (c3) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_FAILED).notifyPayResult();
                                    break;
                                case 5:
                                case 6:
                                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_PROCESSING).notifyPayResult();
                                    break;
                                case 7:
                                    CJPayCallBackCenter.getInstance().setResultCode(200).notifyPayResult();
                                    break;
                            }
                        } catch (JSONException e3) {
                            e3.printStackTrace();
                        }
                    }
                    CJPayActivityManager.INSTANCE.finishAll(this.context);
                    break;
                case '\n':
                    try {
                        str10 = new JSONObject(str3).getString(CJOuterPayManager.KEY_TOKEN);
                    } catch (JSONException e4) {
                        e4.printStackTrace();
                    }
                    EventManager.INSTANCE.notify(new CJPayLiveDetectionSuccessEvent(str10));
                    EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    break;
                case 11:
                    if (isPayAfterGuide(str3)) {
                        EventManager.INSTANCE.notify(new CJPayFinishPayAfterUseEvent());
                        break;
                    } else if (!handleLynxAuthOpenAccount(str3)) {
                        handleCallback(str7, str2, str3);
                        break;
                    } else {
                        return;
                    }
                case '\f':
                    handleCallback(str7, str2, str3);
                    Activity activity = this.context;
                    if (activity != null && !activity.isFinishing()) {
                        this.context.finish();
                        break;
                    }
                    break;
                case '\r':
                    ICJPayCounterService iCJPayCounterService = (ICJPayCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayCounterService.class), ICJPayCounterService.class, "com.byted.broadcast.lite");
                    if (iCJPayCounterService != null) {
                        iCJPayCounterService.notifyUnionPassEnd(this.context);
                    }
                    CJPayActivityManager.INSTANCE.finishAll(this.context);
                    break;
                case 14:
                    if ("0".equals(str2)) {
                        if (ZeusTransformUtils.instanceOf(this.context, CJPayH5Activity.class)) {
                            if (TextUtils.equals(((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite")).mEnterFrom, CJPayFinishH5ActivityEvent.ENTER_FROM_PAY_NEW_CARD)) {
                                EventManager.INSTANCE.notify(new CJPayPayNewCardAgainEvent());
                            } else {
                                EventManager.INSTANCE.notify(new CJPayConfirmAgainEvent(new JSONObject(), "120"));
                            }
                        }
                        EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                        break;
                    } else if ("1".equals(str2)) {
                        HashMap hashMap3 = new HashMap();
                        hashMap3.put(NotificationCompat.CATEGORY_SERVICE, str);
                        hashMap3.put("code", str2);
                        hashMap3.put("data", str3);
                        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_CALLBACK).setCallBackInfo(hashMap3).notifyPayResult();
                        CJPayActivityManager.INSTANCE.finishAll(this.context);
                        break;
                    }
                    break;
                case 15:
                    EventManager.INSTANCE.notify(new CJPayConfirmAgainEvent(new JSONObject(), "121"));
                    EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    break;
                case 16:
                    EventManager.INSTANCE.notify(new CJPayLogoutAccountEvent());
                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_INDEPENDENT_BIND_CARD_RESULT_CANCELED).notifyPayResult();
                    CJPayActivityManager.INSTANCE.finishAll(this.context);
                    break;
                case 17:
                    CJPayActivityManager.INSTANCE.finishAll(this.context);
                    EventManager.INSTANCE.notify(new CJOuterPayFinishedEvent(1, ""));
                    break;
                case 18:
                    HashMap hashMap4 = new HashMap();
                    hashMap4.put("code", str2);
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        Iterator<String> keys = jSONObject2.keys();
                        while (keys.hasNext()) {
                            String str11 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                            hashMap4.put(str11, jSONObject2.getString(str11));
                        }
                    } catch (Exception unused) {
                    }
                    str2.hashCode();
                    switch (str2.hashCode()) {
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                            if (str2.equals("0")) {
                                c4 = 0;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                            if (str2.equals("1")) {
                                c4 = 1;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 50:
                            if (str2.equals("2")) {
                                c4 = 2;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case CJPayImmersedStatusBarUtils.STATUS_BAR_ALPHA_20 /* 51 */:
                            if (str2.equals(UserInfo.PWD_NOT_CHECK_PWD)) {
                                c4 = 3;
                                break;
                            }
                            c4 = 65535;
                            break;
                        case 57:
                            if (str2.equals("9")) {
                                c4 = 4;
                                break;
                            }
                            c4 = 65535;
                            break;
                        default:
                            c4 = 65535;
                            break;
                    }
                    switch (c4) {
                        case 0:
                            i = 0;
                            break;
                        case 1:
                            i = TTCJPayResult.TT_CJ_PAY_RESULT_TIMEOUT;
                            break;
                        case 2:
                            i = TTCJPayResult.TT_CJ_PAY_RESULT_FAILED;
                            break;
                        case 3:
                            i = TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED;
                            break;
                        case 4:
                            i = TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                    CJPayCallBackCenter.getInstance().setResultCode(i).setCallBackInfo(hashMap4).notifyPayResult();
                    this.jsbModuleView.closeWebView(0);
                    break;
                case 19:
                    if ("0".equals(str2)) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(str3);
                            str9 = jSONObject3.optString("code");
                            try {
                                str10 = jSONObject3.optString("label");
                            } catch (JSONException e5) {
                                e = e5;
                                e.printStackTrace();
                                HashMap hashMap5 = new HashMap();
                                hashMap5.put("country_name", str10);
                                hashMap5.put("country_code", str9);
                                EventManager.INSTANCE.notify(new CJPaySelectCountryNameEvent(hashMap5));
                                EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                                HashMap hashMap6 = new HashMap();
                                hashMap6.put(NotificationCompat.CATEGORY_SERVICE, str);
                                hashMap6.put("code", str2);
                                hashMap6.put("data", str3);
                                ReportUtils.uploadLog("ttcjpay.closeCallback", hashMap6, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
                            }
                        } catch (JSONException e6) {
                            e = e6;
                            str9 = "";
                        }
                        HashMap hashMap52 = new HashMap();
                        hashMap52.put("country_name", str10);
                        hashMap52.put("country_code", str9);
                        EventManager.INSTANCE.notify(new CJPaySelectCountryNameEvent(hashMap52));
                        EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    } else {
                        HashMap hashMap7 = new HashMap();
                        hashMap7.put("country_name", "");
                        hashMap7.put("country_code", "");
                        EventManager.INSTANCE.notify(new CJPaySelectCountryNameEvent(hashMap7));
                        EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    }
                case 20:
                    try {
                        str10 = new JSONObject(str3).getString(CJOuterPayManager.KEY_TOKEN);
                    } catch (JSONException e7) {
                        e7.printStackTrace();
                    }
                    EventManager.INSTANCE.notify(new CJPayForgetPwdVerifyTokenEvent(str10));
                    EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    break;
                case 21:
                    EventManager.INSTANCE.notify(new UnionLoginFinishEvent());
                    EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                    break;
                case 22:
                    EventManager.INSTANCE.notify(new CJPayFinishH5ActivateEvent(str2, str4, str5, str6));
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4 = new JSONObject(str8);
                    } catch (JSONException unused2) {
                    }
                    if (jSONObject4.optBoolean("closeCurrentPage", false)) {
                        this.context.finish();
                        break;
                    } else {
                        EventManager.INSTANCE.notify(new CJPayFinishAllH5Event());
                        break;
                    }
                default:
                    HashMap hashMap8 = new HashMap();
                    hashMap8.put(NotificationCompat.CATEGORY_SERVICE, str);
                    hashMap8.put("code", str2);
                    hashMap8.put("data", str3);
                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_CALLBACK).setCallBackInfo(hashMap8).notifyPayResult();
                    CJPayActivityManager.INSTANCE.finishAll(this.context);
                    break;
            }
        }
        HashMap hashMap62 = new HashMap();
        hashMap62.put(NotificationCompat.CATEGORY_SERVICE, str);
        hashMap62.put("code", str2);
        hashMap62.put("data", str3);
        ReportUtils.uploadLog("ttcjpay.closeCallback", hashMap62, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    private boolean isPayAfterGuide(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("scene");
            String optString2 = jSONObject.optString("process");
            if ("pay_after_use".equals(optString2) && "after_pay".equals(optString)) {
                return true;
            }
            if ("pay_after_use".equals(optString2)) {
                return "education".equals(optString);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean handleLynxAuthOpenAccount(String str) {
        boolean z = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("process");
            String optString2 = jSONObject.optString("code");
            if (!"auth_open_account".equals(optString)) {
                return false;
            }
            z = true;
            EventManager.INSTANCE.notify(new CJPayLynxAuthOpenAccountEvent(optString2));
            return true;
        } catch (Exception unused) {
            return z;
        }
    }

    private void handleCallback(String str, String str2, String str3) {
        int i;
        int i2;
        IH5PayCallback callbackById;
        try {
            i = Integer.parseInt(str);
            try {
                i2 = Integer.parseInt(str2);
            } catch (Exception unused) {
                i2 = -1;
                if (i != -1) {
                    return;
                } else {
                    return;
                }
            }
        } catch (Exception unused2) {
            i = -1;
        }
        if (i != -1 || (callbackById = CJPayCallBackCenter.getInstance().getCallbackById(i)) == null) {
            return;
        }
        callbackById.onResult(i2, str3);
    }

    @BridgeMethod("ttcjpay.pay")
    public void executePay(@BridgeContext d dVar, @BridgeParam("data") String str) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optJSONObject("sdk_info").optString("appid");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject);
            if (CJPayServiceManager.getInstance().getIService(ICJPayThirdPartyPaymentService.class) != null) {
                ((ICJPayThirdPartyPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayThirdPartyPaymentService.class), ICJPayThirdPartyPaymentService.class, "com.byted.broadcast.lite")).executePay(this.context, optString, jSONObject2, new ICJPayBasisPaymentService.OnPayResultCallback() { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.1
                    @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                    public void onEvent(String str2, String str3) {
                    }

                    @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                    public void onSuccess(int i) {
                        CJPayCallBackCenter.getInstance().setResultCode(i).setCallBackInfo(CJPayCallBackCenter.getInstance().getPayResult().getCallBackInfo());
                    }

                    @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                    public void onFailure(int i) {
                        CJPayCallBackCenter.getInstance().setResultCode(i).setCallBackInfo(CJPayCallBackCenter.getInstance().getPayResult().getCallBackInfo());
                    }

                    @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                    public void onCancel(int i) {
                        CJPayCallBackCenter.getInstance().setResultCode(i).setCallBackInfo(CJPayCallBackCenter.getInstance().getPayResult().getCallBackInfo());
                    }

                    @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                    public void onShowErrorInfo(Context context, String str2) {
                        CJPayBasicUtils.displayToastInternal((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str2, -1);
                    }

                    @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                    public void onDisplayCMBEnterToast(Context context, String str2) {
                        CJPayBasicUtils.displayToast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str2);
                    }
                }, new ICJPayBasisPaymentService.OnResultCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.2
                    final /* synthetic */ CJJSBModule this$0;
                    final /* synthetic */ d val$bridgeContext;

                    {
                        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$bridgeContext = dVar3;
                    }

                    @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnResultCallback
                    public void onResult(JSONObject jSONObject3) {
                        this.val$bridgeContext.a(b.a.a(jSONObject3));
                    }
                });
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("data", str);
        ReportUtils.uploadLog("ttcjpay.pay", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.goMerchant")
    public void goMerchant(@BridgeParam("service") String str, @BridgeParam("data") String str2, @BridgeParam("response") String str3, @BridgeParam("sign") String str4, @BridgeParam("sign_type") String str5) {
        if (!a.a(str)) {
            if ("60".equals(str) && !TextUtils.isEmpty(str2)) {
                try {
                    String optString = new JSONObject(str2).optString(NotificationCompat.CATEGORY_STATUS);
                    char c2 = 65535;
                    switch (optString.hashCode()) {
                        case -1149187101:
                            if (optString.equals("SUCCESS")) {
                                c2 = 7;
                                break;
                            }
                            break;
                        case -1015328406:
                            if (optString.equals("REVIEWING")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case -617110186:
                            if (optString.equals("REEXCHANGE")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case -595928767:
                            if (optString.equals("TIMEOUT")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 2150174:
                            if (optString.equals("FAIL")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 2252048:
                            if (optString.equals("INIT")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 907287315:
                            if (optString.equals("PROCESSING")) {
                                c2 = 6;
                                break;
                            }
                            break;
                        case 1990776172:
                            if (optString.equals("CLOSED")) {
                                c2 = 1;
                                break;
                            }
                            break;
                    }
                    switch (c2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_FAILED);
                            break;
                        case 5:
                        case 6:
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_PROCESSING);
                            break;
                        case 7:
                            CJPayCallBackCenter.getInstance().setResultCode(200);
                            break;
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        } else {
            HashMap hashMap = new HashMap();
            hashMap.put("response", str3);
            hashMap.put("sign", str4);
            hashMap.put("sign_type", str5);
            setCallBackInfo(hashMap);
        }
        ((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite")).setDisableH5History(true);
        ((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite")).onBackPressed();
        HashMap hashMap2 = new HashMap();
        hashMap2.put(NotificationCompat.CATEGORY_SERVICE, str);
        hashMap2.put("data", str2);
        hashMap2.put("response", str3);
        hashMap2.put("sign", str4);
        hashMap2.put("sign_type", str5);
        ReportUtils.uploadLog("ttcjpay.goMerchant", hashMap2, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.showLoading")
    public void showLoading() {
        this.jsbModuleView.showLoadingView();
        ReportUtils.uploadLog("ttcjpay.showLoading", null, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.hideLoading")
    public void hideLoading() {
        this.jsbModuleView.hideLoadingView();
        ReportUtils.uploadLog("ttcjpay.hideLoading", null, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.openPage")
    public void openPage(@BridgeParam("goto_type") String str, @BridgeParam("url") String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            CJPayOpenPageUtils.openPage(this.context, str, str2, this.jsbModuleView.getHostInfo());
        }
        HashMap hashMap = new HashMap();
        hashMap.put("goto_type", str);
        hashMap.put("url", str2);
        ReportUtils.uploadLog("ttcjpay.openPage", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.isAppInstalled")
    public void getAppIsInstalled(@BridgeContext d dVar, @BridgeParam("open_url") String str) {
        String str2;
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals("weixin://", str)) {
                str2 = "com.tencent.mm";
            } else {
                str2 = TextUtils.equals("cmbmobilebank://", str) ? "cmb.pb" : "com.eg.android.AlipayGphone";
            }
            boolean checkAppInstalled = CJPayBasicUtils.checkAppInstalled(this.context, str2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("installed", checkAppInstalled ? 1 : 0);
                dVar2.a(b.a.a(jSONObject));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            dVar2.a(b.a.a());
        }
        HashMap hashMap = new HashMap();
        hashMap.put("open_url", str);
        ReportUtils.uploadLog("ttcjpay.isAppInstalled", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.checkAppInstalled")
    public void checkAppInstalled(@BridgeContext d dVar, @BridgeParam("open_url") String str) {
        String str2;
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals("weixin://", str)) {
                str2 = "com.tencent.mm";
            } else {
                str2 = TextUtils.equals("cmbmobilebank://", str) ? "cmb.pb" : "com.eg.android.AlipayGphone";
            }
            boolean checkAppInstalled = CJPayBasicUtils.checkAppInstalled(this.context, str2);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("installed", checkAppInstalled ? 1 : 0);
                dVar2.a(b.a.a(jSONObject));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            dVar2.a(b.a.a());
        }
        HashMap hashMap = new HashMap();
        hashMap.put("open_url", str);
        ReportUtils.uploadLog("ttcjpay.checkAppInstalled", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.openAppByScheme")
    private void openAppByScheme(@BridgeContext d dVar, @BridgeParam("app_scheme") String str) {
        try {
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            intent.setAction("android.intent.action.VIEW");
            ZeusTransformUtils.startActivity(this.context, intent, "com.byted.broadcast.lite");
        } catch (Exception unused) {
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_scheme", str);
        ReportUtils.uploadLog("ttcjpay.openAppByScheme", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.disableHistory")
    public void setDisableHistory() {
        this.jsbModuleView.disableHistory();
        ReportUtils.uploadLog("ttcjpay.disableHistory", null, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.sendNotification")
    public void executeSendNotification(@BridgeParam("data") String str, @BridgeParam("type") String str2) {
        EventManager.INSTANCE.notify(new CJPayWebViewNotificationEvent(str, str2));
        if (CJPayCallBackCenter.getInstance().getH5NotificationCallback() != null) {
            CJPayCallBackCenter.getInstance().getH5NotificationCallback().onNotification(str, str2);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("data", str);
        hashMap.put("type", str2);
        ReportUtils.uploadLog("ttcjpay.sendNotification", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.close")
    public void closeCurrentActivity(@BridgeParam("disable_animation") int i) {
        this.jsbModuleView.closeWebView(i);
        if (CallbackUtils.getRealNamePasswordCallback() != null) {
            CallbackUtils.getRealNamePasswordCallback().onSetPasswordResult(TTCJPayRealNamePasswordCallback.PasswordResult.SET_PASSWORD_CANCEL);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("disable_animation", String.valueOf(i));
        ReportUtils.uploadLog("ttcjpay.close", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.sendLog")
    public void sendLog(@BridgeParam("event") String str, @BridgeParam("params") String str2) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (TextUtils.equals(str, EXPOSURE_LIBRA_EXPERIMENT) && jSONObject.has(LIBRA_EXPERIMENT_KEY)) {
                    CJPayABExperimentUtils.exposureWithKey(jSONObject.get(LIBRA_EXPERIMENT_KEY).toString());
                    return;
                }
                CJPayCallBackCenter.getInstance().onEvent(str, jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put(NotificationCompat.CATEGORY_EVENT, str);
        hashMap.put("params", str2);
        ReportUtils.uploadLog("ttcjpay.sendLog", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.abTest")
    public void getABTest(@BridgeContext d dVar, @BridgeParam("ab_setting_key") String str) {
        Object obj;
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        try {
            Map<String, Object> aLLExperimentWithoutExposure = CJPayABExperimentKeys.INSTANCE.getALLExperimentWithoutExposure();
            if (aLLExperimentWithoutExposure != null && aLLExperimentWithoutExposure.size() > 0 && !TextUtils.isEmpty(str) && (obj = aLLExperimentWithoutExposure.get(str)) != null) {
                CJPayABExperimentUtils.exposureWithKey(str);
                jSONObject.put("ab_setting_value", obj);
            }
            if (dVar2 != null) {
                dVar2.a(b.a.a(jSONObject));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        ReportUtils.uploadLog("ttcjpay.abTest", null, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.request")
    public void request(@BridgeContext d dVar, @BridgeParam("url") String str, @BridgeParam("method") String str2, @BridgeParam("dataType") String str3, @BridgeParam("params") String str4, @BridgeParam("header") String str5) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (URLUtil.isNetworkUrl(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str4);
                JSONObject jSONObject2 = new JSONObject(str5);
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                ICJPayCallback iCJPayCallback = new ICJPayCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.3
                    final /* synthetic */ CJJSBModule this$0;
                    final /* synthetic */ d val$bridgeContext;

                    {
                        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$bridgeContext = dVar3;
                    }

                    @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
                    public void onResponse(JSONObject jSONObject3) {
                        this.val$bridgeContext.a(b.a.a(jSONObject3));
                    }

                    @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
                    public void onFailure(JSONObject jSONObject3) {
                        this.val$bridgeContext.a(b.a.a(jSONObject3));
                    }
                };
                setMapData(hashMap, jSONObject2);
                setMapData(hashMap2, jSONObject);
                hashMap.put("Cookie", CJPayParamsUtils.buildCookieStrHeaderParams());
                hashMap.put("x-from", "H5");
                if (!TextUtils.isEmpty(CJPayHostInfo.boeEnv)) {
                    hashMap.put("X-TT-ENV", CJPayHostInfo.boeEnv);
                }
                if ("get".equalsIgnoreCase(str2)) {
                    CJPayNetworkManager.get(str, hashMap, iCJPayCallback);
                } else if ("post".equalsIgnoreCase(str2)) {
                    if (TextUtils.equals("JSON", str3)) {
                        CJPayNetworkManager.postJson(str, null, hashMap, str4, iCJPayCallback);
                    } else {
                        CJPayNetworkManager.postForm(str, hashMap2, hashMap, iCJPayCallback);
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            dVar2.a(b.a.a(CJPayNetworkManager.generateFailureInfo(str)));
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("url", str);
        hashMap3.put("method", str2);
        hashMap3.put("dataType", str3);
        hashMap3.put("params", str4);
        hashMap3.put("header", str5);
        ReportUtils.uploadLog("ttcjpay.request", hashMap3, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.callHostApp")
    public void callHostApp(@BridgeContext d dVar, @BridgeParam("method") String str, @BridgeParam("data") String str2) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str)) {
            ((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite")).setHostAppCallbackContext(dVar2);
            HashMap hashMap = new HashMap();
            hashMap.put("method", str);
            if (!TextUtils.isEmpty(str2)) {
                hashMap.put("data", str2);
            }
            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_CALL_HOST_APP).setCallBackInfo(hashMap).notifyPayResult();
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("method", str);
        hashMap2.put("data", str2);
        ReportUtils.uploadLog("ttcjpay.callHostApp", hashMap2, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.notifyOrderResult")
    public void notifyOrderResult(@BridgeParam("service") String str, @BridgeParam("data") String str2, @BridgeParam("response") String str3, @BridgeParam("sign") String str4, @BridgeParam("sign_type") String str5) {
        if (!TextUtils.isEmpty(str)) {
            if ("60".equals(str) && !TextUtils.isEmpty(str2)) {
                try {
                    String optString = new JSONObject(str2).optString(NotificationCompat.CATEGORY_STATUS);
                    char c2 = 65535;
                    switch (optString.hashCode()) {
                        case -1149187101:
                            if (optString.equals("SUCCESS")) {
                                c2 = 7;
                                break;
                            }
                            break;
                        case -1015328406:
                            if (optString.equals("REVIEWING")) {
                                c2 = 5;
                                break;
                            }
                            break;
                        case -617110186:
                            if (optString.equals("REEXCHANGE")) {
                                c2 = 2;
                                break;
                            }
                            break;
                        case -595928767:
                            if (optString.equals("TIMEOUT")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 2150174:
                            if (optString.equals("FAIL")) {
                                c2 = 3;
                                break;
                            }
                            break;
                        case 2252048:
                            if (optString.equals("INIT")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 907287315:
                            if (optString.equals("PROCESSING")) {
                                c2 = 6;
                                break;
                            }
                            break;
                        case 1990776172:
                            if (optString.equals("CLOSED")) {
                                c2 = 1;
                                break;
                            }
                            break;
                    }
                    switch (c2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_FAILED);
                            break;
                        case 5:
                        case 6:
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_WITHDRAW_RESULT_PROCESSING);
                            break;
                        case 7:
                            CJPayCallBackCenter.getInstance().setResultCode(200);
                            break;
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        } else {
            HashMap hashMap = new HashMap();
            hashMap.put("response", str3);
            hashMap.put("sign", str4);
            hashMap.put("sign_type", str5);
            setCallBackInfo(hashMap);
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(NotificationCompat.CATEGORY_SERVICE, str);
        hashMap2.put("data", str2);
        hashMap2.put("response", str3);
        hashMap2.put("sign", str4);
        hashMap2.put("sign_type", str5);
        ReportUtils.uploadLog("ttcjpay.notifyOrderResult", hashMap2, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.encrypt")
    public void executeEncrypt(@BridgeContext d dVar, @BridgeParam("data") String str, @BridgeParam("public_key") String str2) {
        new Handler(Looper.getMainLooper()).post(new Runnable(this, str, str2, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite")) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.4
            final /* synthetic */ CJJSBModule this$0;
            final /* synthetic */ d val$bridgeContext;
            final /* synthetic */ String val$data;
            final /* synthetic */ String val$publicKey;

            {
                d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(r6, d.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$bridgeContext = dVar2;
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
                String str3 = "";
                String replaceAll = a2.replace('+', '-').replace('/', '_').replaceAll("=", "");
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                try {
                    if (iArr[0] != Tfcc.a.VXERR_OK.a()) {
                        i = iArr[0];
                    }
                    jSONObject.put("code", i);
                    JSONObject jSONObject2 = new JSONObject();
                    if (!TextUtils.isEmpty(replaceAll)) {
                        str3 = replaceAll;
                    }
                    jSONObject2.put("value", str3);
                    jSONObject.put("data", jSONObject2);
                    this.val$bridgeContext.a(b.a.a(jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
        ReportUtils.uploadLog("ttcjpay.encrypt", new HashMap(), this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.decrypt")
    public void executeDecrypt(@BridgeContext d dVar, @BridgeParam("data") String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable(this, str, (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite")) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.5
            final /* synthetic */ CJJSBModule this$0;
            final /* synthetic */ d val$bridgeContext;
            final /* synthetic */ String val$data;

            {
                d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(r5, d.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$bridgeContext = dVar2;
            }

            @Override // java.lang.Runnable
            public void run() {
                int[] iArr = new int[1];
                if (TextUtils.isEmpty(this.val$data)) {
                    return;
                }
                String str2 = "";
                String b2 = new Tfcc().b(new String(CJPayBasicUtils.getTfccKey()), this.val$data.replace('-', '+').replace('_', '/').replaceAll("", "="), iArr);
                if (TextUtils.isEmpty(b2)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                try {
                    if (iArr[0] != Tfcc.a.VXERR_OK.a()) {
                        i = iArr[0];
                    }
                    jSONObject.put("code", i);
                    JSONObject jSONObject2 = new JSONObject();
                    if (!TextUtils.isEmpty(b2)) {
                        str2 = b2;
                    }
                    jSONObject2.put("value", str2);
                    jSONObject.put("data", jSONObject2);
                    this.val$bridgeContext.a(b.a.a(jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
        ReportUtils.uploadLog("ttcjpay.decrypt", new HashMap(), this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.login")
    public void loginFailure(@BridgeContext d dVar) {
        this.jsbModuleView.loginFailure((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
        CJPayCallBackCenter.getInstance().setResultCode(108).notifyPayResult();
        ReportUtils.uploadLog("ttcjpay.login", null, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.goSettings")
    public void goSettings() {
        ZeusTransformUtils.startActivity(this.context, new Intent("android.settings.SETTINGS"), "com.byted.broadcast.lite");
    }

    @BridgeMethod("ttcjpay.payInfo")
    public void payInfo(@BridgeContext d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ICJPayIntegratedCounterService iCJPayIntegratedCounterService = (ICJPayIntegratedCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayIntegratedCounterService.class), ICJPayIntegratedCounterService.class, "com.byted.broadcast.lite");
        if (iCJPayIntegratedCounterService == null) {
            return;
        }
        CJPayProcessInfoBean processInfo = iCJPayIntegratedCounterService.getProcessInfo();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("process_id", processInfo.processId);
            jSONObject.put("create_time", processInfo.createTime);
            jSONObject.put("process_info", Base64.encodeToString(processInfo.processInfo.getBytes(), 10));
            if (dVar2 != null) {
                dVar2.a(b.a.a(jSONObject));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        ReportUtils.uploadLog("ttcjpay.payInfo", null, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.requestWXH5Payment")
    public void requestWXH5Payment(@BridgeContext d dVar, @BridgeParam("url") String str, @BridgeParam("referer") String str2) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("&redirect_url=");
            sb.append(URLEncoder.encode(str2 + CJPayH5Activity.CJ_PAY_REFERER_SUFFIX_FOR_JSB));
            String sb2 = sb.toString();
            ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
            if (iCJPayH5Service != null) {
                iCJPayH5Service.startH5(new H5ParamBuilder().setContext(this.context).setUrl(sb2).setNeedTransparentActivity(true).setScreenType(0).setReferer(str2).setHideWebView(true).setNavigationBarColor("").setHostInfo(CJPayHostInfo.toJson(this.jsbModuleView.getHostInfo())));
            }
            ((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite")).mReqWxPayCallbackContext = dVar2;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put("referer", str2);
        ReportUtils.uploadLog("ttcjpay.requestWXH5Payment", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.supportFile")
    public void supportFile(@BridgeContext d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        dVar2.a(b.a.a(jSONObject));
        ReportUtils.uploadLog("ttcjpay.supportFile", null, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.setTitle")
    public void setWebViewText(@BridgeContext d dVar, @BridgeParam("title") String str, @BridgeParam("subTitle") String str2) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        Map<String, String> updateWebviewTitle = this.jsbModuleView.updateWebviewTitle(str, str2);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", updateWebviewTitle.get("code"));
            jSONObject.put("message", updateWebviewTitle.get("message"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        dVar2.a(b.a.a(jSONObject));
        HashMap hashMap = new HashMap();
        hashMap.put("title", str);
        hashMap.put("subTitle", str2);
        ReportUtils.uploadLog("ttcjpay.setTitle", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.authAlipay")
    public void authAlipay(@BridgeContext d dVar, @BridgeParam("infoStr") String str) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        Log.e("authAlipay", "jsb call authAlipay");
        if (CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class) != null && !TextUtils.isEmpty(str)) {
            ((ICJPayAlipayAuthService) ZeusTransformUtils.preCheckCast((ICJPayAlipayAuthService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAlipayAuthService.class, "com.byted.broadcast.lite"), ICJPayAlipayAuthService.class, "com.byted.broadcast.lite")).authAlipay((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), str, true, new TTCJPayAlipayAuthCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.6
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback
                public void onAuthResult(Map<String, String> map) {
                    Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
                    JSONObject jSONObject = new JSONObject();
                    try {
                        Iterator it = map2.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                            jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
                        }
                        Log.e("authAlipay", "jsb result: " + jSONObject.toString());
                        this.val$bridgeContext.a(b.a.a(jSONObject));
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Log.e("authAlipay", "jsb failed");
                        this.val$bridgeContext.a(b.a.a());
                    }
                }
            });
        } else {
            Log.e("authAlipay", "jsb can't trigger");
            dVar2.a(b.a.a());
        }
        HashMap hashMap = new HashMap();
        hashMap.put("infoStr", str);
        ReportUtils.uploadLog("ttcjpay.authAlipay", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.showToast")
    public void showToast(@BridgeContext d dVar, @BridgeParam("message") String str) {
        CJPayBasicUtils.displayToast(this.context, str);
        HashMap hashMap = new HashMap();
        hashMap.put("message", str);
        ReportUtils.uploadLog("ttcjpay.showToast", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.goRecharge")
    public void goRecharge(@BridgeContext d dVar, @BridgeParam("params") String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                HashMap hashMap = new HashMap();
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    hashMap.put(str2, jSONObject.optString(str2));
                }
                CJPayHostInfo copy = CJPayHostInfo.copy(this.jsbModuleView.getHostInfo());
                copy.setRequestParams(hashMap);
                if (this.context != null && copy.getRequestParams() != null && copy.getRiskInfoParams() != null) {
                    ICJPayRechargeService iCJPayRechargeService = (ICJPayRechargeService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayRechargeService.class), ICJPayRechargeService.class, "com.byted.broadcast.lite");
                    if (iCJPayRechargeService != null) {
                        iCJPayRechargeService.startCJPayRechargeActivity(this.context, CJPayHostInfo.toJson(copy));
                    }
                }
                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("params", str);
        ReportUtils.uploadLog("ttcjpay.goRecharge", hashMap2, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.goWithdraw")
    public void goWithdraw(@BridgeContext d dVar, @BridgeParam("params") String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                HashMap hashMap = new HashMap();
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    hashMap.put(str2, jSONObject.optString(str2));
                }
                CJPayHostInfo copy = CJPayHostInfo.copy(this.jsbModuleView.getHostInfo());
                copy.setRequestParams(hashMap);
                if (this.context != null && copy.getRequestParams() != null && copy.getRiskInfoParams() != null) {
                    ICJPayWithdrawService iCJPayWithdrawService = (ICJPayWithdrawService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayWithdrawService.class), ICJPayWithdrawService.class, "com.byted.broadcast.lite");
                    if (iCJPayWithdrawService != null) {
                        iCJPayWithdrawService.startCJPayWithdrawActivity(this.context, CJPayHostInfo.toJson(copy));
                    }
                }
                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("params", str);
        ReportUtils.uploadLog("ttcjpay.goWithdraw", hashMap2, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.goMyBankCard")
    public void goMyBankCard(@BridgeContext d dVar, @BridgeParam("params") String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                HashMap hashMap = new HashMap();
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    hashMap.put(str2, jSONObject.optString(str2));
                }
                CJPayHostInfo copy = CJPayHostInfo.copy(this.jsbModuleView.getHostInfo());
                copy.setRequestParams(hashMap);
                if (this.context != null && copy.getRequestParams() != null && copy.getRiskInfoParams() != null) {
                    ICJPayFrontMyBankCardService iCJPayFrontMyBankCardService = (ICJPayFrontMyBankCardService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFrontMyBankCardService.class), ICJPayFrontMyBankCardService.class, "com.byted.broadcast.lite");
                    if (iCJPayFrontMyBankCardService != null) {
                        iCJPayFrontMyBankCardService.startFrontMyBankCard(this.context, CJPayHostInfo.toJson(copy));
                    }
                }
                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("params", str);
        ReportUtils.uploadLog("ttcjpay.goMyBankCard", hashMap2, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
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

    private String getStatusHeightWithJson(int i) {
        try {
            Activity activity = this.context;
            if (activity == null) {
                return "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("statusbar_height", (int) (CJPayImmersedStatusBarUtils.getStatusBarHeight(activity) / ZeusTransformUtils.getResources(activity, "com.byted.broadcast.lite").getDisplayMetrics().density));
            return getSafeUrlBase64(Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private StringBuilder appendCommonParamsToUrl(String str, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(!str.contains("?") ? "?fullpage=" : "&fullpage=");
        sb.append(i);
        sb.append("&device_info=");
        sb.append(getStatusHeightWithJson(i));
        return sb;
    }

    private String getSafeUrlBase64(String str) {
        return !TextUtils.isEmpty(str) ? str.replace('+', '-').replace('/', '_').replaceAll("=", "") : str;
    }

    private void setMapData(Map<String, String> map, JSONObject jSONObject) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (jSONObject == null || map2 == null) {
            return;
        }
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                map2.put(str, jSONObject.optString(str));
            }
        } catch (Exception unused) {
        }
    }

    @BridgeMethod("ttcjpay.switchBioPaymentState")
    public void switchBioPaymentState(@BridgeContext d dVar, @BridgeParam("appId") String str, @BridgeParam("signType") String str2, @BridgeParam("sign") String str3, @BridgeParam("uid") String str4, @BridgeParam("merchantId") String str5, @BridgeParam("did") String str6, @BridgeParam("timestamp") String str7, @BridgeParam("open") String str8) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ICJPayFingerprintService iCJPayFingerprintService = (ICJPayFingerprintService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFingerprintService.class), ICJPayFingerprintService.class, "com.byted.broadcast.lite");
        if (iCJPayFingerprintService != null) {
            CJPayHostInfo copy = CJPayHostInfo.copy(this.jsbModuleView.getHostInfo());
            copy.merchantId = str5;
            copy.appId = str;
            if (!TextUtils.isEmpty(str4)) {
                CJPayHostInfo.uid = str4;
            }
            if (!TextUtils.isEmpty(str6)) {
                CJPayHostInfo.did = str6;
            }
            ICJPayFingerprintSwitchCallback iCJPayFingerprintSwitchCallback = new ICJPayFingerprintSwitchCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.7
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayFingerprintSwitchCallback
                public void onResult(boolean z, boolean z2, String str9, int i) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("code", z ? "0" : "1");
                        jSONObject.put("bioPaymentState", z2 ? "1" : "0");
                        jSONObject.put("style", i);
                        if (z) {
                            if (z2) {
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.this$0.context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_enable_succeeded_tips, "string", "cj_pay_fingerprint_enable_succeeded_tips")));
                            } else {
                                jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.this$0.context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_disable_succeeded, "string", "cj_pay_fingerprint_disable_succeeded")));
                            }
                        } else if (!TextUtils.isEmpty(str9)) {
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str9);
                        } else if (!z2) {
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.this$0.context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_enable_failed, "string", "cj_pay_fingerprint_enable_failed")));
                        } else {
                            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, this.this$0.context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_fingerprint_disable_failed, "string", "cj_pay_fingerprint_disable_failed")));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    this.val$bridgeContext.a(b.a.a(jSONObject));
                }
            };
            if ("1".equals(str8)) {
                iCJPayFingerprintService.openFingerprint((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), str4, iCJPayFingerprintSwitchCallback, CJPayHostInfo.toJson(copy));
            } else {
                iCJPayFingerprintService.closeFingerprint((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), str4, iCJPayFingerprintSwitchCallback);
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put(CJOuterPayManager.KEY_APP_ID, str);
        hashMap.put("signType", str2);
        hashMap.put("sign", str3);
        hashMap.put("uid", str4);
        hashMap.put("merchantId", str5);
        hashMap.put("did", str6);
        hashMap.put("timestamp", str7);
        hashMap.put("open", str8);
        ReportUtils.uploadLog("ttcjpay.switchBioPaymentState", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.bioPaymentShowState")
    public void bioPaymentShowState(@BridgeContext d dVar, @BridgeParam("appId") String str, @BridgeParam("signType") String str2, @BridgeParam("sign") String str3, @BridgeParam("uid") String str4, @BridgeParam("merchantId") String str5, @BridgeParam("did") String str6, @BridgeParam("timestamp") String str7) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ICJPayFingerprintService iCJPayFingerprintService = (ICJPayFingerprintService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFingerprintService.class), ICJPayFingerprintService.class, "com.byted.broadcast.lite");
        if (iCJPayFingerprintService != null) {
            CJPayHostInfo copy = CJPayHostInfo.copy(this.jsbModuleView.getHostInfo());
            copy.merchantId = str5;
            copy.appId = str;
            if (!TextUtils.isEmpty(str4)) {
                CJPayHostInfo.uid = str4;
            }
            if (!TextUtils.isEmpty(str6)) {
                CJPayHostInfo.did = str6;
            }
            iCJPayFingerprintService.queryFingerprintState((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), str4, new ICJPayFingerprintStateCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.8
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayFingerprintStateCallback
                public void onGetState(boolean z) {
                    String str8 = "1";
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("show", "1");
                        if (!z) {
                            str8 = "0";
                        }
                        jSONObject.put("open", str8);
                        jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, "");
                        jSONObject.put("bioType", "2");
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    this.val$bridgeContext.a(b.a.a(jSONObject));
                }
            }, CJPayHostInfo.toJson(copy));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(CJOuterPayManager.KEY_APP_ID, str);
        hashMap.put("signType", str2);
        hashMap.put("sign", str3);
        hashMap.put("uid", str4);
        hashMap.put("merchantId", str5);
        hashMap.put("did", str6);
        hashMap.put("timestamp", str7);
        ReportUtils.uploadLog("ttcjpay.bioPaymentShowState", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.prefetchData")
    public void prefetchData(@BridgeContext d dVar, @BridgeParam("path") String str) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ((CJPayH5Activity) ZeusTransformUtils.preCheckCast((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite"), CJPayH5Activity.class, "com.byted.broadcast.lite")).setPrefetchDataKey(CJPayPreFetchDataManager.TYPE_WEB + str);
        Uri parse = Uri.parse(((CJPayH5Activity) ZeusTransformUtils.preCheckCast((CJPayH5Activity) ZeusTransformUtils.preCheckCast(this.context, CJPayH5Activity.class, "com.byted.broadcast.lite"), CJPayH5Activity.class, "com.byted.broadcast.lite")).getUrl());
        if (!TextUtils.isEmpty(parse.getHost())) {
            CJPayPreFetchDataManager.getDataFromMemory(CJPayPreFetchDataManager.TYPE_WEB, str, parse.getHost(), new IGetDataCallback(this, dVar2, str) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.9
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;
                final /* synthetic */ String val$path;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                    this.val$path = str;
                }

                @Override // com.android.ttcjpaysdk.base.h5.utils.IGetDataCallback
                public void onGetData(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        this.val$bridgeContext.a(b.a.a(CJPayNetworkManager.generateFailureInfo(this.val$path)));
                    } else {
                        this.val$bridgeContext.a(b.a.a(jSONObject));
                    }
                }
            });
        }
        HashMap hashMap = new HashMap();
        hashMap.put("path", str);
        ReportUtils.uploadLog("ttcjpay.prefetchData", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.ocr")
    public void doOCR(@BridgeContext d dVar, @BridgeParam("type") String str, @BridgeParam("merchant_id") String str2, @BridgeParam("app_id") String str3, @BridgeParam("rule") String str4, @BridgeParam("track_base_param") String str5) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if ("card".equals(str)) {
            ocrForCard(dVar2, str2, str3, str4, str5);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("type", str);
        hashMap.put("merchant_id", str2);
        hashMap.put("app_id", str3);
        hashMap.put("rule", str4);
        hashMap.put("track_base_param", str5);
        ReportUtils.uploadLog("ttcjpay.ocr", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    private void ocrForCard(d dVar, String str, String str2, String str3, String str4) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ICJPayOCRService iCJPayOCRService = (ICJPayOCRService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayOCRService.class), ICJPayOCRService.class, "com.byted.broadcast.lite");
        if (iCJPayOCRService == null) {
            return;
        }
        Map<String, String> riskInfoParams = this.jsbModuleView.getHostInfo() != null ? this.jsbModuleView.getHostInfo().getRiskInfoParams() : null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("risk_str", new JSONObject(riskInfoParams));
            iCJPayOCRService.startOCR(this.context, str, str2, str3, str4, jSONObject.toString(), CJPayHostInfo.toJson(this.jsbModuleView.getHostInfo()), new ICJPayServiceRetCallBack(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.10
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack
                public void onResult(String str5, byte[] bArr) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str5);
                        String optString = jSONObject2.optString("type");
                        String optString2 = jSONObject2.optString("result");
                        String optString3 = jSONObject2.optString("cropped_img");
                        int optInt = jSONObject2.optInt("card_input_type");
                        JSONObject jSONObject3 = new JSONObject();
                        if ("0".equals(optString)) {
                            jSONObject3.put("code", 0);
                            jSONObject3.put("data", optString2);
                            jSONObject3.put("cropped_img", optString3);
                            jSONObject3.put("type", optInt);
                            this.val$bridgeContext.a(b.a.a(jSONObject3));
                        } else if ("1".equals(optString)) {
                            jSONObject3.put("code", 1);
                            jSONObject3.put("type", optInt);
                            this.val$bridgeContext.a(b.a.a(jSONObject3));
                        } else if ("2".equals(optString)) {
                            jSONObject3.put("code", 2);
                            jSONObject3.put("type", optInt);
                            this.val$bridgeContext.a(b.a.a(jSONObject3));
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @BridgeMethod("ttcjpay.sendMonitor")
    public void sendMonitor(@BridgeContext d dVar, @BridgeParam("event") String str, @BridgeParam("params") String str2, @BridgeParam("category") String str3, @BridgeParam("metric") String str4) {
        try {
            CJPayCallBackCenter.getInstance().onMonitor(str, new JSONObject(str3));
        } catch (Exception unused) {
        }
        HashMap hashMap = new HashMap();
        hashMap.put(NotificationCompat.CATEGORY_EVENT, str);
        hashMap.put("params", str2);
        hashMap.put("category", str3);
        hashMap.put("metric", str4);
        ReportUtils.uploadLog("ttcjpay.sendMonitor", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.faceVerification")
    public void faceVerification(@BridgeContext d dVar, @BridgeParam("scene") String str, @BridgeParam("ticket") String str2, @BridgeParam("mode") String str3, @BridgeParam("cert_app_id") String str4) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        hashMap.put("scene", str);
        hashMap.put("ticket", str2);
        hashMap.put("mode", str3);
        hashMap.put("cert_app_id", str4);
        CJPayCallBackCenter.getInstance().doFaceLive((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), hashMap, new TTCJPayDoFaceLive.TTCJPayFaceLiveCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.11
            final /* synthetic */ CJJSBModule this$0;
            final /* synthetic */ d val$bridgeContext;

            {
                d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$bridgeContext = dVar3;
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.TTCJPayFaceLiveCallback
            public void onResult(JSONObject jSONObject) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    int optInt = jSONObject.optInt("errorCode");
                    String optString = jSONObject.optString("errorMsg");
                    jSONObject2.put("code", optInt);
                    jSONObject2.put("errMsg", optString);
                    jSONObject2.put("ticket", jSONObject.optString("ticket"));
                    jSONObject2.put("faceData", jSONObject.has("jsonData") ? jSONObject.optJSONObject("jsonData").optString("sdk_data") : "");
                    HashMap hashMap2 = new HashMap();
                    hashMap2.put("code", String.valueOf(optInt));
                    hashMap2.put("errMsg", optString);
                    ReportUtils.uploadLog("face_check_result", hashMap2, this.this$0.jsbModuleView.getMerchantId(), this.this$0.jsbModuleView.getAppId());
                } catch (Exception unused) {
                }
                this.val$bridgeContext.a(b.a.a(jSONObject2));
            }
        });
        ReportUtils.uploadLog("ttcjpay.faceVerification", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.loginAPI")
    public void loginAPI(@BridgeContext d dVar, @BridgeParam("merchant_id") String str, @BridgeParam("app_id") String str2, @BridgeParam("tagAid") String str3, @BridgeParam("loginMode") String str4, @BridgeParam("loginExt") String str5, @BridgeParam("track_base_params") String str6) {
        String str7;
        String str8 = "";
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        try {
            JSONObject jSONObject = new JSONObject(str6);
            str7 = jSONObject.optString("page", "");
            try {
                str8 = jSONObject.optString("tag", "");
            } catch (JSONException unused) {
            }
        } catch (JSONException unused2) {
            str7 = "";
        }
        String str9 = str8;
        String str10 = str7;
        ICJPayLoginService iCJPayLoginService = (ICJPayLoginService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayLoginService.class), ICJPayLoginService.class, "com.byted.broadcast.lite");
        if (iCJPayLoginService == null) {
            return;
        }
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || str5 == null) {
            iCJPayLoginService.senselessCheckAndLogin(this.context, str, str2, CJPayHostInfo.did, CJPayHostInfo.aid, str10, "H5", str9, new ITTCJPayCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.12
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                public void onResponse(JSONObject jSONObject2) {
                    this.val$bridgeContext.a(b.a.a(jSONObject2));
                }

                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                public void onFailure(JSONObject jSONObject2) {
                    this.val$bridgeContext.a(b.a.a());
                }
            });
        } else {
            iCJPayLoginService.senselessLogin(this.context, str, str2, CJPayHostInfo.did, CJPayHostInfo.aid, str3, str4, str5, str10, "H5", str9, new ITTCJPayCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.13
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                public void onResponse(JSONObject jSONObject2) {
                    this.val$bridgeContext.a(b.a.a(jSONObject2));
                }

                @Override // com.android.ttcjpaysdk.network.ITTCJPayCallback
                public void onFailure(JSONObject jSONObject2) {
                    this.val$bridgeContext.a(b.a.a());
                }
            });
        }
        HashMap hashMap = new HashMap();
        hashMap.put("merchant_id", str);
        hashMap.put("app_id", str2);
        hashMap.put("tagAid", str3);
        hashMap.put("loginMode", str4);
        hashMap.put("loginExt", str5);
        hashMap.put("track_base_params", str6);
        ReportUtils.uploadLog("ttcjpay.loginAPI", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.CJAuth")
    public void authRealName(@BridgeContext d dVar, @BridgeParam("app_id") String str, @BridgeParam("merchant_id") String str2, @BridgeParam("log_data") String str3, @BridgeParam("theme") String str4, @BridgeParam("scene") String str5, @BridgeParam("style") String str6) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (CJPayServiceManager.getInstance().getIService(ICJPayRealNameAuthService.class) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("merchantId", str2).put(CJOuterPayManager.KEY_APP_ID, str).put("theme", str4).put("scene", str5).put("style", str6);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            CJPayHostInfo copy = CJPayHostInfo.copy(this.jsbModuleView.getHostInfo());
            copy.merchantId = str2;
            copy.appId = str;
            ((ICJPayRealNameAuthService) ZeusTransformUtils.preCheckCast((ICJPayRealNameAuthService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayRealNameAuthService.class), ICJPayRealNameAuthService.class, "com.byted.broadcast.lite"), ICJPayRealNameAuthService.class, "com.byted.broadcast.lite")).startCJPayRealNameAuthActivity((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), jSONObject.toString(), str3, new TTCJPayRealNameAuthCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.14
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayRealNameAuthCallback
                public void onAuthResult(TTCJPayRealNameAuthCallback.AuthResult authResult) {
                    int i;
                    switch (AnonymousClass21.$SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult[authResult.ordinal()]) {
                        case 1:
                            i = 0;
                            break;
                        case 2:
                            i = 1;
                            break;
                        case 3:
                            i = 2;
                            break;
                        case 4:
                            i = 3;
                            break;
                        case 5:
                            i = 4;
                            break;
                        case 6:
                            i = 5;
                            break;
                        case 7:
                            i = 6;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("code", i);
                        this.val$bridgeContext.a(b.a.a(jSONObject2));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.val$bridgeContext.a(b.a.a());
                    }
                }
            }, CJPayHostInfo.toJson(copy));
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_id", str);
        hashMap.put("merchant_id", str2);
        hashMap.put("log_data", str3);
        hashMap.put("theme", str4);
        hashMap.put("scene", str5);
        ReportUtils.uploadLog("ttcjpay.CJAuth", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    /* renamed from: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule$21, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass21 {
        static final /* synthetic */ int[] $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult;

        static {
            int[] iArr = new int[TTCJPayRealNameAuthCallback.AuthResult.values().length];
            $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult = iArr;
            try {
                iArr[TTCJPayRealNameAuthCallback.AuthResult.AUTH_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult[TTCJPayRealNameAuthCallback.AuthResult.AUTH_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult[TTCJPayRealNameAuthCallback.AuthResult.AUTH_CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult[TTCJPayRealNameAuthCallback.AuthResult.LOGOUT_ACCOUNT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult[TTCJPayRealNameAuthCallback.AuthResult.AUTHORIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult[TTCJPayRealNameAuthCallback.AuthResult.WITHOUT_REAL_NAME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$android$ttcjpaysdk$ttcjpayapi$TTCJPayRealNameAuthCallback$AuthResult[TTCJPayRealNameAuthCallback.AuthResult.QUERY_AUTH_INFO_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @BridgeMethod("ttcjpay.ttpay")
    public void pay(@BridgeContext d dVar, @BridgeParam("sdk_info") String str, @BridgeParam("ext") String str2, @BridgeParam("service") int i, @BridgeParam("sub_way") String str3, @BridgeParam("referer") String str4) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (CJPayCallBackCenter.getInstance().getGeneralPay() != null) {
            CJPayCallBackCenter.getInstance().getGeneralPay().pay((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), str, i, str3, str4, str2, IGeneralPay.FromH5, CJPayHostInfo.copy(this.jsbModuleView.getHostInfo()), new IGeneralPay.IGeneralPayCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.15
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay.IGeneralPayCallback
                public void onResult(int i2, String str5) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", i2);
                        jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str5);
                        this.val$bridgeContext.a(b.a.a(jSONObject));
                    } catch (Exception unused) {
                        this.val$bridgeContext.a(b.a.a());
                    }
                    CJPayCallBackCenter.getInstance().releaseAll();
                }
            });
        }
    }

    @BridgeMethod("ttcjpay.getPhoneInfo")
    public void getPhoneInfo(@BridgeContext d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ITTCJPayPhoneCarrierService phoneCarrierService = CJPayCallBackCenter.getInstance().getPhoneCarrierService();
        String[] strArr = {""};
        if (phoneCarrierService != null) {
            String currentPhoneCarrier = phoneCarrierService.getCurrentPhoneCarrier();
            if (!TextUtils.isEmpty(currentPhoneCarrier)) {
                phoneCarrierService.getMaskedPhoneInfo(new OnTTCJPayMaskedPhoneResult(this, strArr, phoneCarrierService, dVar2, currentPhoneCarrier) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.16
                    final /* synthetic */ CJJSBModule this$0;
                    final /* synthetic */ d val$bridgeContext;
                    final /* synthetic */ String val$finalCurrentCarrier;
                    final /* synthetic */ String[] val$maskPhone;
                    final /* synthetic */ ITTCJPayPhoneCarrierService val$service;

                    {
                        ITTCJPayPhoneCarrierService iTTCJPayPhoneCarrierService = (ITTCJPayPhoneCarrierService) ZeusTransformUtils.wrapperContextForParams(phoneCarrierService, ITTCJPayPhoneCarrierService.class, "com.byted.broadcast.lite");
                        d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$service = iTTCJPayPhoneCarrierService;
                        this.val$bridgeContext = dVar3;
                        this.val$finalCurrentCarrier = currentPhoneCarrier;
                    }

                    @Override // com.android.ttcjpaysdk.ttcjpayapi.OnTTCJPayMaskedPhoneResult
                    public void onResult(String str, String str2, String str3) {
                        if (!TextUtils.isEmpty(str)) {
                            this.val$maskPhone[0] = str;
                            this.val$service.getAuthToken(new OnTTCJPayAuthTokenResult() { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.16.1
                                @Override // com.android.ttcjpaysdk.ttcjpayapi.OnTTCJPayAuthTokenResult
                                public void onResult(String str4, String str5, String str6, String str7) {
                                    if (!TextUtils.isEmpty(str4)) {
                                        AnonymousClass16.this.val$bridgeContext.a(b.a.a(AnonymousClass16.this.this$0.getPhoneInfo(AnonymousClass16.this.val$finalCurrentCarrier, AnonymousClass16.this.val$maskPhone[0], str4)));
                                    } else {
                                        CJJSBModule.access$100(AnonymousClass16.this.this$0, AnonymousClass16.this.val$bridgeContext);
                                    }
                                }
                            });
                        } else {
                            CJJSBModule.access$100(this.this$0, this.val$bridgeContext);
                        }
                    }
                });
            } else {
                notifyGetPhoneError(dVar2);
            }
        } else {
            notifyGetPhoneError(dVar2);
        }
        ReportUtils.uploadLog("ttcjpay.getPhoneInfo", new HashMap(), this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.blockNativeBack")
    public void blockNativeBack() {
        this.jsbModuleView.setBlockNativeBack();
        ReportUtils.uploadLog("ttcjpay.blockNativeBack", new HashMap(), this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.signAlipay")
    public void signAliPay(@BridgeContext d dVar, @BridgeParam("sign_params") String str) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ICJPayAliPaymentService iCJPayAliPaymentService = (ICJPayAliPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAliPaymentService.class, "com.byted.broadcast.lite");
        if (iCJPayAliPaymentService != null) {
            iCJPayAliPaymentService.independentSign(this.context, str, this.jsbModuleView.getAppId(), this.jsbModuleView.getMerchantId(), new ICJPayAliPaymentService.OnSignResultCallback(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.17
                final /* synthetic */ CJJSBModule this$0;
                final /* synthetic */ d val$bridgeContext;

                {
                    d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.val$bridgeContext = dVar3;
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayAliPaymentService.OnSignResultCallback
                public void onResult(int i, String str2) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", i);
                        jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
                        this.val$bridgeContext.a(b.a.a(jSONObject));
                    } catch (Exception unused) {
                        this.val$bridgeContext.a(b.a.a());
                    }
                }
            });
        }
    }

    @BridgeMethod("ttcjpay.facepp")
    public void doFaceWithKS(@BridgeContext d dVar, @BridgeParam("url") String str, @BridgeParam("return_url") String str2) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null && !TextUtils.isEmpty(str)) {
            BridgeContextManager.INSTANCE.addContext("ttcjpay.facepp", dVar2);
            HashMap hashMap = new HashMap();
            hashMap.put("return_url", str2);
            iCJPayH5Service.startH5(new H5ParamBuilder().setContext((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).setUrl(str).setTitle(this.context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_face_check, "string", "cj_pay_face_check"))).setDisableH5History(true).setEnterFrom(CJPayFinishH5ActivityEvent.ENTER_FROM_FACE_PLUS_CHECK_H5).setExtendParams(hashMap));
            return;
        }
        dVar2.a(b.a.a());
    }

    @BridgeMethod("ttcjpay.sendPageStatus")
    public void sendPageStatus(@BridgeContext d dVar, @BridgeParam("code") int i, @BridgeParam("url") String str, @BridgeParam("err_msg") String str2) {
        this.jsbModuleView.sendPageStatus(i, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject getPhoneInfo(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", "1");
            jSONObject.put("carrier", str);
            jSONObject.put("maskPhone", str2);
            jSONObject.put(CJOuterPayManager.KEY_TOKEN, str3);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private void notifyGetPhoneError(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", "0");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        dVar2.a(b.a.a(jSONObject));
    }

    public void setCallBackInfo(Map<String, String> map) {
        CJPayCallBackCenter.getInstance().setCallBackInfo((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @BridgeMethod("ttcjpay.sendDeviceInfo")
    public void sendDeviceInfo(@BridgeContext d dVar, @BridgeParam("scene") String str) {
        CJPayMSSDKManager.report(str);
        HashMap hashMap = new HashMap();
        hashMap.put("scene", str);
        ReportUtils.uploadLog("ttcjpay.sendDeviceInfo", hashMap, this.jsbModuleView.getMerchantId(), this.jsbModuleView.getAppId());
    }

    @BridgeMethod("ttcjpay.downloadFile")
    public void downloadPdfFile(@BridgeContext d dVar, @BridgeParam("download_url") String str, @BridgeParam("file_name") String str2) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        OnDownloadFileListener onDownloadFileListener = new OnDownloadFileListener(this, dVar2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.18
            final /* synthetic */ CJJSBModule this$0;
            final /* synthetic */ d val$bridgeContext;

            {
                d dVar3 = (d) ZeusTransformUtils.wrapperContextForParams(dVar2, d.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$bridgeContext = dVar3;
            }

            @Override // com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.OnDownloadFileListener
            public void onResult(final boolean z) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.18.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AnonymousClass18.this.this$0.context == null || AnonymousClass18.this.this$0.context.isFinishing()) {
                            return;
                        }
                        AnonymousClass18.this.this$0.jsbModuleView.hideLoadingView();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", z ? 0 : 1);
                            AnonymousClass18.this.val$bridgeContext.a(b.a.a(jSONObject));
                        } catch (Exception unused) {
                            AnonymousClass18.this.val$bridgeContext.a(b.a.a());
                        }
                    }
                });
            }
        };
        if (CJPayJsDomainUtils.isWhiteUrl(str)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (com.ss.android.caijing.cjpay.env.permission.a.a(this.context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    download(str, str2, onDownloadFileListener);
                    return;
                }
                String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
                com.ss.android.caijing.cjpay.env.permission.a.a().requestPermissions(this.context, 1, strArr, new String[]{""}, new a.a(this, strArr, str, str2, onDownloadFileListener) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.19
                    final /* synthetic */ CJJSBModule this$0;
                    final /* synthetic */ String val$downloadUrl;
                    final /* synthetic */ String val$fileName;
                    final /* synthetic */ OnDownloadFileListener val$listener;
                    final /* synthetic */ String[] val$neededPermissions;

                    {
                        OnDownloadFileListener onDownloadFileListener2 = (OnDownloadFileListener) ZeusTransformUtils.wrapperContextForParams(onDownloadFileListener, OnDownloadFileListener.class, "com.byted.broadcast.lite");
                        this.this$0 = this;
                        this.val$listener = onDownloadFileListener2;
                    }

                    public void onPermissionCheckCallback(int i, String[] strArr2, int[] iArr) {
                        for (int i2 = 0; i2 < this.val$neededPermissions.length; i2++) {
                            int i3 = iArr[i2];
                            if (TextUtils.equals("android.permission.WRITE_EXTERNAL_STORAGE", strArr2[i2])) {
                                if (i3 == 0) {
                                    CJJSBModule.access$200(this.this$0, this.val$downloadUrl, this.val$fileName, this.val$listener);
                                    return;
                                }
                                CJPayBasicUtils.displayToast(this.this$0.context, ZeusTransformUtils.getResources(this.this$0.context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_permission_storage_title, "string", "cj_pay_permission_storage_title")));
                            }
                        }
                    }
                });
                return;
            }
            download(str, str2, onDownloadFileListener);
            return;
        }
        dVar2.a(b.a.a(this.context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_h5_result_illegal_params, "string", "cj_pay_h5_result_illegal_params"))));
    }

    private void download(String str, String str2, OnDownloadFileListener onDownloadFileListener) {
        OnDownloadFileListener onDownloadFileListener2 = (OnDownloadFileListener) ZeusTransformUtils.wrapperContextForParams(onDownloadFileListener, OnDownloadFileListener.class, "com.byted.broadcast.lite");
        File externalFilesDir = this.context.getExternalFilesDir("protocol");
        this.jsbModuleView.showLoadingView();
        CJPayNetworkManager.downloadFile(str, new ICJPayDownloadFileCallback(this, externalFilesDir, str2, onDownloadFileListener2) { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.20
            final /* synthetic */ CJJSBModule this$0;
            final /* synthetic */ String val$fileName;
            final /* synthetic */ OnDownloadFileListener val$listener;
            final /* synthetic */ File val$saveDir;

            {
                OnDownloadFileListener onDownloadFileListener3 = (OnDownloadFileListener) ZeusTransformUtils.wrapperContextForParams(onDownloadFileListener2, OnDownloadFileListener.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$listener = onDownloadFileListener3;
            }

            @Override // com.android.ttcjpaysdk.base.network.ICJPayDownloadFileCallback
            public void onResponse(final InputStream inputStream) {
                CJPayThreadUtils.getInstance().runOnWorkThread(new Runnable() { // from class: com.android.ttcjpaysdk.base.h5.jsb.CJJSBModule.20.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String str3;
                        try {
                            byte[] readInputStream = AnonymousClass20.this.this$0.readInputStream(inputStream);
                            if (!AnonymousClass20.this.val$saveDir.exists()) {
                                AnonymousClass20.this.val$saveDir.mkdir();
                            }
                            if (AnonymousClass20.this.val$fileName.isEmpty()) {
                                str3 = System.currentTimeMillis() + "-协议.pdf";
                            } else {
                                str3 = AnonymousClass20.this.val$fileName;
                            }
                            File file = new File(AnonymousClass20.this.val$saveDir + File.separator + str3);
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            fileOutputStream.write(readInputStream);
                            fileOutputStream.close();
                            InputStream inputStream2 = inputStream;
                            if (inputStream2 != null) {
                                inputStream2.close();
                            }
                            AnonymousClass20.this.val$listener.onResult(true);
                            AnonymousClass20.this.this$0.openPDF(file);
                        } catch (Throwable unused) {
                            AnonymousClass20.this.val$listener.onResult(false);
                        }
                    }
                });
            }

            @Override // com.android.ttcjpaysdk.base.network.ICJPayDownloadFileCallback
            public void onFailure() {
                this.val$listener.onResult(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] readInputStream(InputStream inputStream) throws Exception {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPDF(File file) {
        Uri fromFile;
        if (file.exists()) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setFlags(1);
                intent.addFlags(268435456);
                intent.addCategory("android.intent.category.DEFAULT");
                if (Build.VERSION.SDK_INT >= 24) {
                    fromFile = ZeusTransformUtils.getUriForFile(this.context, this.context.getPackageName() + ".ttcjpay.fileprovider", file, "com.byted.broadcast.lite");
                } else {
                    fromFile = Uri.fromFile(file);
                }
                intent.setDataAndType(fromFile, "application/pdf");
                ZeusTransformUtils.startActivity(this.context, intent, "com.byted.broadcast.lite");
            } catch (Exception unused) {
            }
        }
    }

    @BridgeMethod("ttcjpay.chooseMedia")
    public void chooseMedia(@BridgeContext d dVar, @BridgeParam("camera_type") String str, @BridgeParam("source_type") String str2) {
        JSBMediaUtil.INSTANCE.chooseMedia((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), str, str2);
    }

    @BridgeMethod("ttcjpay.uploadMedia")
    public void uploadMedia(@BridgeContext d dVar, @BridgeParam("file_path") String str, @BridgeParam("header") String str2, @BridgeParam("params") String str3, @BridgeParam("public_key") String str4, @BridgeParam(defaultInt = Integer.MAX_VALUE, value = "compress_limit") int i, @BridgeParam("url") String str5) {
        JSBMediaUtil.INSTANCE.uploadMedia((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"), str, str2, str3, str4, i, str5);
    }
}
