package com.yunke.helper.ui.materialHome.viewModel;
public final class NewGroupTaskViewModel$getVipInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel a;

    NewGroupTaskViewModel$getVipInfo$1(com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        p4.getData();
        com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel v1 = this.a;
        com.yunke.common.utils.b0.s("key_vip_info", com.yunke.util.GsonUtils.a.d(p4.getData()));
        v1.d().setValue(p4.getData());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
