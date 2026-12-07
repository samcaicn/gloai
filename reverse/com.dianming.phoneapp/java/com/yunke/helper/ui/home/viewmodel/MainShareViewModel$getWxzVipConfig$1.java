package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$getWxzVipConfig$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel a;

    MainShareViewModel$getWxzVipConfig$1(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        this.a.q().setValue("standard");
        this.a.j0("standard");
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
        this.a.q().setValue("standard");
        this.a.j0("standard");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "body");
        this.a.P().setValue(p6.getData());
        if ((p6.getData() != null) && (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.VipInfoEntity) p6.getData()).getIsVip(), "1"))) {
            String v0_7 = new java.util.HashMap();
            v0_7.put("time", String.valueOf(System.currentTimeMillis()));
            if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.VipInfoEntity) p6.getData()).getWxzType())) {
                this.a.q().setValue(((com.yunke.common.net.entity.VipInfoEntity) p6.getData()).getWxzType());
                com.yunke.util.GsonUtils v1_9 = this.a;
                StringBuilder v3_5 = ((com.yunke.common.net.entity.VipInfoEntity) p6.getData()).getWxzType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "body.data.wxzType");
                v1_9.j0(v3_5);
                String v6_3 = ((com.yunke.common.net.entity.VipInfoEntity) p6.getData()).getWxzType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "body.data.wxzType");
                v0_7.put("config", v6_3);
            } else {
                this.a.q().setValue("standard");
                v0_7.put("config", "standard");
                this.a.j0("standard");
            }
            com.yunke.util.GsonUtils v1_12 = com.yunke.util.GsonUtils.a;
            String v2_2 = v1_12.d(v0_7);
            StringBuilder v3_7 = new StringBuilder();
            v3_7.append("设置map记录");
            v3_7.append(v2_2);
            com.yunke.util.LogUtils.a.c(v3_7.toString());
            com.yunke.common.utils.b0.s("key_enterprise_vip", v1_12.d(v0_7));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
