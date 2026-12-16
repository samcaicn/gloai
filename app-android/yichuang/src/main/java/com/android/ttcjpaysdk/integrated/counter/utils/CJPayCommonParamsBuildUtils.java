package com.android.ttcjpaysdk.integrated.counter.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.framework.event.CJPayConfirmAgainEvent;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.ICJPayService;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogUtil;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.CardItem;
import com.android.ttcjpaysdk.integrated.counter.data.CardSignBizContentParams;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelInfo;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelResult;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmBizContentParams;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CreditItem;
import com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PreTradeCreateParam;
import com.android.ttcjpaysdk.integrated.counter.data.PromotionProcessInfo;
import com.android.ttcjpaysdk.integrated.counter.data.RiskInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeConfirmBizContentParams;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayCommonParamsBuildUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayCommonParamsBuildUtils;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCommonParamsBuildUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final String buildCookieStrHeaderParams() {
        return INSTANCE.buildCookieStrHeaderParams();
    }

    @JvmStatic
    public static final String buildDevInfoHeaderParams() {
        return INSTANCE.buildDevInfoHeaderParams();
    }

    @JvmStatic
    public static final CJPayHostInfo createBDHostInfo() {
        return INSTANCE.createBDHostInfo();
    }

    @JvmStatic
    public static final JSONObject getCommonLogParams() {
        return INSTANCE.getCommonLogParams();
    }

    @JvmStatic
    public static final JSONObject getCommonLogParams(Context context) {
        return INSTANCE.getCommonLogParams((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final JSONObject getCommonLogParams(Context context, String str) {
        return INSTANCE.getCommonLogParams((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }

    @JvmStatic
    public static final JSONObject getCommonLogParams(Context context, String str, String str2, String str3) {
        return INSTANCE.getCommonLogParams((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, str2, str3);
    }

    @JvmStatic
    public static final JSONObject getCommonLogParams(String str) {
        return INSTANCE.getCommonLogParams(str);
    }

    @JvmStatic
    public static final JSONObject getCommonLogParams(String str, String str2, String str3) {
        return INSTANCE.getCommonLogParams(str, str2, str3);
    }

    @JvmStatic
    public static final Map<String, String> getFinalCallBackInfo(String str) {
        return INSTANCE.getFinalCallBackInfo(str);
    }

    @JvmStatic
    public static final String getHostHttpUrl(boolean z, String str) {
        return INSTANCE.getHostHttpUrl(z, str);
    }

    @JvmStatic
    public static final Map<String, String> getHttpData(String str, String str2, String str3) {
        return INSTANCE.getHttpData(str, str2, str3);
    }

    @JvmStatic
    public static final Map<String, String> getHttpData(String str, String str2, String str3, boolean z) {
        return INSTANCE.getHttpData(str, str2, str3, z);
    }

    @JvmStatic
    public static final RiskInfo getHttpRiskInfo() {
        return INSTANCE.getHttpRiskInfo();
    }

    @JvmStatic
    public static final Map<String, String> getNetHeaderData(String str, String str2) {
        return INSTANCE.getNetHeaderData(str, str2);
    }

    @JvmStatic
    public static final RiskInfo getThirdPartyHttpRiskInfo() {
        return INSTANCE.getThirdPartyHttpRiskInfo();
    }

    @JvmStatic
    public static final boolean isExcludeBalanceAndQuickPay(Context context) {
        return INSTANCE.isExcludeBalanceAndQuickPay((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final boolean isLandscape(Configuration configuration, Context context) {
        return INSTANCE.isLandscape(configuration, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    @JvmStatic
    public static final void monitorInterfaceParams(String str, String str2, String str3, String str4, String str5) {
        INSTANCE.monitorInterfaceParams(str, str2, str3, str4, str5);
    }

    @JvmStatic
    public static final JSONObject onEvent(String str, JSONObject jSONObject) {
        return INSTANCE.onEvent(str, jSONObject);
    }

    /* compiled from: CJPayCommonParamsBuildUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0007J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\u001c\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007J0\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007J&\u0010\u000f\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007J0\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004JL\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010#\u001a\u0004\u0018\u00010\u001bJ \u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0004H\u0007J6\u0010+\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040%2\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0007J>\u0010+\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040%2\b\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010.\u001a\u00020)H\u0007J\n\u0010/\u001a\u0004\u0018\u000100H\u0007J,\u00101\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040%2\b\u00102\u001a\u0004\u0018\u00010\u00042\b\u0010,\u001a\u0004\u0018\u00010\u0004H\u0007J\n\u00103\u001a\u0004\u0018\u000100H\u0007JR\u00104\u001a\u0004\u0018\u0001052\b\u0010\u000b\u001a\u0004\u0018\u0001062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00042\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010:\u001a\u0004\u0018\u00010\u0004J\u001c\u0010;\u001a\u0004\u0018\u00010<2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010=\u001a\u00020)2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\u001c\u0010>\u001a\u00020)2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J6\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u00042\b\u0010E\u001a\u0004\u0018\u00010\u00042\b\u0010F\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007J&\u0010G\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010H\u001a\u0004\u0018\u00010\u00042\b\u0010I\u001a\u0004\u0018\u00010\u0010J\u001e\u0010G\u001a\u0004\u0018\u00010\u00102\b\u0010H\u001a\u0004\u0018\u00010\u00042\b\u0010I\u001a\u0004\u0018\u00010\u0010H\u0007¨\u0006J"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayCommonParamsBuildUtils$Companion;", "", "()V", "buildCookieStrHeaderParams", "", "buildDevInfoHeaderParams", "createBDHostInfo", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "getAddParams", "getCardSignBizContentParams", "Lcom/android/ttcjpaysdk/integrated/counter/data/CardSignBizContentParams;", "responseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterTradeConfirmResponseBean;", CJOuterPayManager.KEY_PAY_INFO, "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "getCommonLogParams", "Lorg/json/JSONObject;", "context", "Landroid/content/Context;", "source", CJOuterPayManager.KEY_APP_ID, "merchantId", "getCommonLogParamsForRealName", "frontStyle", "type", "scene", "getErrorDialogClickListener", "Landroid/view/View$OnClickListener;", "action", "", "dialog", "Landroid/app/Dialog;", "activity", "Landroid/app/Activity;", "jumpUrl", "onErrorDialogBtnClick", "getFinalCallBackInfo", "", "payType", "getHostHttpUrl", "isAddParams", "", "path", "getHttpData", "method", "bizContent", "isWithdraw", "getHttpRiskInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/RiskInfo;", "getNetHeaderData", "url", "getThirdPartyHttpRiskInfo", "getTradeConfirmBizContentParams", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterTradeConfirmBizContentParams;", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "cardNo", "promotion", "combineType", "creditPayInstallment", "getTradeConfirmParams", "Lcom/android/ttcjpaysdk/integrated/counter/data/TradeConfirmBizContentParams;", "isExcludeBalanceAndQuickPay", "isLandscape", "newConfig", "Landroid/content/res/Configuration;", "monitorInterfaceParams", "", "interfaceType", "serviceName", "aid", "did", "onEvent", NotificationCompat.CATEGORY_EVENT, "ps", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final RiskInfo getHttpRiskInfo() {
            RiskInfo riskInfo = new RiskInfo();
            RiskInfo.RiskStrInfo riskStrInfo = new RiskInfo.RiskStrInfo();
            riskInfo.identity_token = "";
            CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
            riskStrInfo.riskInfoParamsMap = cJPayHostInfo != null ? cJPayHostInfo.getRiskInfoParams() : null;
            riskInfo.risk_str = riskStrInfo;
            return riskInfo;
        }

        @JvmStatic
        public final RiskInfo getThirdPartyHttpRiskInfo() {
            RiskInfo riskInfo = new RiskInfo();
            RiskInfo.RiskStrInfo riskStrInfo = new RiskInfo.RiskStrInfo();
            riskInfo.identity_token = "";
            CJPayHostInfo createBDHostInfo = CJPayCommonParamsBuildUtils.INSTANCE.createBDHostInfo();
            riskStrInfo.riskInfoParamsMap = createBDHostInfo != null ? createBDHostInfo.getRiskInfoParams() : null;
            riskInfo.risk_str = riskStrInfo;
            return riskInfo;
        }

        @JvmStatic
        public final CJPayHostInfo createBDHostInfo() {
            Map<String, String> map;
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            MerchantInfo merchantInfo;
            ChannelResult channelResult2;
            ChannelInfo channelInfo2;
            ChannelData channelData2;
            MerchantInfo merchantInfo2;
            CJPayHostInfo cJPayHostInfo = new CJPayHostInfo();
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            String str = (counterTradeConfirmResponseBean == null || (channelResult2 = counterTradeConfirmResponseBean.data) == null || (channelInfo2 = channelResult2.pay_params) == null || (channelData2 = channelInfo2.channel_data) == null || (merchantInfo2 = channelData2.merchant_info) == null) ? null : merchantInfo2.merchant_id;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean2 = ShareData.tradeConfirmResponseBean;
            String str2 = (counterTradeConfirmResponseBean2 == null || (channelResult = counterTradeConfirmResponseBean2.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null || (merchantInfo = channelData.merchant_info) == null) ? null : merchantInfo.app_id;
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
                if ((cJPayHostInfo2 != null ? cJPayHostInfo2.getRiskInfoParams() : null) != null) {
                    cJPayHostInfo.merchantId = str;
                    cJPayHostInfo.appId = str2;
                    cJPayHostInfo.setUnionPayBindEnable(ShareData.isUnionPayAvailable ? 1 : 0);
                    Map<String, String> map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                    CJPayHostInfo cJPayHostInfo3 = ShareData.hostInfo;
                    if (cJPayHostInfo3 == null || (map = cJPayHostInfo3.getRiskInfoParams()) == null) {
                        map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                    }
                    map2.putAll(map);
                    map2.put("merchant_id", str);
                    map2.put("app_id", str2);
                    cJPayHostInfo.setRiskInfoParams(map2);
                }
            }
            return cJPayHostInfo;
        }

        @JvmStatic
        public final String getHostHttpUrl(boolean isAddParams, String path) {
            l.d(path, "path");
            String str = CJPayParamsUtils.getIntegratedServerDomain() + path;
            CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
            l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cJPaySettingsManager.getHostDomain(), CharSequence.class, "com.byted.broadcast.lite"))) {
                StringBuilder sb = new StringBuilder();
                sb.append("https://");
                CJPaySettingsManager cJPaySettingsManager2 = CJPaySettingsManager.getInstance();
                l.b(cJPaySettingsManager2, "CJPaySettingsManager.getInstance()");
                sb.append(cJPaySettingsManager2.getHostDomain());
                sb.append(path);
                str = sb.toString();
            }
            if (!isAddParams) {
                return str;
            }
            return str + "?tp_log_id=" + ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getAddParams();
        }

        private final String getAddParams() {
            String str;
            String str2;
            String str3;
            CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
            Map<String, String> requestParams = cJPayHostInfo != null ? cJPayHostInfo.getRequestParams() : null;
            if (requestParams == null) {
                return "";
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(requestParams.get("merchant_id"), CharSequence.class, "com.byted.broadcast.lite"))) {
                str = "_";
            } else {
                str = String.valueOf(requestParams.get("merchant_id")) + "_";
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(requestParams.get("timestamp"), CharSequence.class, "com.byted.broadcast.lite"))) {
                str2 = str + ((String) ZeusTransformUtils.preCheckCast(requestParams.get("timestamp"), String.class, "com.byted.broadcast.lite")) + "_";
            } else {
                str2 = str + "_";
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(requestParams.get("trade_no"), CharSequence.class, "com.byted.broadcast.lite"))) {
                str3 = str2 + ((String) ZeusTransformUtils.preCheckCast(requestParams.get("trade_no"), String.class, "com.byted.broadcast.lite")) + "_";
            } else {
                str3 = str2 + "_";
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(requestParams.get("out_order_no"), CharSequence.class, "com.byted.broadcast.lite"))) {
                return str3;
            }
            return str3 + ((String) ZeusTransformUtils.preCheckCast(requestParams.get("out_order_no"), String.class, "com.byted.broadcast.lite"));
        }

        @JvmStatic
        public final Map<String, String> getHttpData(String method, String bizContent, String appId) {
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getHttpData(method, bizContent, appId, false);
        }

        @JvmStatic
        public final Map<String, String> getHttpData(String method, String bizContent, String appId, boolean isWithdraw) {
            RiskInfo.RiskStrInfo riskStrInfo;
            MultiPayTypeItems multiPayTypeItems;
            JSONObject jSONObject;
            String str;
            MultiPayTypeItems multiPayTypeItems2;
            MerchantInfo merchantInfo;
            MultiPayTypeItems multiPayTypeItems3;
            MerchantInfo merchantInfo2;
            MultiPayTypeItems multiPayTypeItems4;
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("method", method);
            map.put("format", "JSON");
            map.put("charset", "utf-8");
            map.put(CJOuterPayManager.KEY_VERSION, "2.0.0");
            JSONObject jSONObject2 = null;
            if (!isWithdraw) {
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(appId, CharSequence.class, "com.byted.broadcast.lite"))) {
                    map.put("app_id", appId);
                } else {
                    CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
                    if (((counterResponseBean == null || (multiPayTypeItems4 = counterResponseBean.data) == null) ? null : multiPayTypeItems4.merchant_info) != null) {
                        CounterResponseBean counterResponseBean2 = ShareData.checkoutResponseBean;
                        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((counterResponseBean2 == null || (multiPayTypeItems3 = counterResponseBean2.data) == null || (merchantInfo2 = multiPayTypeItems3.merchant_info) == null) ? null : merchantInfo2.app_id, CharSequence.class, "com.byted.broadcast.lite"))) {
                            CounterResponseBean counterResponseBean3 = ShareData.checkoutResponseBean;
                            map.put("app_id", (counterResponseBean3 == null || (multiPayTypeItems2 = counterResponseBean3.data) == null || (merchantInfo = multiPayTypeItems2.merchant_info) == null) ? null : merchantInfo.app_id);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(method, CharSequence.class, "com.byted.broadcast.lite")) && (!l.a("tp.cashier.trade_create", method))) {
                CounterResponseBean counterResponseBean4 = ShareData.checkoutResponseBean;
                if (counterResponseBean4 == null || (str = counterResponseBean4.process) == null) {
                    str = "";
                }
                map.put("process", str);
            }
            if (l.a("tp.cashier.trade_confirm", method)) {
                CounterResponseBean counterResponseBean5 = ShareData.checkoutResponseBean;
                map.put("trace_id", (counterResponseBean5 == null || (multiPayTypeItems = counterResponseBean5.data) == null || (jSONObject = multiPayTypeItems.fe_metrics) == null) ? null : jSONObject.optString("trace_id"));
                map.put("channel_support_scene", "ALI_APP,ALI_H5,WX_APP,WX_H5");
            }
            map.put("biz_content", bizContent);
            map.put("scene", "");
            RiskInfo httpRiskInfo = CJPayCommonParamsBuildUtils.INSTANCE.getHttpRiskInfo();
            if (httpRiskInfo != null && (riskStrInfo = httpRiskInfo.risk_str) != null) {
                jSONObject2 = riskStrInfo.toJson();
            }
            map.put("risk_info", String.valueOf(jSONObject2));
            return map;
        }

        @JvmStatic
        public final Map<String, String> getNetHeaderData(String url, String method) {
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("devinfo", CJPayCommonParamsBuildUtils.INSTANCE.buildDevInfoHeaderParams());
            if (!CJPayHostInfo.isUsingTTNet) {
                map.put("Cookie", CJPayCommonParamsBuildUtils.INSTANCE.buildCookieStrHeaderParams());
            }
            CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
            if ((cJPayHostInfo != null ? cJPayHostInfo.extraHeaderMap : null) != null) {
                CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
                HashMap<String, String> hashMap = cJPayHostInfo2 != null ? cJPayHostInfo2.extraHeaderMap : null;
                if (hashMap == null) {
                    l.a();
                }
                Iterator it = ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    map.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                }
            }
            return map;
        }

        @JvmStatic
        public final String buildDevInfoHeaderParams() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ua", CJPayBasicUtils.getUA(CJPayHostInfo.applicationContext));
                jSONObject.put("lang", l.a("cn", CJPayHostInfo.languageTypeStr) ? "zh-Hans" : CJPayConstant.TT_CJ_PAY_ENGLISH_LANGUAGE);
                jSONObject.put("aid", CJPayHostInfo.aid);
                jSONObject.put("device_id", CJPayHostInfo.did);
                if (CJPayBasicUtils.isSupportFingerPrint(CJPayHostInfo.applicationContext)) {
                    jSONObject.put("bio_type", 1);
                }
                try {
                    String encode = URLEncoder.encode(jSONObject.toString(), "UTF-8");
                    l.b(encode, "URLEncoder.encode(toString(), \"UTF-8\")");
                    return encode;
                } catch (Exception e) {
                    e.printStackTrace();
                    return "";
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return "";
            }
        }

        @JvmStatic
        public final String buildCookieStrHeaderParams() {
            StringBuilder sb;
            String str = "";
            if (CJPayHostInfo.INSTANCE.getLoginToken() != null) {
                Map<String, String> loginToken = CJPayHostInfo.INSTANCE.getLoginToken();
                int i = 0;
                if (loginToken != null) {
                    Iterator<Map.Entry<String, String>> it = loginToken.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                        String str3 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
                        i++;
                        if (i == loginToken.size()) {
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append(str2);
                            sb.append('=');
                            sb.append(str3);
                        } else {
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append(str2);
                            sb.append('=');
                            sb.append(str3);
                            sb.append(';');
                        }
                        str = sb.toString();
                    }
                }
            }
            return str;
        }

        public final CounterTradeConfirmBizContentParams getTradeConfirmBizContentParams(CounterResponseBean responseBean, String scene, String payType, String cardNo, String promotion, String combineType, String creditPayInstallment) {
            CounterTradeConfirmBizContentParams counterTradeConfirmBizContentParams = new CounterTradeConfirmBizContentParams();
            if (responseBean == null) {
                return null;
            }
            PreTradeCreateParam preTradeCreateParam = new PreTradeCreateParam();
            preTradeCreateParam.bank_card_id = cardNo;
            preTradeCreateParam.business_scene = scene;
            preTradeCreateParam.credit_pay_installment = creditPayInstallment;
            preTradeCreateParam.promotion_process = (PromotionProcessInfo) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(promotion, PromotionProcessInfo.class), PromotionProcessInfo.class, "com.byted.broadcast.lite");
            counterTradeConfirmBizContentParams.trade_no = responseBean.data.trade_info.trade_no;
            counterTradeConfirmBizContentParams.ptcode = payType;
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(combineType, CharSequence.class, "com.byted.broadcast.lite"))) {
                preTradeCreateParam.combine_type = combineType;
            }
            counterTradeConfirmBizContentParams.ptcode_info = String.valueOf(CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(preTradeCreateParam, CJPayObject.class, "com.byted.broadcast.lite")));
            return counterTradeConfirmBizContentParams;
        }

        public final TradeConfirmBizContentParams getTradeConfirmParams(CounterTradeConfirmResponseBean responseBean, PaymentMethodInfo payInfo) {
            if (responseBean == null) {
                return null;
            }
            TradeConfirmBizContentParams tradeConfirmBizContentParams = new TradeConfirmBizContentParams();
            tradeConfirmBizContentParams.trade_no = responseBean.data.pay_params.channel_data.trade_info.trade_no;
            tradeConfirmBizContentParams.out_trade_no = responseBean.data.pay_params.channel_data.trade_info.out_trade_no;
            tradeConfirmBizContentParams.trade_amount = responseBean.data.pay_params.channel_data.trade_info.trade_amount;
            tradeConfirmBizContentParams.pay_amount = responseBean.data.pay_params.channel_data.trade_info.trade_amount;
            tradeConfirmBizContentParams.merchant_id = responseBean.data.pay_params.channel_data.merchant_info.merchant_id;
            String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            if (payInfo != null) {
                str = payInfo.paymentType;
            }
            if (ShareData.isIsCombinePay()) {
                str = CJPayBaseConstant.CJ_PAY_KEY_FOR_COMBINE;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                tradeConfirmBizContentParams.pay_type = str;
            }
            tradeConfirmBizContentParams.process_info = responseBean.data.pay_params.channel_data.process_info;
            if (!l.a("balance", str) && !l.a("income", str)) {
                if (l.a("quickpay", str)) {
                    tradeConfirmBizContentParams.card_item = new CardItem();
                    if (payInfo != null && responseBean.data.pay_params.channel_data.paytype_info.quick_pay.cards.size() > 0) {
                        tradeConfirmBizContentParams.card_item.bank_card_id = payInfo.bank_card_id;
                        tradeConfirmBizContentParams.card_item.card_no = payInfo.card_no;
                        tradeConfirmBizContentParams.card_item.certificate_num = responseBean.data.pay_params.channel_data.user_info.certificate_num;
                        tradeConfirmBizContentParams.card_item.certificate_type = responseBean.data.pay_params.channel_data.user_info.certificate_type;
                        tradeConfirmBizContentParams.card_item.true_name = responseBean.data.pay_params.channel_data.user_info.m_name;
                    }
                } else if (l.a(CJPayBaseConstant.CJ_PAY_KEY_FOR_COMBINE, str)) {
                    tradeConfirmBizContentParams.card_item = new CardItem();
                    if (payInfo != null && responseBean.data.pay_params.channel_data.paytype_info.quick_pay.cards.size() > 0) {
                        tradeConfirmBizContentParams.card_item.bank_card_id = payInfo.bank_card_id;
                        tradeConfirmBizContentParams.card_item.card_no = payInfo.card_no;
                        tradeConfirmBizContentParams.card_item.certificate_num = responseBean.data.pay_params.channel_data.user_info.certificate_num;
                        tradeConfirmBizContentParams.card_item.certificate_type = responseBean.data.pay_params.channel_data.user_info.certificate_type;
                        tradeConfirmBizContentParams.card_item.true_name = responseBean.data.pay_params.channel_data.user_info.m_name;
                    }
                    tradeConfirmBizContentParams.combine_type = ShareData.getCombineType();
                } else if (l.a("creditpay", str)) {
                    tradeConfirmBizContentParams.credit_item = new CreditItem();
                    CreditItem creditItem = tradeConfirmBizContentParams.credit_item;
                    String str2 = responseBean.data.pay_params.channel_data.pay_info.credit_pay_installment;
                    l.b(str2, "responseBean.data.pay_pa…fo.credit_pay_installment");
                    creditItem.credit_pay_installment = str2;
                    CreditItem creditItem2 = tradeConfirmBizContentParams.credit_item;
                    String str3 = responseBean.data.pay_params.channel_data.pay_info.decision_id;
                    l.b(str3, "responseBean.data.pay_pa…data.pay_info.decision_id");
                    creditItem2.decision_id = str3;
                }
            }
            tradeConfirmBizContentParams.risk_info = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getThirdPartyHttpRiskInfo();
            return tradeConfirmBizContentParams;
        }

        public final CardSignBizContentParams getCardSignBizContentParams(CounterTradeConfirmResponseBean responseBean, PaymentMethodInfo payInfo) {
            if (responseBean == null) {
                return null;
            }
            CardSignBizContentParams cardSignBizContentParams = new CardSignBizContentParams();
            cardSignBizContentParams.process_info = responseBean.data.pay_params.channel_data.process_info;
            cardSignBizContentParams.bank_card_id = payInfo != null ? payInfo.bank_card_id : null;
            cardSignBizContentParams.risk_info = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getThirdPartyHttpRiskInfo();
            return cardSignBizContentParams;
        }

        public final View.OnClickListener getErrorDialogClickListener(final int action, final Dialog dialog, Activity activity, final String jumpUrl, String appId, String merchantId, View.OnClickListener onErrorDialogBtnClick) {
            final Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            final View.OnClickListener onClickListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onErrorDialogBtnClick, View.OnClickListener.class, "com.byted.broadcast.lite");
            if (activity2 == null || activity2.isFinishing()) {
                return null;
            }
            return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(onClickListener, action, dialog, activity2, jumpUrl) { // from class: com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion$getErrorDialogClickListener$1
                final /* synthetic */ int $action;
                final /* synthetic */ Activity $activity;
                final /* synthetic */ Dialog $dialog;
                final /* synthetic */ String $jumpUrl;
                final /* synthetic */ View.OnClickListener $onErrorDialogBtnClick;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
                    Activity activity3 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity2, Activity.class, "com.byted.broadcast.lite");
                    this.$onErrorDialogBtnClick = onClickListener2;
                    this.$action = action;
                    this.$dialog = dialog;
                    this.$activity = ZeusTransformUtils.wrapperContext2Activity(activity3, "com.byted.broadcast.lite");
                    this.$jumpUrl = jumpUrl;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Dialog dialog2;
                    View.OnClickListener onClickListener2 = this.$onErrorDialogBtnClick;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    if (ErrorDialogUtil.shouldDialogCloseOnClick(this.$action) && (dialog2 = this.$dialog) != null) {
                        dialog2.dismiss();
                    }
                    switch (this.$action) {
                        case 1:
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                            this.$activity.onBackPressed();
                            return;
                        case 2:
                            if (ZeusTransformUtils.instanceOf(this.$activity, CJPayCounterActivity.class)) {
                                ((CJPayCounterActivity) ZeusTransformUtils.preCheckCast(this.$activity, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toConfirmAgain();
                                return;
                            }
                            return;
                        case 3:
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_INSUFFICIENT_BALANCE);
                            if (ZeusTransformUtils.instanceOf(this.$activity, CJPayCounterActivity.class)) {
                                ((CJPayCounterActivity) ZeusTransformUtils.preCheckCast(this.$activity, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toMethod();
                                return;
                            }
                            return;
                        case 4:
                        case 7:
                            return;
                        case 5:
                            this.$activity.onBackPressed();
                            return;
                        case 6:
                            StringBuilder sb = new StringBuilder();
                            sb.append(CJPayParamsUtils.getIntegratedServerDomain());
                            sb.append(CJPayBaseConstant.CJ_PAY_FORGOT_PASSWORD_URL);
                            sb.append("?merchant_id=");
                            CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
                            sb.append(cJPayHostInfo != null ? cJPayHostInfo.merchantId : null);
                            sb.append("&app_id=");
                            CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
                            sb.append(cJPayHostInfo2 != null ? cJPayHostInfo2.appId : null);
                            String sb2 = sb.toString();
                            ICJPayService iService = CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class);
                            l.b(iService, "CJPayServiceManager.getI…PayH5Service::class.java)");
                            ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(iService, ICJPayH5Service.class, "com.byted.broadcast.lite");
                            H5ParamBuilder h5ParamBuilder = new H5ParamBuilder();
                            CJPayHostInfo cJPayHostInfo3 = ShareData.hostInfo;
                            H5ParamBuilder hostInfo = h5ParamBuilder.setContext(cJPayHostInfo3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null).setUrl(sb2).setHostInfo(CJPayHostInfo.INSTANCE.toJson(ShareData.hostInfo));
                            if (iCJPayH5Service != null) {
                                iCJPayH5Service.startH5(hostInfo);
                                return;
                            }
                            return;
                        case 8:
                            if (ZeusTransformUtils.instanceOf(this.$activity, CJPayCounterActivity.class)) {
                                ((CJPayCounterActivity) ZeusTransformUtils.preCheckCast(this.$activity, CJPayCounterActivity.class, "com.byted.broadcast.lite")).toMethod();
                                return;
                            }
                            return;
                        case 9:
                            if (ZeusTransformUtils.instanceOf(this.$activity, CJPayCounterActivity.class)) {
                                CJPayCounterActivity.toFrontBindCard$default((CJPayCounterActivity) ZeusTransformUtils.preCheckCast(this.$activity, CJPayCounterActivity.class, "com.byted.broadcast.lite"), false, 1, null);
                                return;
                            }
                            return;
                        case 10:
                            if (ZeusTransformUtils.instanceOf(this.$activity, CJPayCounterActivity.class)) {
                                Context context = (Context) ZeusTransformUtils.preCheckCast(this.$activity, Context.class, "com.byted.broadcast.lite");
                                String str = this.$jumpUrl;
                                if (str == null) {
                                    str = "";
                                }
                                ErrorDialogUtil.goUploadId(context, str, ShareData.hostInfo);
                                return;
                            }
                            return;
                        case 11:
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("nonblock_anti_laundering_canceled", "1");
                                EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayConfirmAgainEvent(jSONObject), BaseEvent.class, "com.byted.broadcast.lite"));
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 12:
                        default:
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                            this.$activity.onBackPressed();
                            return;
                        case 13:
                            ErrorDialogUtil.goCustomerService((Context) ZeusTransformUtils.preCheckCast(this.$activity, Context.class, "com.byted.broadcast.lite"), ShareData.hostInfo);
                            return;
                    }
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite");
        }

        @JvmStatic
        public final JSONObject onEvent(String event, JSONObject ps) {
            JSONObject commonLogParams = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getCommonLogParams();
            if (ps != null) {
                Iterator<String> keys = ps.keys();
                while (keys.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    commonLogParams.put(str, ps.get(str));
                }
            }
            CJPayCallBackCenter.getInstance().onEvent(event, commonLogParams);
            return commonLogParams;
        }

        public final JSONObject onEvent(Context context, String event, JSONObject ps) {
            JSONObject commonLogParams = ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getCommonLogParams((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
            if (ps != null) {
                Iterator<String> keys = ps.keys();
                while (keys.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    commonLogParams.put(str, ps.get(str));
                }
            }
            CJPayCallBackCenter.getInstance().onEvent(event, commonLogParams);
            return commonLogParams;
        }

        @JvmStatic
        public final Map<String, String> getFinalCallBackInfo(String payType) {
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
            l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
            if (cJPayCallBackCenter.getPayResult() != null) {
                if (payType == null) {
                    payType = "";
                }
                CJPayCallBackCenter cJPayCallBackCenter2 = CJPayCallBackCenter.getInstance();
                l.b(cJPayCallBackCenter2, "CJPayCallBackCenter.getInstance()");
                TTCJPayResult payResult = cJPayCallBackCenter2.getPayResult();
                if (payResult != null && payResult.getCallBackInfo() != null) {
                    CJPayCallBackCenter cJPayCallBackCenter3 = CJPayCallBackCenter.getInstance();
                    l.b(cJPayCallBackCenter3, "CJPayCallBackCenter.getInstance()");
                    TTCJPayResult payResult2 = cJPayCallBackCenter3.getPayResult();
                    if (payResult2 == null) {
                        l.a();
                    }
                    Map<String, String> callBackInfo = payResult2.getCallBackInfo();
                    l.b(callBackInfo, "CJPayCallBackCenter.getI….payResult!!.callBackInfo");
                    map.putAll(callBackInfo);
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(payType, CharSequence.class, "com.byted.broadcast.lite"))) {
                        map.put("tt_cj_pay_payment_method", payType);
                    }
                } else {
                    if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(payType, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return null;
                    }
                }
            }
            return map;
        }

        @JvmStatic
        public final JSONObject getCommonLogParams() {
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getCommonLogParams(!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(counterResponseBean != null ? counterResponseBean.source : null, CharSequence.class, "com.byted.broadcast.lite")) ? ShareData.checkoutResponseBean.source : "");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
        
            if (android.text.TextUtils.isEmpty((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1 != null ? r1.merchantId : null, java.lang.CharSequence.class, "com.byted.broadcast.lite")) != false) goto L14;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final org.json.JSONObject getCommonLogParams(java.lang.String r6) {
            /*
                r5 = this;
                java.lang.Class<com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion> r0 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion.class
                com.android.ttcjpaysdk.base.CJPayHostInfo r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                r2 = 0
                if (r1 == 0) goto La
                java.lang.String r1 = r1.appId
                goto Lb
            La:
                r1 = r2
            Lb:
                java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                java.lang.String r4 = "com.byted.broadcast.lite"
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 != 0) goto L31
                com.android.ttcjpaysdk.base.CJPayHostInfo r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                if (r1 == 0) goto L22
                java.lang.String r1 = r1.merchantId
                goto L23
            L22:
                r1 = r2
            L23:
                java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 == 0) goto L68
            L31:
                com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
                if (r1 == 0) goto L3c
                com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems r1 = r1.data
                if (r1 == 0) goto L3c
                com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo r1 = r1.merchant_info
                goto L3d
            L3c:
                r1 = r2
            L3d:
                if (r1 == 0) goto L68
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r4)
                com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion r0 = (com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion) r0
                com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
                if (r1 == 0) goto L54
                com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems r1 = r1.data
                if (r1 == 0) goto L54
                com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo r1 = r1.merchant_info
                if (r1 == 0) goto L54
                java.lang.String r1 = r1.app_id
                goto L55
            L54:
                r1 = r2
            L55:
                com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r3 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
                if (r3 == 0) goto L63
                com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems r3 = r3.data
                if (r3 == 0) goto L63
                com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo r3 = r3.merchant_info
                if (r3 == 0) goto L63
                java.lang.String r2 = r3.merchant_id
            L63:
                org.json.JSONObject r6 = r0.getCommonLogParams(r6, r1, r2)
                return r6
            L68:
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r4)
                com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion r0 = (com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion) r0
                com.android.ttcjpaysdk.base.CJPayHostInfo r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                if (r1 == 0) goto L75
                java.lang.String r1 = r1.appId
                goto L76
            L75:
                r1 = r2
            L76:
                com.android.ttcjpaysdk.base.CJPayHostInfo r3 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                if (r3 == 0) goto L7c
                java.lang.String r2 = r3.merchantId
            L7c:
                org.json.JSONObject r6 = r0.getCommonLogParams(r6, r1, r2)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion.getCommonLogParams(java.lang.String):org.json.JSONObject");
        }

        /* JADX WARN: Code restructure failed: missing block: B:188:0x04c6, code lost:
        
            if ((r0 == null || r0.length() == 0) == false) goto L185;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final org.json.JSONObject getCommonLogParams(java.lang.String r17, java.lang.String r18, java.lang.String r19) {
            /*
                Method dump skipped, instructions count: 1241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion.getCommonLogParams(java.lang.String, java.lang.String, java.lang.String):org.json.JSONObject");
        }

        @JvmStatic
        public final JSONObject getCommonLogParams(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getCommonLogParams(context2, !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(counterResponseBean != null ? counterResponseBean.source : null, CharSequence.class, "com.byted.broadcast.lite")) ? ShareData.checkoutResponseBean.source : "");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
        
            if (android.text.TextUtils.isEmpty((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1 != null ? r1.merchantId : null, java.lang.CharSequence.class, "com.byted.broadcast.lite")) != false) goto L14;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final org.json.JSONObject getCommonLogParams(android.content.Context r6, java.lang.String r7) {
            /*
                r5 = this;
                java.lang.Class<com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion> r0 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion.class
                java.lang.Class<android.content.Context> r1 = android.content.Context.class
                java.lang.String r2 = "com.byted.broadcast.lite"
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r1, r2)
                android.content.Context r6 = (android.content.Context) r6
                com.android.ttcjpaysdk.base.CJPayHostInfo r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                r3 = 0
                if (r1 == 0) goto L14
                java.lang.String r1 = r1.appId
                goto L15
            L14:
                r1 = r3
            L15:
                java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r2)
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 != 0) goto L39
                com.android.ttcjpaysdk.base.CJPayHostInfo r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                if (r1 == 0) goto L2a
                java.lang.String r1 = r1.merchantId
                goto L2b
            L2a:
                r1 = r3
            L2b:
                java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
                java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r2)
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 == 0) goto L70
            L39:
                com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
                if (r1 == 0) goto L44
                com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems r1 = r1.data
                if (r1 == 0) goto L44
                com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo r1 = r1.merchant_info
                goto L45
            L44:
                r1 = r3
            L45:
                if (r1 == 0) goto L70
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r2)
                com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion r0 = (com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion) r0
                com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
                if (r1 == 0) goto L5c
                com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems r1 = r1.data
                if (r1 == 0) goto L5c
                com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo r1 = r1.merchant_info
                if (r1 == 0) goto L5c
                java.lang.String r1 = r1.app_id
                goto L5d
            L5c:
                r1 = r3
            L5d:
                com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r2 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
                if (r2 == 0) goto L6b
                com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems r2 = r2.data
                if (r2 == 0) goto L6b
                com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo r2 = r2.merchant_info
                if (r2 == 0) goto L6b
                java.lang.String r3 = r2.merchant_id
            L6b:
                org.json.JSONObject r6 = r0.getCommonLogParams(r6, r7, r1, r3)
                return r6
            L70:
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r2)
                com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion r0 = (com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion) r0
                com.android.ttcjpaysdk.base.CJPayHostInfo r1 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                if (r1 == 0) goto L7d
                java.lang.String r1 = r1.appId
                goto L7e
            L7d:
                r1 = r3
            L7e:
                com.android.ttcjpaysdk.base.CJPayHostInfo r2 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.hostInfo
                if (r2 == 0) goto L84
                java.lang.String r3 = r2.merchantId
            L84:
                org.json.JSONObject r6 = r0.getCommonLogParams(r6, r7, r1, r3)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion.getCommonLogParams(android.content.Context, java.lang.String):org.json.JSONObject");
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
        
            if (r10 != 8) goto L61;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final org.json.JSONObject getCommonLogParams(android.content.Context r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
            /*
                Method dump skipped, instructions count: 320
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion.getCommonLogParams(android.content.Context, java.lang.String, java.lang.String, java.lang.String):org.json.JSONObject");
        }

        public final JSONObject getCommonLogParamsForRealName(String appId, String frontStyle, String type, String scene) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(frontStyle, CharSequence.class, "com.byted.broadcast.lite"))) {
                    frontStyle = "通用版本一";
                }
                jSONObject.put("front_style", frontStyle);
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(type, CharSequence.class, "com.byted.broadcast.lite"))) {
                    type = "0";
                }
                jSONObject.put("type", type);
                jSONObject.put("scene", scene);
                jSONObject.put("params_for_special", "tppp");
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        @JvmStatic
        public final boolean isLandscape(Configuration newConfig, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (context2 == null) {
                return false;
            }
            CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
            Integer num = cJPayHostInfo != null ? cJPayHostInfo.mScreenOrientationType : null;
            if (num != null && num.intValue() == 0) {
                return false;
            }
            if ((num != null && num.intValue() == 1) || (num != null && num.intValue() == -1)) {
                if (newConfig == null) {
                    if (CJPayBasicUtils.getScreenWidth(context2) <= CJPayBasicUtils.getScreenHeight(context2)) {
                        return false;
                    }
                } else if (newConfig.orientation == 1) {
                    return false;
                }
            } else if (num != null && num.intValue() == 3) {
                if (newConfig == null) {
                    if (CJPayBasicUtils.getScreenWidth(context2) <= CJPayBasicUtils.getScreenHeight(context2)) {
                        return false;
                    }
                } else if (newConfig.orientation == 1) {
                    return false;
                }
            } else {
                if (CJPayScreenOrientationUtil.INSTANCE.getInstance() == null || CJPayScreenOrientationUtil.INSTANCE.getInstance().getOrientation() == 1 || CJPayScreenOrientationUtil.INSTANCE.getInstance().getOrientation() == 9) {
                    return false;
                }
                if (CJPayScreenOrientationUtil.INSTANCE.getInstance().getOrientation() != 0 && CJPayScreenOrientationUtil.INSTANCE.getInstance().getOrientation() != 8) {
                    return false;
                }
            }
            return true;
        }

        @JvmStatic
        public final boolean isExcludeBalanceAndQuickPay(Context context) {
            return (CJPayUIStyleUtils.INSTANCE.isGStyle() || CJPayUIStyleUtils.INSTANCE.isIESStyle() || CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) && ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).isLandscape(null, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
        
            if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() == 0) != false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
        
            if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() == 0) != false) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a2, code lost:
        
            if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r14, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() == 0) != false) goto L43;
         */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void monitorInterfaceParams(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
            /*
                r9 = this;
                java.lang.String r0 = "interfaceType"
                kotlin.jvm.internal.l.d(r10, r0)
                java.lang.String r0 = "serviceName"
                kotlin.jvm.internal.l.d(r11, r0)
                r0 = 1
                r1 = 0
                java.lang.String r2 = "com.byted.broadcast.lite"
                if (r12 == 0) goto L4f
                java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r3, r2)
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                int r3 = r3.length()
                if (r3 <= 0) goto L21
                r3 = 1
                goto L22
            L21:
                r3 = 0
            L22:
                if (r3 == 0) goto L4f
                if (r13 == 0) goto L4f
                java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, r3, r2)
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                int r3 = r3.length()
                if (r3 <= 0) goto L36
                r3 = 1
                goto L37
            L36:
                r3 = 0
            L37:
                if (r3 == 0) goto L4f
                if (r14 == 0) goto L4f
                java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r14, r3, r2)
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                int r3 = r3.length()
                if (r3 <= 0) goto L4b
                r3 = 1
                goto L4c
            L4b:
                r3 = 0
            L4c:
                if (r3 == 0) goto L4f
                return
            L4f:
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                java.lang.Class<java.util.List> r4 = java.util.List.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
                java.util.List r3 = (java.util.List) r3
                if (r12 == 0) goto L71
                java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
                java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r4, r2)
                java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                int r12 = r12.length()
                if (r12 != 0) goto L6e
                r12 = 1
                goto L6f
            L6e:
                r12 = 0
            L6f:
                if (r12 == 0) goto L76
            L71:
                java.lang.String r12 = "aid"
                r3.add(r12)
            L76:
                if (r13 == 0) goto L8b
                java.lang.Class<java.lang.CharSequence> r12 = java.lang.CharSequence.class
                java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, r12, r2)
                java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                int r12 = r12.length()
                if (r12 != 0) goto L88
                r12 = 1
                goto L89
            L88:
                r12 = 0
            L89:
                if (r12 == 0) goto L90
            L8b:
                java.lang.String r12 = "did"
                r3.add(r12)
            L90:
                if (r14 == 0) goto La4
                java.lang.Class<java.lang.CharSequence> r12 = java.lang.CharSequence.class
                java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r14, r12, r2)
                java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                int r12 = r12.length()
                if (r12 != 0) goto La1
                goto La2
            La1:
                r0 = 0
            La2:
                if (r0 == 0) goto La9
            La4:
                java.lang.String r12 = "merchantId"
                r3.add(r12)
            La9:
                org.json.JSONObject r12 = new org.json.JSONObject     // Catch: java.lang.Exception -> Ld5
                r12.<init>()     // Catch: java.lang.Exception -> Ld5
                java.lang.String r13 = "interface_type"
                r12.put(r13, r10)     // Catch: java.lang.Exception -> Ld5
                java.lang.String r10 = "missing_params"
                java.lang.Class<java.lang.Iterable> r13 = java.lang.Iterable.class
                java.lang.Object r13 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r13, r2)     // Catch: java.lang.Exception -> Ld5
                r0 = r13
                java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> Ld5
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 63
                r8 = 0
                java.lang.String r13 = kotlin.collections.s.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Ld5
                r12.put(r10, r13)     // Catch: java.lang.Exception -> Ld5
                com.android.ttcjpaysdk.base.CJPayCallBackCenter r10 = com.android.ttcjpaysdk.base.CJPayCallBackCenter.getInstance()     // Catch: java.lang.Exception -> Ld5
                r10.onMonitor(r11, r12)     // Catch: java.lang.Exception -> Ld5
            Ld5:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.Companion.monitorInterfaceParams(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
        }
    }
}
