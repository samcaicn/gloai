package com.android.ttcjpaysdk.base;

import android.app.Activity;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayNetworkErrorAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.ttcjpayapi.CJOuterPayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IBlockDialog;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayReleaseAll;
import com.android.ttcjpaysdk.ttcjpayapi.ICustomActionListener;
import com.android.ttcjpaysdk.ttcjpayapi.ICustomerServiceCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay;
import com.android.ttcjpaysdk.ttcjpayapi.IH5NotificationCallback;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.ITTCJPayPhoneCarrierService;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayEvent;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayMonitor;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeInterface;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayCallBackCenter {
    private static volatile CJPayCallBackCenter instance;
    private String appId;
    private IBlockDialog blockDialog;
    private ICustomActionListener customActionListener;
    private ICustomerServiceCallback customerServiceCallback;
    private TTCJPayEvent event;
    private TTCJPayDoFaceLive faceLive;
    private IGeneralPay generalPay;
    private IH5NotificationCallback h5NotificationCallback;
    private IH5PayCallback h5PayCallback;
    private TTCJPayLoadingAdapter loadingAdapter;
    private String merchantId;
    private TTCJPayMonitor monitor;
    private TTCJPayNetworkErrorAdapter networkErrorAdapter;
    private TTCJPayObserver observer;
    private TTCJPayOpenSchemeInterface openSchemeInterface;
    private TTCJPayOpenSchemeWithContextInterface openSchemeWithContextInterface;
    private CJOuterPayCallback outerPayCallback;
    private volatile TTCJPayResult payResult;
    private ITTCJPayPhoneCarrierService phoneCarrierService;
    private ICJPayReleaseAll releaseAllCallBack;
    private String service;
    private TTCJPayToastAdapter toastAdapter;
    private JSONObject trackInfo;
    private HashMap<Integer, IH5PayCallback> h5SchemePayCallbackMap = new HashMap<>();
    private int currentCallbackId = 0;
    private String traceId = "";

    private CJPayCallBackCenter() {
    }

    public static CJPayCallBackCenter getInstance() {
        if (instance == null) {
            synchronized (CJPayCallBackCenter.class) {
                if (instance == null) {
                    instance = new CJPayCallBackCenter();
                }
            }
        }
        return instance;
    }

    public void init(ICJPayReleaseAll iCJPayReleaseAll) {
        this.releaseAllCallBack = (ICJPayReleaseAll) ZeusTransformUtils.wrapperContextForParams(iCJPayReleaseAll, ICJPayReleaseAll.class, "com.byted.broadcast.lite");
    }

    public IGeneralPay getGeneralPay() {
        return this.generalPay;
    }

    public TTCJPayOpenSchemeInterface getOpenSchemeInterface() {
        return this.openSchemeInterface;
    }

    public TTCJPayOpenSchemeWithContextInterface getOpenSchemeWithContextInterface() {
        return this.openSchemeWithContextInterface;
    }

    public TTCJPayToastAdapter getToastAdapter() {
        return this.toastAdapter;
    }

    public TTCJPayLoadingAdapter getLoadingAdapter() {
        return this.loadingAdapter;
    }

    public TTCJPayNetworkErrorAdapter getNetworkErrorAdapter() {
        return this.networkErrorAdapter;
    }

    public TTCJPayObserver getObserver() {
        return this.observer;
    }

    public TTCJPayMonitor getMonitor() {
        return this.monitor;
    }

    public TTCJPayEvent getEvent() {
        return this.event;
    }

    public CJOuterPayCallback getOuterPayCallback() {
        return this.outerPayCallback;
    }

    public TTCJPayDoFaceLive getFaceLive() {
        return this.faceLive;
    }

    public void doFaceLive(Activity activity, Map<String, String> map, TTCJPayDoFaceLive.TTCJPayFaceLiveCallback tTCJPayFaceLiveCallback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        TTCJPayDoFaceLive.TTCJPayFaceLiveCallback tTCJPayFaceLiveCallback2 = (TTCJPayDoFaceLive.TTCJPayFaceLiveCallback) ZeusTransformUtils.wrapperContextForParams(tTCJPayFaceLiveCallback, TTCJPayDoFaceLive.TTCJPayFaceLiveCallback.class, "com.byted.broadcast.lite");
        TTCJPayDoFaceLive tTCJPayDoFaceLive = this.faceLive;
        if (tTCJPayDoFaceLive != null) {
            tTCJPayDoFaceLive.doFaceLive(activity2, map2, tTCJPayFaceLiveCallback2);
            return;
        }
        if (tTCJPayFaceLiveCallback2 != null) {
            try {
                String string = activity2.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_server_error_toast, "string", "cj_pay_server_error_toast"));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("errorMsg", string);
                jSONObject.put("errorCode", "-9999");
                tTCJPayFaceLiveCallback2.onResult(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errorMsg", string);
                jSONObject2.put("errorCode", "-9999");
                onMonitor("wallet_rd_call_cert_sdk_failed", jSONObject2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public IBlockDialog getBlockDialog() {
        return this.blockDialog;
    }

    public IH5NotificationCallback getH5NotificationCallback() {
        return this.h5NotificationCallback;
    }

    public ICustomActionListener getCustomActionListener() {
        return this.customActionListener;
    }

    public ICustomerServiceCallback getCustomerServiceCallback() {
        return this.customerServiceCallback;
    }

    public ITTCJPayPhoneCarrierService getPhoneCarrierService() {
        return this.phoneCarrierService;
    }

    public IH5PayCallback getH5PayCallback() {
        return this.h5PayCallback;
    }

    public void setOpenSchemeInterface(TTCJPayOpenSchemeInterface tTCJPayOpenSchemeInterface) {
        this.openSchemeInterface = (TTCJPayOpenSchemeInterface) ZeusTransformUtils.wrapperContextForParams(tTCJPayOpenSchemeInterface, TTCJPayOpenSchemeInterface.class, "com.byted.broadcast.lite");
    }

    public void setOpenSchemeWithContextInterface(TTCJPayOpenSchemeWithContextInterface tTCJPayOpenSchemeWithContextInterface) {
        this.openSchemeWithContextInterface = (TTCJPayOpenSchemeWithContextInterface) ZeusTransformUtils.wrapperContextForParams(tTCJPayOpenSchemeWithContextInterface, TTCJPayOpenSchemeWithContextInterface.class, "com.byted.broadcast.lite");
    }

    public void setToastAdapter(TTCJPayToastAdapter tTCJPayToastAdapter) {
        this.toastAdapter = (TTCJPayToastAdapter) ZeusTransformUtils.wrapperContextForParams(tTCJPayToastAdapter, TTCJPayToastAdapter.class, "com.byted.broadcast.lite");
    }

    public void setLoadingAdapter(TTCJPayLoadingAdapter tTCJPayLoadingAdapter) {
        this.loadingAdapter = (TTCJPayLoadingAdapter) ZeusTransformUtils.wrapperContextForParams(tTCJPayLoadingAdapter, TTCJPayLoadingAdapter.class, "com.byted.broadcast.lite");
    }

    public void setNetworkErrorAdapter(TTCJPayNetworkErrorAdapter tTCJPayNetworkErrorAdapter) {
        this.networkErrorAdapter = (TTCJPayNetworkErrorAdapter) ZeusTransformUtils.wrapperContextForParams(tTCJPayNetworkErrorAdapter, TTCJPayNetworkErrorAdapter.class, "com.byted.broadcast.lite");
    }

    public void setObserver(TTCJPayObserver tTCJPayObserver) {
        this.observer = (TTCJPayObserver) ZeusTransformUtils.wrapperContextForParams(tTCJPayObserver, TTCJPayObserver.class, "com.byted.broadcast.lite");
    }

    public void setMonitor(TTCJPayMonitor tTCJPayMonitor) {
        this.monitor = (TTCJPayMonitor) ZeusTransformUtils.wrapperContextForParams(tTCJPayMonitor, TTCJPayMonitor.class, "com.byted.broadcast.lite");
    }

    public void setEvent(TTCJPayEvent tTCJPayEvent) {
        this.event = (TTCJPayEvent) ZeusTransformUtils.wrapperContextForParams(tTCJPayEvent, TTCJPayEvent.class, "com.byted.broadcast.lite");
    }

    public void setOuterPayCallback(CJOuterPayCallback cJOuterPayCallback) {
        this.outerPayCallback = (CJOuterPayCallback) ZeusTransformUtils.wrapperContextForParams(cJOuterPayCallback, CJOuterPayCallback.class, "com.byted.broadcast.lite");
    }

    public void setFaceLive(TTCJPayDoFaceLive tTCJPayDoFaceLive) {
        this.faceLive = (TTCJPayDoFaceLive) ZeusTransformUtils.wrapperContextForParams(tTCJPayDoFaceLive, TTCJPayDoFaceLive.class, "com.byted.broadcast.lite");
    }

    public void setBlockDialog(IBlockDialog iBlockDialog) {
        this.blockDialog = (IBlockDialog) ZeusTransformUtils.wrapperContextForParams(iBlockDialog, IBlockDialog.class, "com.byted.broadcast.lite");
    }

    public void setH5NotificationCallback(IH5NotificationCallback iH5NotificationCallback) {
        this.h5NotificationCallback = (IH5NotificationCallback) ZeusTransformUtils.wrapperContextForParams(iH5NotificationCallback, IH5NotificationCallback.class, "com.byted.broadcast.lite");
    }

    public void setCustomActionListener(ICustomActionListener iCustomActionListener) {
        this.customActionListener = (ICustomActionListener) ZeusTransformUtils.wrapperContextForParams(iCustomActionListener, ICustomActionListener.class, "com.byted.broadcast.lite");
    }

    public void setCustomerServiceCallback(ICustomerServiceCallback iCustomerServiceCallback) {
        this.customerServiceCallback = (ICustomerServiceCallback) ZeusTransformUtils.wrapperContextForParams(iCustomerServiceCallback, ICustomerServiceCallback.class, "com.byted.broadcast.lite");
    }

    public void setPhoneCarrierService(ITTCJPayPhoneCarrierService iTTCJPayPhoneCarrierService) {
        this.phoneCarrierService = (ITTCJPayPhoneCarrierService) ZeusTransformUtils.wrapperContextForParams(iTTCJPayPhoneCarrierService, ITTCJPayPhoneCarrierService.class, "com.byted.broadcast.lite");
    }

    public void setH5PayCallback(IH5PayCallback iH5PayCallback) {
        this.h5PayCallback = (IH5PayCallback) ZeusTransformUtils.wrapperContextForParams(iH5PayCallback, IH5PayCallback.class, "com.byted.broadcast.lite");
    }

    public void setTrackInfo(JSONObject jSONObject) {
        this.trackInfo = jSONObject;
    }

    public JSONObject getTrackInfo() {
        return this.trackInfo;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setMerchantId(String str) {
        this.merchantId = str;
    }

    public void setService(String str) {
        this.service = str;
    }

    public void setGeneralPay(IGeneralPay iGeneralPay) {
        this.generalPay = (IGeneralPay) ZeusTransformUtils.wrapperContextForParams(iGeneralPay, IGeneralPay.class, "com.byted.broadcast.lite");
    }

    private void putKeyValues(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            try {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                jSONObject2.put(str, jSONObject.get(str));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public void onEvent(String str, JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            putKeyValues(jSONObject2, jSONObject);
        }
        JSONObject jSONObject3 = this.trackInfo;
        if (jSONObject3 != null) {
            putKeyValues(jSONObject3, jSONObject);
        }
        if (!TextUtils.isEmpty(this.traceId)) {
            try {
                jSONObject.put("trace_id", this.traceId);
            } catch (JSONException unused) {
            }
        }
        if (this.observer != null) {
            this.observer.onEvent(str, CJPayBasicUtils.Json2Map(jSONObject));
        } else if (CJPayPerformance.getInstance().isInstallAppLog()) {
            CJPayPerformance.getInstance().onAppLogEvent(str, jSONObject);
        }
    }

    public void onMonitor(String str, JSONObject jSONObject) {
        TTCJPayMonitor tTCJPayMonitor = this.monitor;
        if (tTCJPayMonitor != null) {
            tTCJPayMonitor.monitorEvent(str, jSONObject, jSONObject, null);
        } else if (CJPayPerformance.getInstance().isInstallApmMonitor()) {
            CJPayPerformance.getInstance().onApmMonitorEvent(str, jSONObject, jSONObject, null);
        }
    }

    public void onMonitor(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        TTCJPayMonitor tTCJPayMonitor = this.monitor;
        if (tTCJPayMonitor != null) {
            tTCJPayMonitor.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        } else if (CJPayPerformance.getInstance().isInstallApmMonitor()) {
            CJPayPerformance.getInstance().onApmMonitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public CJPayCallBackCenter setResultCode(int i) {
        if (this.payResult == null) {
            this.payResult = new TTCJPayResult();
        }
        this.payResult.setCode(i);
        return this;
    }

    public CJPayCallBackCenter setPayResult(TTCJPayResult tTCJPayResult) {
        this.payResult = tTCJPayResult;
        return this;
    }

    public void notifyPayResult() {
        if (this.payResult == null) {
            this.payResult = new TTCJPayResult();
            this.payResult.setCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
        }
        if (this.h5PayCallback != null) {
            if (this.payResult == null || this.payResult.getCode() == 110) {
                return;
            }
            handleH5Result(this.payResult);
            resetPayResult();
            this.h5PayCallback = null;
            this.trackInfo = null;
            return;
        }
        if (this.observer == null || this.payResult == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", this.payResult.getCode());
            jSONObject.put("params_for_special", "tppp");
            getInstance().onEvent("wallet_rd_pay_result_callback", jSONObject);
        } catch (Exception unused) {
        }
        if (this.payResult.getCode() != 110) {
            this.trackInfo = null;
        }
        this.observer.onPayCallback(this.payResult);
        resetPayResult();
    }

    public CJPayCallBackCenter setCallBackInfo(Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (this.payResult == null) {
            this.payResult = new TTCJPayResult();
        }
        this.payResult.setCallBackInfo(map2);
        return this;
    }

    public TTCJPayResult getPayResult() {
        return this.payResult;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r0.isEmpty() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0085, code lost:
    
        if (r0.isEmpty() == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleH5Result(com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult r17) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.CJPayCallBackCenter.handleH5Result(com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult):void");
    }

    public void release() {
        resetPayResult();
        this.trackInfo = null;
        this.traceId = "";
    }

    private void resetPayResult() {
        this.payResult = new TTCJPayResult();
        this.payResult.setCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
    }

    public void releaseAll() {
        ICJPayReleaseAll iCJPayReleaseAll = this.releaseAllCallBack;
        if (iCJPayReleaseAll != null) {
            iCJPayReleaseAll.onReleaseAll();
        }
    }

    public int addH5Callback(IH5PayCallback iH5PayCallback) {
        IH5PayCallback iH5PayCallback2 = (IH5PayCallback) ZeusTransformUtils.wrapperContextForParams(iH5PayCallback, IH5PayCallback.class, "com.byted.broadcast.lite");
        if (iH5PayCallback2 == null) {
            return -1;
        }
        HashMap<Integer, IH5PayCallback> hashMap = this.h5SchemePayCallbackMap;
        int i = this.currentCallbackId + 1;
        this.currentCallbackId = i;
        hashMap.put(Integer.valueOf(i), iH5PayCallback2);
        return this.currentCallbackId;
    }

    public IH5PayCallback getCallbackById(int i) {
        return (IH5PayCallback) ZeusTransformUtils.preCheckCast(this.h5SchemePayCallbackMap.get(Integer.valueOf(i)), IH5PayCallback.class, "com.byted.broadcast.lite");
    }

    private void uploadWalletCashierSdk(int i, String str) {
        JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(this.merchantId, this.appId);
        try {
            commonLogParams.put("error_code", i);
            commonLogParams.put(NotificationCompat.CATEGORY_SERVICE, this.service);
            commonLogParams.put("error_message", str);
            commonLogParams.put("result", i == 0 ? 1 : 0);
        } catch (Exception unused) {
        }
        JSONObject[] jSONObjectArr = new JSONObject[2];
        jSONObjectArr[0] = commonLogParams;
        JSONObject jSONObject = this.trackInfo;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObjectArr[1] = jSONObject;
        onEvent("wallet_cashier_callback_sdk", jSONObjectArr);
        this.merchantId = "";
        this.appId = "";
        this.service = "";
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public String getTraceId() {
        return this.traceId;
    }
}
