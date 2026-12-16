package com.android.ttcjpaysdk.integrated.counter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService;
import com.android.ttcjpaysdk.base.service.annotation.CJPayModuleEntryReport;
import com.android.ttcjpaysdk.base.service.bean.CJPayProcessInfoBean;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayCounterProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016JB\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J(\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0016J$\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010\u00052\b\u0010#\u001a\u0004\u0018\u00010$H\u0017J&\u0010%\u001a\u00020\u00182\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010#\u001a\u0004\u0018\u00010$H\u0017R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterProvider;", "Lcom/android/ttcjpaysdk/base/service/ICJPayIntegratedCounterService;", "()V", "preLoadMap", "", "", "getIntegratedCounterAppId", "getIntegratedCounterHttpData", "", "params", "method", CJOuterPayManager.KEY_APP_ID, "getIntegratedCounterHttpHeader", "url", "getIntegratedCounterMerchantId", "getIntegratedCounterUrl", "gateway", "path", "getIntegratedObserver", "", "getPackageName", "getProcessInfo", "Lcom/android/ttcjpaysdk/base/service/bean/CJPayProcessInfoBean;", "handleContextNotActivity", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "logStartActivity", "preLoad", "setIntegratedObserver", "observer", "startCounterActivity", "from", "hostJson", "Lorg/json/JSONObject;", "startOuterPayActivity", "activity", "Landroid/app/Activity;", "data", "Landroid/net/Uri;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCounterProvider implements ICJPayIntegratedCounterService {
    private Map<String, String> preLoadMap = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");

    @Override // com.android.ttcjpaysdk.base.service.ICJPayService
    public String getPackageName() {
        return "com.android.ttcjpaysdk.integrated.counter";
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    @CJPayModuleEntryReport
    public void startCounterActivity(Context context, String from, JSONObject hostJson) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        ShareData.hostInfo = CJPayHostInfo.INSTANCE.toBean(hostJson);
        Intent intent = new Intent(context2, (Class<?>) CJPayCounterActivity.class);
        intent.putExtra(CJPayBaseConstant.INVOKE_FROM, from);
        handleContextNotActivity(context2, intent);
        ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            CJPayActivityUtils.executeActivityFadeInOrOutAnimation((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"));
        }
        logStartActivity();
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    @CJPayModuleEntryReport
    public void startOuterPayActivity(Activity activity, Uri data, JSONObject hostJson) {
        CJOuterPayManager.INSTANCE.startCounter((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), data, hostJson);
    }

    private final void handleContextNotActivity(Context context, Intent intent) {
        if (ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            return;
        }
        intent.setFlags(268435456);
    }

    private final void logStartActivity() {
        Map<String, String> requestParams;
        Map<String, String> requestParams2;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        String str = null;
        String str2 = (cJPayHostInfo == null || (requestParams2 = cJPayHostInfo.getRequestParams()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(requestParams2.get("merchant_id"), String.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
        if (cJPayHostInfo2 != null && (requestParams = cJPayHostInfo2.getRequestParams()) != null) {
            str = (String) ZeusTransformUtils.preCheckCast(requestParams.get("app_id"), String.class, "com.byted.broadcast.lite");
        }
        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_cashier_start_activity", CJPayParamsUtils.getCommonLogParams(str2, str));
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public CJPayProcessInfoBean getProcessInfo() {
        MultiPayTypeItems multiPayTypeItems;
        TradeInfo tradeInfo;
        CJPayProcessInfoBean cJPayProcessInfoBean = new CJPayProcessInfoBean();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ShareData.checkoutResponseBean.process, CharSequence.class, "com.byted.broadcast.lite"))) {
            JSONObject jSONObject = new JSONObject(ShareData.checkoutResponseBean.process);
            cJPayProcessInfoBean.processId = jSONObject.optString("data");
            cJPayProcessInfoBean.processInfo = jSONObject.optString("process_info");
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            cJPayProcessInfoBean.createTime = (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (tradeInfo = multiPayTypeItems.trade_info) == null) ? 0L : tradeInfo.create_time;
        }
        return cJPayProcessInfoBean;
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public String getIntegratedCounterUrl(String gateway, String path) {
        l.d(gateway, "gateway");
        l.d(path, "path");
        return CJPayCommonParamsBuildUtils.INSTANCE.getHostHttpUrl(true, "/" + gateway + "/" + path);
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public Map<String, String> getIntegratedCounterHttpData(Map<String, String> params, String method, String appId) {
        return CJPayCommonParamsBuildUtils.INSTANCE.getHttpData(method, new JSONObject((Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite")).toString(), appId);
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public Map<String, String> getIntegratedCounterHttpHeader(String url, String method) {
        l.d(url, "url");
        l.d(method, "method");
        return CJPayCommonParamsBuildUtils.INSTANCE.getNetHeaderData(url, method);
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public String getIntegratedCounterMerchantId() {
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        if (cJPayHostInfo != null) {
            return cJPayHostInfo.merchantId;
        }
        return null;
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public String getIntegratedCounterAppId() {
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        if (cJPayHostInfo != null) {
            return cJPayHostInfo.appId;
        }
        return null;
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public Object getIntegratedObserver() {
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        return cJPayCallBackCenter.getObserver();
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public void setIntegratedObserver(Object observer) {
        CJPayCallBackCenter.getInstance().setObserver((TTCJPayObserver) ZeusTransformUtils.preCheckCast(observer, TTCJPayObserver.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService
    public void preLoad() {
        Map<String, String> map = this.preLoadMap;
        map.put(CJPayCounterActivity.INSTANCE.getTAG(), CJPayCounterActivity.INSTANCE.getTAG());
        map.put(CJPayConfirmFragment.INSTANCE.getTAG(), CJPayConfirmFragment.INSTANCE.getTAG());
    }
}
