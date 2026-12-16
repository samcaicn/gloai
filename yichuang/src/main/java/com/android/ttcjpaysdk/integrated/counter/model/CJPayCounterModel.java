package com.android.ttcjpaysdk.integrated.counter.model;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback;
import com.android.ttcjpaysdk.base.network.ICJPayParserCallback;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.BizContentRequestParams;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmBizContentParams;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBizContentParams;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayCounterModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tJ.\u0010\n\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tJ0\u0010\r\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tJ:\u0010\r\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ:\u0010\u0010\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00052\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\t¨\u0006\u0013"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/model/CJPayCounterModel;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "()V", "getPayParams", "", "T", CJOuterPayManager.KEY_TOKEN, "", "callback", "Lcom/android/ttcjpaysdk/base/network/ICJPayNetWorkCallback;", "getTradeConfirmData", "params", "", "getTradeCreateData", "parserCallback", "Lcom/android/ttcjpaysdk/base/network/ICJPayParserCallback;", "getTradeQueryData", "bdPayParamJson", "Lorg/json/JSONObject;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCounterModel extends MvpModel {
    public final <T> void getTradeCreateData(Map<String, String> params, ICJPayNetWorkCallback<T> callback) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        ICJPayNetWorkCallback<T> iCJPayNetWorkCallback = (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite");
        l.d(iCJPayNetWorkCallback, "callback");
        getTradeCreateData(map, iCJPayNetWorkCallback, null);
    }

    public final <T> void getTradeCreateData(Map<String, String> params, ICJPayNetWorkCallback<T> callback, ICJPayParserCallback parserCallback) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        ICJPayNetWorkCallback iCJPayNetWorkCallback = (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite");
        ICJPayParserCallback iCJPayParserCallback = (ICJPayParserCallback) ZeusTransformUtils.wrapperContextForParams(parserCallback, ICJPayParserCallback.class, "com.byted.broadcast.lite");
        l.d(iCJPayNetWorkCallback, "callback");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setTraceId("");
        BizContentRequestParams bizContentRequestParams = new BizContentRequestParams();
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        bizContentRequestParams.params = cJPayHostInfo != null ? cJPayHostInfo.getRequestParams() : null;
        if (map != null && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(map.get(NotificationCompat.CATEGORY_SERVICE), CharSequence.class, "com.byted.broadcast.lite"))) {
            bizContentRequestParams.service = (String) ZeusTransformUtils.preCheckCast(map.get(NotificationCompat.CATEGORY_SERVICE), String.class, "com.byted.broadcast.lite");
        }
        String hostHttpUrl = CJPayCommonParamsBuildUtils.INSTANCE.getHostHttpUrl(true, "/gateway-cashier2/tp/cashier/trade_create");
        addRequest(CJPayNetworkManager.postForm(hostHttpUrl, CJPayCommonParamsBuildUtils.INSTANCE.getHttpData("tp.cashier.trade_create", bizContentRequestParams.toJsonString(), null), CJPayCommonParamsBuildUtils.INSTANCE.getNetHeaderData(hostHttpUrl, "tp.cashier.trade_create"), iCJPayNetWorkCallback, iCJPayParserCallback));
        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
        String str = CJPayHostInfo.aid;
        String str2 = CJPayHostInfo.did;
        CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
        companion.monitorInterfaceParams("聚合_create", "wallet_rd_create_interface_params_verify", str, str2, cJPayHostInfo2 != null ? cJPayHostInfo2.merchantId : null);
    }

    public final <T> void getTradeConfirmData(Map<String, String> params, ICJPayNetWorkCallback<T> callback) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        ICJPayNetWorkCallback iCJPayNetWorkCallback = (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite");
        l.d(map, "params");
        l.d(iCJPayNetWorkCallback, "callback");
        if (ShareData.checkoutResponseBean == null) {
            return;
        }
        CounterTradeConfirmBizContentParams tradeConfirmBizContentParams = CJPayCommonParamsBuildUtils.INSTANCE.getTradeConfirmBizContentParams(ShareData.checkoutResponseBean, (String) ZeusTransformUtils.preCheckCast(map.get("scene"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(map.get("pay_type"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(map.get("card_no"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(map.get("promotion_process"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(map.get("combine_type"), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(map.get("credit_pay_installment"), String.class, "com.byted.broadcast.lite"));
        String hostHttpUrl = CJPayCommonParamsBuildUtils.INSTANCE.getHostHttpUrl(true, "/gateway-cashier2/tp/cashier/trade_confirm");
        addRequest(CJPayNetworkManager.postForm(hostHttpUrl, CJPayCommonParamsBuildUtils.INSTANCE.getHttpData("tp.cashier.trade_confirm", tradeConfirmBizContentParams != null ? tradeConfirmBizContentParams.toJsonString() : null, null), CJPayCommonParamsBuildUtils.INSTANCE.getNetHeaderData(hostHttpUrl, "tp.cashier.trade_confirm"), iCJPayNetWorkCallback));
        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
        String str = CJPayHostInfo.aid;
        String str2 = CJPayHostInfo.did;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        companion.monitorInterfaceParams("聚合_confirm", "wallet_rd_confirm_interface_params_verify", str, str2, cJPayHostInfo != null ? cJPayHostInfo.merchantId : null);
    }

    public final <T> void getTradeQueryData(Map<String, String> params, JSONObject bdPayParamJson, ICJPayNetWorkCallback<T> callback) {
        String str;
        MultiPayTypeItems multiPayTypeItems;
        TradeInfo tradeInfo;
        ICJPayNetWorkCallback iCJPayNetWorkCallback = (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite");
        l.d(iCJPayNetWorkCallback, "callback");
        if (ShareData.checkoutResponseBean == null) {
            return;
        }
        TradeQueryBizContentParams tradeQueryBizContentParams = new TradeQueryBizContentParams();
        CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
        if (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (tradeInfo = multiPayTypeItems.trade_info) == null || (str = tradeInfo.trade_no) == null) {
            str = "";
        }
        tradeQueryBizContentParams.trade_no = str;
        tradeQueryBizContentParams.byte_pay_param = bdPayParamJson;
        String hostHttpUrl = CJPayCommonParamsBuildUtils.INSTANCE.getHostHttpUrl(false, "/gateway-cashier2/tp/cashier/trade_query");
        addRequest(CJPayNetworkManager.postForm(hostHttpUrl, CJPayCommonParamsBuildUtils.INSTANCE.getHttpData("tp.cashier.trade_query", tradeQueryBizContentParams.toJsonString(), null), CJPayCommonParamsBuildUtils.INSTANCE.getNetHeaderData(hostHttpUrl, "tp.cashier.trade_query"), iCJPayNetWorkCallback));
        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
        String str2 = CJPayHostInfo.aid;
        String str3 = CJPayHostInfo.did;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        companion.monitorInterfaceParams("聚合_query", "wallet_rd_query_interface_params_verify", str2, str3, cJPayHostInfo != null ? cJPayHostInfo.merchantId : null);
    }

    public final <T> void getPayParams(String token, ICJPayNetWorkCallback<T> callback) {
        ICJPayNetWorkCallback iCJPayNetWorkCallback = (ICJPayNetWorkCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite");
        l.d(iCJPayNetWorkCallback, "callback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("method", "query_sdk_param");
        if (token == null) {
            token = "";
        }
        jSONObject.put(CJOuterPayManager.KEY_TOKEN, token);
        String hostHttpUrl = CJPayCommonParamsBuildUtils.INSTANCE.getHostHttpUrl(false, "/gateway-u");
        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        addRequest(CJPayNetworkManager.postForm(hostHttpUrl, companion.getHttpData("tp.cashdesk.query_trade_by_token", jSONObject2, cJPayHostInfo != null ? cJPayHostInfo.appId : null), CJPayCommonParamsBuildUtils.INSTANCE.getNetHeaderData(hostHttpUrl, "tp.cashdesk.query_trade_by_token"), iCJPayNetWorkCallback));
    }
}
