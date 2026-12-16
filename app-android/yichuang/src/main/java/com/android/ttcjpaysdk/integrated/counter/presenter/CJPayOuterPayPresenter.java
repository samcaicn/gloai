package com.android.ttcjpaysdk.integrated.counter.presenter;

import com.android.ttcjpaysdk.base.mvp.mvp.BasePresenter;
import com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.data.OuterPayParamResponseBean;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CJPayOuterPayPresenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayOuterPayPresenter;", "Lcom/android/ttcjpaysdk/base/mvp/mvp/BasePresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/model/CJPayCounterModel;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJOuterPayParamsView;", "()V", "tradePayParams", "", CJOuterPayManager.KEY_TOKEN, "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayOuterPayPresenter extends BasePresenter<CJPayCounterModel, CJPayCounterContract.CJOuterPayParamsView> {
    public final void tradePayParams(String token) {
        CJPayCounterModel cJPayCounterModel = (CJPayCounterModel) ZeusTransformUtils.preCheckCast(getModel(), CJPayCounterModel.class, "com.byted.broadcast.lite");
        if (cJPayCounterModel != null) {
            cJPayCounterModel.getPayParams(token, (ICJPayNetWorkCallback) ZeusTransformUtils.preCheckCast(new ICJPayNetWorkCallback<OuterPayParamResponseBean>() { // from class: com.android.ttcjpaysdk.integrated.counter.presenter.CJPayOuterPayPresenter$tradePayParams$1
                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public /* synthetic */ void onSuccess(OuterPayParamResponseBean outerPayParamResponseBean) {
                    onSuccess2((OuterPayParamResponseBean) ZeusTransformUtils.preCheckCast(outerPayParamResponseBean, OuterPayParamResponseBean.class, "com.byted.broadcast.lite"));
                }

                /* renamed from: onSuccess, reason: avoid collision after fix types in other method */
                public void onSuccess2(OuterPayParamResponseBean result) {
                    CJPayCounterContract.CJOuterPayParamsView cJOuterPayParamsView = (CJPayCounterContract.CJOuterPayParamsView) ZeusTransformUtils.preCheckCast(CJPayOuterPayPresenter.this.getRootView(), CJPayCounterContract.CJOuterPayParamsView.class, "com.byted.broadcast.lite");
                    if (cJOuterPayParamsView != null) {
                        cJOuterPayParamsView.getPayParamsSuccess(result);
                    }
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayNetWorkCallback
                public void onFailure(String errorCode, String errorMessage) {
                    CJPayCounterContract.CJOuterPayParamsView cJOuterPayParamsView = (CJPayCounterContract.CJOuterPayParamsView) ZeusTransformUtils.preCheckCast(CJPayOuterPayPresenter.this.getRootView(), CJPayCounterContract.CJOuterPayParamsView.class, "com.byted.broadcast.lite");
                    if (cJOuterPayParamsView != null) {
                        cJOuterPayParamsView.getPayParamsFailure(errorMessage);
                    }
                }
            }, ICJPayNetWorkCallback.class, "com.byted.broadcast.lite"));
        }
    }
}
