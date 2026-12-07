package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialHomeSearchViewModel$getGroupName$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel a;

    MaterialHomeSearchViewModel$getGroupName$1(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if ((p2 != null) && ((p2.getData() != null) && (((com.yunke.common.net.entity.MaterialGroupAllListEntity) p2.getData()).getList() != null))) {
            this.a.b().setValue(((com.yunke.common.net.entity.MaterialGroupAllListEntity) p2.getData()).getList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
