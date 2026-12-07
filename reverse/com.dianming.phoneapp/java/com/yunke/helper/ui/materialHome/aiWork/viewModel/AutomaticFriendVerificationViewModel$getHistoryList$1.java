package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutomaticFriendVerificationViewModel$getHistoryList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel this$0;

    AutomaticFriendVerificationViewModel$getHistoryList$1(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p2)
    {
        super.onError(p2);
        this.this$0.getHistoryLiveData().setError("加载异常");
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
        this.this$0.getHistoryLiveData().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        if ((p5 != null) && (p5.getData() != null)) {
            androidx.lifecycle.MutableLiveData v0_4 = this.this$0.getHistoryLiveData();
            com.yunke.common.net.entity.TjNumber v1_0 = ((com.yunke.entity.YunkePageListCountAndNumberEntity) p5.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "body.data.pageList");
            v0_4.setValueState(v1_0);
            androidx.lifecycle.MutableLiveData v0_1 = this.this$0.getTjNumberLiveData();
            com.yunke.common.net.entity.TjNumber v1_2 = new com.yunke.common.net.entity.TjNumber(0, 0, 3, 0);
            String v2_4 = ((com.yunke.entity.YunkePageListCountAndNumberEntity) p5.getData()).getToday();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "body.data.today");
            v1_2.setToday(v2_4);
            String v5_3 = ((com.yunke.entity.YunkePageListCountAndNumberEntity) p5.getData()).getCumulative();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "body.data.cumulative");
            v1_2.setCumulative(v5_3);
            v0_1.setValue(v1_2);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
