package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialLabelSettingViewModel$addLabel$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel a;

    MaterialLabelSettingViewModel$addLabel$1(com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.a.h().setValue(Integer.valueOf(-1));
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        this.a.h().setValue(Integer.valueOf(1));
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
        this.a.h().setValue(Integer.valueOf(-2));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
