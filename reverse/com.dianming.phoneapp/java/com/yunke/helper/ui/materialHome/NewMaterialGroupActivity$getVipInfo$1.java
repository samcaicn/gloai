package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity$getVipInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.NewMaterialGroupActivity a;

    NewMaterialGroupActivity$getVipInfo$1(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        p4.getData();
        com.yunke.helper.ui.materialHome.NewMaterialGroupActivity v1 = this.a;
        com.yunke.common.utils.b0.s("key_vip_info", com.yunke.util.GsonUtils.a.d(p4.getData()));
        com.yunke.common.net.entity.VipInfoEntity v4_1 = p4.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.data");
        v1.putVipType(((com.yunke.common.net.entity.VipInfoEntity) v4_1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
