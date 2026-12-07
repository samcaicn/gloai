package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskViewModel$loadTaskData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel a;
    final synthetic String b;

    HomeTaskViewModel$loadTaskData$1(com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        this.a.h().setError("加载异常");
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.h().setError("网络异常");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v0_3 = this.a.h();
        String v1_3 = ((com.yunke.entity.YunkeListEntity) p4.getData()).getDataDataList();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "body.data.dataDataList");
        v0_3.setValueState(v1_3);
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel.a(this.a, p4, this.b);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
