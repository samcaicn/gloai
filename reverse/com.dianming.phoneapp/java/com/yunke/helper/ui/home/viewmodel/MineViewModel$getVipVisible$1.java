package com.yunke.helper.ui.home.viewmodel;
public final class MineViewModel$getVipVisible$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MineViewModel a;

    MineViewModel$getVipVisible$1(com.yunke.helper.ui.home.viewmodel.MineViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        this.a.i().setValue(Integer.valueOf(3));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        this.a.i().setValue(Integer.valueOf(1));
        this.a.k().setValue(Boolean.valueOf(android.text.TextUtils.equals("0", ((com.yunke.common.net.entity.OnOffSettingEntity) p3.getData()).getWxz_vip_show())));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
