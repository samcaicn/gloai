package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskListViewModel$loadTask$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel a;

    HomeTaskListViewModel$loadTask$1(com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        super.onError(p2);
        this.a.b().setValue(new java.util.ArrayList());
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.b().setValue(new java.util.ArrayList());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        this.a.b().setValue(((com.yunke.entity.YunkeListEntity) p2.getData()).getDataDataList());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
