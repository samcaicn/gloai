package com.yunke.helper.ui.home.viewmodel;
public final class MineViewModel$getVipInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MineViewModel a;

    MineViewModel$getVipInfo$1(com.yunke.helper.ui.home.viewmodel.MineViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        p3.getData();
        this.a.h().setValue(p3.getData());
        com.yunke.common.utils.b0.s("key_vip_info", com.yunke.util.GsonUtils.a.d(p3.getData()));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
