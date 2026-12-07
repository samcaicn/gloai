package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialLabelSettingViewModel$updateLabel$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic String b;
    final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel c;

    MaterialLabelSettingViewModel$updateLabel$1(String p1, String p2, com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        this.c.h().setValue(Integer.valueOf(-1));
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.common.net.entity.MaterialGroupNameEntity v2_1 = new com.yunke.common.net.entity.MaterialGroupNameEntity();
        v2_1.setId(this.a);
        v2_1.setName(this.b);
        this.c.i().setValue(v2_1);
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
        this.c.h().setValue(Integer.valueOf(-2));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
