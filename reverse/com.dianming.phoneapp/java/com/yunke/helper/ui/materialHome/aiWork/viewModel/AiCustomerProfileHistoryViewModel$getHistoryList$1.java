package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiCustomerProfileHistoryViewModel$getHistoryList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel a;

    AiCustomerProfileHistoryViewModel$getHistoryList$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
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
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        if ((p2 != null) && (p2.getData() != null)) {
            this.a.c().setValue(((com.yunke.entity.YunkePageListCountEntity) p2.getData()).getPageList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
