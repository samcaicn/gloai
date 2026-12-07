package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialHomeSearchViewModel$searchMaterial$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel a;

    MaterialHomeSearchViewModel$searchMaterial$1(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.c().setError("加载异常");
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
        this.a.c().setError("网络异常");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if ((p3 == null) || ((p3.getData() == null) || (((com.yunke.common.net.entity.HomeMaterialEntity) p3.getData()).getPageList() == null))) {
            this.a.c().setError("加载异常");
            return;
        } else {
            com.yunke.helper.utils.MutableLiveDataStatus v0_2 = this.a.c();
            java.util.List v3_5 = ((com.yunke.common.net.entity.HomeMaterialEntity) p3.getData()).getPageList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "body.data.pageList");
            v0_2.setValueState(v3_5);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
