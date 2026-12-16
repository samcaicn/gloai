package com.android.ttcjpaysdk.base.ui.Utils;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.network.ICJPayCallback;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: ErrorDialogUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0007J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u001a\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\"\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007J\"\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J8\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007J0\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007J@\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0003J\"\u0010\u001c\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogUtil;", "", "()V", "CJ_PAY_FORGOT_PASSWORD_URL", "", "getErrorDialogBuilder", "Lcom/android/ttcjpaysdk/base/ui/Utils/ErrorDialogBuilder$ErrorDialogBuilderStageOne;", "goCustomerService", "", "context", "Landroid/content/Context;", "hostInfo", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "goRetrievePassword", "params", "goUploadId", "jumpUrl", "logGoCustomerServiceButtonClick", "case", "code", "desc", "button", "merchantId", CJOuterPayManager.KEY_APP_ID, "logGoCustomerServiceDialogShow", "logGoCustomerServiceEvent", NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_MESSAGE, "openH5", "url", "shouldDialogCloseOnClick", "", "action", "", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ErrorDialogUtil {
    private static final String CJ_PAY_FORGOT_PASSWORD_URL = "/usercenter/setpass/guide";
    public static final ErrorDialogUtil INSTANCE = new ErrorDialogUtil();

    @JvmStatic
    public static final boolean shouldDialogCloseOnClick(int action) {
        return action != 13;
    }

    private ErrorDialogUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JvmStatic
    public static final void openH5(Context context, String url, CJPayHostInfo hostInfo) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5(new H5ParamBuilder().setContext(context2).setUrl(url).setHostInfo(CJPayHostInfo.INSTANCE.toJson(hostInfo)));
        }
    }

    @JvmStatic
    public static final void goRetrievePassword(Context context, CJPayHostInfo hostInfo) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        goRetrievePassword(context2, hostInfo, "");
    }

    @JvmStatic
    public static final void goRetrievePassword(Context context, CJPayHostInfo hostInfo, String params) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(params, "params");
        String str = hostInfo != null ? hostInfo.appId : "";
        openH5(context2, CJPayParamsUtils.getBDServerDomain() + "/usercenter/setpass/guide?merchant_id=" + (hostInfo != null ? hostInfo.merchantId : "") + "&app_id=" + str + params, hostInfo);
    }

    @JvmStatic
    public static final void goUploadId(Context context, String jumpUrl, CJPayHostInfo hostInfo) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(jumpUrl, "jumpUrl");
        Uri.Builder buildUpon = Uri.parse(jumpUrl).buildUpon();
        buildUpon.appendQueryParameter(NotificationCompat.CATEGORY_SERVICE, "120");
        buildUpon.appendQueryParameter("source", "sdk");
        String builder = buildUpon.toString();
        l.b(builder, "builder.toString()");
        openH5(context2, builder, hostInfo);
    }

    @JvmStatic
    public static final void goCustomerService(Context context, final CJPayHostInfo hostInfo) {
        final Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        String str = CJPayParamsUtils.getIntegratedServerDomain() + "/gateway-u/";
        CJPayNetworkManager.postForm(str, CJPayParamsUtils.getHttpData("tp.customer.get_link_chat_url", new JSONObject().toString(), hostInfo != null ? hostInfo.appId : null, hostInfo != null ? hostInfo.merchantId : null), CJPayParamsUtils.getNetHeaderData(str, "tp.customer.get_link_chat_url", (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite")), (ICJPayCallback) ZeusTransformUtils.preCheckCast(new ICJPayCallback(context2, hostInfo) { // from class: com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogUtil$goCustomerService$1
            final /* synthetic */ Context $context;
            final /* synthetic */ CJPayHostInfo $hostInfo;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.$context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                this.$hostInfo = hostInfo;
            }

            @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
            public void onResponse(JSONObject json) {
                String str2;
                JSONObject optJSONObject = json != null ? json.optJSONObject("response") : null;
                if (json != null) {
                    json.optString("sign");
                }
                if (optJSONObject == null || (str2 = optJSONObject.optString("code")) == null) {
                    str2 = "";
                }
                if (optJSONObject != null) {
                    optJSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                }
                String optString = optJSONObject != null ? optJSONObject.optString("link_chat_url") : null;
                if (l.a("UM0000", str2)) {
                    CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite");
                    if (charSequence == null || charSequence.length() == 0) {
                        return;
                    }
                    Context context3 = this.$context;
                    if (!ZeusTransformUtils.instanceOf(context3, Activity.class) || ((Activity) ZeusTransformUtils.preCheckCast(context3, Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
                        return;
                    }
                    ErrorDialogUtil.openH5((Context) ZeusTransformUtils.wrapperContextForParams((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(context3, Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), optString, this.$hostInfo);
                }
            }

            @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
            public void onFailure(JSONObject json) {
                Context context3 = this.$context;
                if (!ZeusTransformUtils.instanceOf(context3, Activity.class) || ((Activity) ZeusTransformUtils.preCheckCast(context3, Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
                    return;
                }
                Toast.makeText((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(context3, Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(this.$context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_network_error2, "string", "cj_pay_network_error2")), CharSequence.class, "com.byted.broadcast.lite"), 0).show();
            }
        }, ICJPayCallback.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void logGoCustomerServiceDialogShow(String r8, String code, String desc, String merchantId, String appId) {
        l.d(r8, "case");
        l.d(code, "code");
        l.d(desc, "desc");
        l.d(merchantId, "merchantId");
        l.d(appId, CJOuterPayManager.KEY_APP_ID);
        logGoCustomerServiceEvent("wallet_im_service_pop_imp", r8, code, desc, "", merchantId, appId);
    }

    @JvmStatic
    public static final void logGoCustomerServiceButtonClick(String r8, String code, String desc, String button, String merchantId, String appId) {
        l.d(r8, "case");
        l.d(code, "code");
        l.d(desc, "desc");
        l.d(button, "button");
        l.d(merchantId, "merchantId");
        l.d(appId, CJOuterPayManager.KEY_APP_ID);
        logGoCustomerServiceEvent("wallet_im_service_pop_click", r8, code, desc, button, merchantId, appId);
    }

    @JvmStatic
    private static final void logGoCustomerServiceEvent(String event, String r1, String code, String msg, String button, String merchantId, String appId) {
        JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(merchantId, appId);
        commonLogParams.put("case", r1);
        commonLogParams.put("error_code", code);
        commonLogParams.put("error_message", msg);
        if (((CharSequence) ZeusTransformUtils.preCheckCast(button, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            commonLogParams.put("button_name", button);
        }
        CJPayCallBackCenter.getInstance().onEvent(event, commonLogParams);
    }

    @JvmStatic
    public static final ErrorDialogBuilder.ErrorDialogBuilderStageOne getErrorDialogBuilder() {
        return ErrorDialogBuilder.INSTANCE.getBuilder();
    }
}
