package com.android.ttcjpaysdk.integrated.counter.presenter;

import com.android.ttcjpaysdk.base.mvp.mvp.BasePresenter;
import com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: CJPayCompletePresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayCompletePresenter;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/model/CJPayCounterModel;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJPayQueryView;", "()V", "tradeQuery", "", "params", "", "", "bdPayParamJson", "Lorg/json/JSONObject;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCompletePresenter extends BasePresenter<CJPayCounterModel, CJPayCounterContract.CJPayQueryView> {
    public final void tradeQuery(Map<String, String> params, JSONObject bdPayParamJson) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        CJPayCounterModel cJPayCounterModel = (CJPayCounterModel) ZeusTransformUtils.preCheckCast(getModel(), CJPayCounterModel.class, "com.byted.broadcast.lite");
        if (cJPayCounterModel != null) {
            cJPayCounterModel.getTradeQueryData(map, bdPayParamJson, (ICJPayNetWorkCallback) ZeusTransformUtils.preCheckCast(new ICJPayNetWorkCallback<TradeQueryBean>() { // from class: com.android.ttcjpaysdk.integrated.counter.presenter.CJPayCompletePresenter$tradeQuery$1
                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public /* synthetic */ void onSuccess(TradeQueryBean tradeQueryBean) {
                    onSuccess2((TradeQueryBean) ZeusTransformUtils.preCheckCast(tradeQueryBean, TradeQueryBean.class, "com.byted.broadcast.lite"));
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public void onFailure(String errorCode, String errorMessage) {
                    CJPayCounterContract.CJPayQueryView cJPayQueryView = (CJPayCounterContract.CJPayQueryView) ZeusTransformUtils.preCheckCast(CJPayCompletePresenter.this.getRootView(), CJPayCounterContract.CJPayQueryView.class, "com.byted.broadcast.lite");
                    if (cJPayQueryView != null) {
                        cJPayQueryView.tradeQueryFailure(errorMessage);
                    }
                }

                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(TradeQueryBean result) {
                    CJPayCounterContract.CJPayQueryView cJPayQueryView = (CJPayCounterContract.CJPayQueryView) ZeusTransformUtils.preCheckCast(CJPayCompletePresenter.this.getRootView(), CJPayCounterContract.CJPayQueryView.class, "com.byted.broadcast.lite");
                    if (cJPayQueryView != null) {
                        cJPayQueryView.tradeQuerySuccess(result);
                    }
                }
            }, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite"));
        }
    }
}
