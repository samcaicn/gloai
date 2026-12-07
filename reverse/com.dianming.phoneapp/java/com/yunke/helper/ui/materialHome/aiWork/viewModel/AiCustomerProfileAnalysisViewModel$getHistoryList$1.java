package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiCustomerProfileAnalysisViewModel$getHistoryList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel a;

    AiCustomerProfileAnalysisViewModel$getHistoryList$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.a.getHistoryLiveData().setError("加载异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.getHistoryLiveData().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 != null) && (p3.getData() != null)) {
            com.yunke.helper.utils.MutableLiveDataStatus v0_2 = this.a.getHistoryLiveData();
            java.util.ArrayList v3_1 = ((com.yunke.entity.YunkePageListCountEntity) p3.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.data.pageList");
            v0_2.setValueState(v3_1);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
