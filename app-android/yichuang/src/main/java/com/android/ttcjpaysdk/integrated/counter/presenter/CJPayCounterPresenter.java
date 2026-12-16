package com.android.ttcjpaysdk.integrated.counter.presenter;

import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayPageLoadTrace;
import com.android.ttcjpaysdk.base.mvp.mvp.BasePresenter;
import com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback;
import com.android.ttcjpaysdk.base.network.ICJPayParserCallback;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: CJPayCounterPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J&\u0010\r\u001a\u00020\b2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayCounterPresenter;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/model/CJPayCounterModel;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJPayCreateView;", "()V", "startTime", "", "logTradeCreate", "", "time", "isSuccess", "", "monitorTradeCreate", "tradeCreate", "params", "", "", "isCombinePay", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCounterPresenter extends BasePresenter<CJPayCounterModel, CJPayCounterContract.CJPayCreateView> {
    private long startTime;

    public static /* synthetic */ void tradeCreate$default(CJPayCounterPresenter cJPayCounterPresenter, Map map, boolean z, int i, Object obj) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            z = false;
        }
        cJPayCounterPresenter.tradeCreate(map2, z);
    }

    public final void tradeCreate(Map<String, String> params, final boolean isCombinePay) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        CJPayCounterModel cJPayCounterModel = (CJPayCounterModel) ZeusTransformUtils.preCheckCast(getModel(), CJPayCounterModel.class, "com.byted.broadcast.lite");
        if (cJPayCounterModel != null) {
            cJPayCounterModel.getTradeCreateData(map, (ICJPayNetWorkCallback) ZeusTransformUtils.preCheckCast(new ICJPayNetWorkCallback<CounterResponseBean>() { // from class: com.android.ttcjpaysdk.integrated.counter.presenter.CJPayCounterPresenter$tradeCreate$1
                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public /* synthetic */ void onSuccess(CounterResponseBean counterResponseBean) {
                    onSuccess2((CounterResponseBean) ZeusTransformUtils.preCheckCast(counterResponseBean, CounterResponseBean.class, "com.byted.broadcast.lite"));
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public void onFailure(String errorCode, String errorMessage) {
                    long j;
                    CJPayCounterContract.CJPayCreateView cJPayCreateView = (CJPayCounterContract.CJPayCreateView) ZeusTransformUtils.preCheckCast(CJPayCounterPresenter.this.getRootView(), CJPayCounterContract.CJPayCreateView.class, "com.byted.broadcast.lite");
                    if (cJPayCreateView != null) {
                        cJPayCreateView.tradeCreateFailure(errorMessage, isCombinePay);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = CJPayCounterPresenter.this.startTime;
                    long j2 = currentTimeMillis - j;
                    CJPayCounterPresenter.this.monitorTradeCreate(j2, false);
                    CJPayCounterPresenter.this.logTradeCreate(j2, false);
                    CJPayCounterPresenter.this.startTime = 0L;
                }

                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(CounterResponseBean result) {
                    long j;
                    CJPayCounterContract.CJPayCreateView cJPayCreateView = (CJPayCounterContract.CJPayCreateView) ZeusTransformUtils.preCheckCast(CJPayCounterPresenter.this.getRootView(), CJPayCounterContract.CJPayCreateView.class, "com.byted.broadcast.lite");
                    if (cJPayCreateView != null) {
                        cJPayCreateView.tradeCreateSuccess(result, isCombinePay);
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = CJPayCounterPresenter.this.startTime;
                    long j2 = currentTimeMillis - j;
                    CJPayCounterPresenter.this.monitorTradeCreate(j2, true);
                    CJPayCounterPresenter.this.logTradeCreate(j2, true);
                    CJPayCounterPresenter.this.startTime = 0L;
                }
            }, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite"), (ICJPayParserCallback) ZeusTransformUtils.preCheckCast(new ICJPayParserCallback() { // from class: com.android.ttcjpaysdk.integrated.counter.presenter.CJPayCounterPresenter$tradeCreate$2
                @Override // com.android.ttcjpaysdk.base.network.ICJPayParserCallback
                public void onParseEnd() {
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayParserCallback
                public void onParseStart() {
                    CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.INTEGRATED_COUNTER, CJPayPageLoadTrace.Section.PARSER);
                }
            }, ICJPayParserCallback.class, "com.byted.broadcast.lite"));
        }
        this.startTime = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void monitorTradeCreate(long time, boolean isSuccess) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_success", isSuccess ? "0" : "1");
            jSONObject.put("time", time);
            CJPayCallBackCenter.getInstance().onMonitor("wallet_rd_trade_create_time", jSONObject);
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
