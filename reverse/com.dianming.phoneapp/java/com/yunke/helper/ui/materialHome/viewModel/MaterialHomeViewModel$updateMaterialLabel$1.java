package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialHomeViewModel$updateMaterialLabel$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel a;
    final synthetic int b;

    MaterialHomeViewModel$updateMaterialLabel$1(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.f().setValue(Integer.valueOf(21));
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.f().setValue(Integer.valueOf(this.b));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.f().setValue(Integer.valueOf(-1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
