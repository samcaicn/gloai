package com.android.ttcjpaysdk.integrated.counter.presenter;

import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.mvp.mvp.BasePresenter;
import com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback;
import com.android.ttcjpaysdk.base.serverevent.ServerEventManager;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayConfirmPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002J*\u0010\u0010\u001a\u00020\b2\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0014J\u001c\u0010\u0015\u001a\u00020\b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0016J\u0006\u0010\u0017\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayConfirmPresenter;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/model/CJPayCounterModel;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJPayConfirmView;", "()V", "startTime", "", "eventUpload", "", "retainInfo", "Lorg/json/JSONObject;", "logTradeConfirm", "time", "isSuccess", "", "logTradeCreate", "tradeConfirm", "params", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "tradeCreate", "", "tradeQuery", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmPresenter extends BasePresenter<CJPayCounterModel, CJPayCounterContract.CJPayConfirmView> {
    private long startTime;

    public final void tradeConfirm(HashMap<String, String> params) {
        l.d(params, "params");
        CJPayCounterModel cJPayCounterModel = (CJPayCounterModel) ZeusTransformUtils.preCheckCast(getModel(), CJPayCounterModel.class, "com.byted.broadcast.lite");
        if (cJPayCounterModel != null) {
            cJPayCounterModel.getTradeConfirmData((Map) ZeusTransformUtils.preCheckCast(params, Map.class, "com.byted.broadcast.lite"), (ICJPayNetWorkCallback) ZeusTransformUtils.preCheckCast(new ICJPayNetWorkCallback<CounterTradeConfirmResponseBean>() { // from class: com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter$tradeConfirm$1
                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public /* synthetic */ void onSuccess(CounterTradeConfirmResponseBean counterTradeConfirmResponseBean) {
                    onSuccess2((CounterTradeConfirmResponseBean) ZeusTransformUtils.preCheckCast(counterTradeConfirmResponseBean, CounterTradeConfirmResponseBean.class, "com.byted.broadcast.lite"));
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public void onFailure(String errorCode, String errorMessage) {
                    long j;
                    CJPayCounterContract.CJPayConfirmView cJPayConfirmView = (CJPayCounterContract.CJPayConfirmView) ZeusTransformUtils.preCheckCast(CJPayConfirmPresenter.this.getRootView(), CJPayCounterContract.CJPayConfirmView.class, "com.byted.broadcast.lite");
                    if (cJPayConfirmView != null) {
                        cJPayConfirmView.tradeConfirmFailure(errorMessage);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = CJPayConfirmPresenter.this.startTime;
                    CJPayConfirmPresenter.this.logTradeConfirm(currentTimeMillis - j, false);
                    CJPayConfirmPresenter.this.startTime = 0L;
                }

                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(CounterTradeConfirmResponseBean result) {
                    long j;
                    CJPayCounterContract.CJPayConfirmView cJPayConfirmView = (CJPayCounterContract.CJPayConfirmView) ZeusTransformUtils.preCheckCast(CJPayConfirmPresenter.this.getRootView(), CJPayCounterContract.CJPayConfirmView.class, "com.byted.broadcast.lite");
                    if (cJPayConfirmView != null) {
                        cJPayConfirmView.tradeConfirmSuccess(result);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = CJPayConfirmPresenter.this.startTime;
                    CJPayConfirmPresenter.this.logTradeConfirm(currentTimeMillis - j, true);
                    CJPayConfirmPresenter.this.startTime = 0L;
                }
            }, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite"));
        }
        this.startTime = System.currentTimeMillis();
    }

    public final void tradeCreate(Map<String, String> params) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        CJPayCounterModel cJPayCounterModel = (CJPayCounterModel) ZeusTransformUtils.preCheckCast(getModel(), CJPayCounterModel.class, "com.byted.broadcast.lite");
        if (cJPayCounterModel != null) {
            cJPayCounterModel.getTradeCreateData(map, (ICJPayNetWorkCallback) ZeusTransformUtils.preCheckCast(new ICJPayNetWorkCallback<CounterResponseBean>() { // from class: com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter$tradeCreate$1
                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public /* synthetic */ void onSuccess(CounterResponseBean counterResponseBean) {
                    onSuccess2((CounterResponseBean) ZeusTransformUtils.preCheckCast(counterResponseBean, CounterResponseBean.class, "com.byted.broadcast.lite"));
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public void onFailure(String errorCode, String errorMessage) {
                    long j;
                    CJPayCounterContract.CJPayConfirmView cJPayConfirmView = (CJPayCounterContract.CJPayConfirmView) ZeusTransformUtils.preCheckCast(CJPayConfirmPresenter.this.getRootView(), CJPayCounterContract.CJPayConfirmView.class, "com.byted.broadcast.lite");
                    if (cJPayConfirmView != null) {
                        cJPayConfirmView.tradeCreateFailure(errorMessage);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = CJPayConfirmPresenter.this.startTime;
                    CJPayConfirmPresenter.this.logTradeCreate(currentTimeMillis - j, false);
                    CJPayConfirmPresenter.this.startTime = 0L;
                }

                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(CounterResponseBean result) {
                    long j;
                    CJPayCounterContract.CJPayConfirmView cJPayConfirmView = (CJPayCounterContract.CJPayConfirmView) ZeusTransformUtils.preCheckCast(CJPayConfirmPresenter.this.getRootView(), CJPayCounterContract.CJPayConfirmView.class, "com.byted.broadcast.lite");
                    if (cJPayConfirmView != null) {
                        cJPayConfirmView.tradeCreateSuccess(result);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = CJPayConfirmPresenter.this.startTime;
                    CJPayConfirmPresenter.this.logTradeCreate(currentTimeMillis - j, true);
                    CJPayConfirmPresenter.this.startTime = 0L;
                }
            }, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite"));
        }
        this.startTime = System.currentTimeMillis();
    }

    public final void tradeQuery() {
        CJPayCounterModel cJPayCounterModel = (CJPayCounterModel) ZeusTransformUtils.preCheckCast(getModel(), CJPayCounterModel.class, "com.byted.broadcast.lite");
        if (cJPayCounterModel != null) {
            cJPayCounterModel.getTradeQueryData(null, null, (ICJPayNetWorkCallback) ZeusTransformUtils.preCheckCast(new ICJPayNetWorkCallback<TradeQueryBean>() { // from class: com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter$tradeQuery$1
                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public /* synthetic */ void onSuccess(TradeQueryBean tradeQueryBean) {
                    onSuccess2((TradeQueryBean) ZeusTransformUtils.preCheckCast(tradeQueryBean, TradeQueryBean.class, "com.byted.broadcast.lite"));
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public void onFailure(String errorCode, String errorMessage) {
                    CJPayCounterContract.CJPayConfirmView cJPayConfirmView = (CJPayCounterContract.CJPayConfirmView) ZeusTransformUtils.preCheckCast(CJPayConfirmPresenter.this.getRootView(), CJPayCounterContract.CJPayConfirmView.class, "com.byted.broadcast.lite");
                    if (cJPayConfirmView != null) {
                        cJPayConfirmView.tradeQueryFailure(errorMessage);
                    }
                }

                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(TradeQueryBean result) {
                    CJPayCounterContract.CJPayConfirmView cJPayConfirmView = (CJPayCounterContract.CJPayConfirmView) ZeusTransformUtils.preCheckCast(CJPayConfirmPresenter.this.getRootView(), CJPayCounterContract.CJPayConfirmView.class, "com.byted.broadcast.lite");
                    if (cJPayConfirmView != null) {
                        cJPayConfirmView.tradeQuerySuccess(result);
                    }
                }
            }, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite"));
        }
    }

    public final void eventUpload(JSONObject retainInfo) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("merchant_id", ShareData.hostInfo.merchantId);
            jSONObject.put("event_code", "retain_counter");
            JSONObject jsonObject = CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(ShareData.getCJPayPayTypeItemInfo().promotion_process, CJPayObject.class, "com.byted.broadcast.lite"));
            if (retainInfo != null) {
                retainInfo.put("position", "home_page");
            }
            JSONObject put = new JSONObject().put("process_info", jsonObject);
            if (retainInfo == null) {
                retainInfo = new JSONObject();
            }
            jSONObject.put("params", put.put("retain_info", retainInfo).toString());
            ServerEventManager.INSTANCE.getInstance().eventUpload(jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTradeConfirm(long time, boolean isSuccess) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_success", isSuccess ? "0" : "1");
            jSONObject.put("time", time);
            CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_rd_trade_confirm_time", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logTradeCreate(long time, boolean isSuccess) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_success", isSuccess ? "0" : "1");
            jSONObject.put("time", time);
            CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_rd_trade_create_time", jSONObject);
        } catch (Exception unused) {
        }
    }
}
