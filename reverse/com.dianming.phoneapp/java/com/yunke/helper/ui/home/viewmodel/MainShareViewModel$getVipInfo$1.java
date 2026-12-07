package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel$getVipInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel a;

    MainShareViewModel$getVipInfo$1(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p1)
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

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "body");
        com.yunke.common.utils.b0.s("key_vip_info", new com.google.gson.Gson().toJson(p5.getData()));
        com.yunke.util.j.c("---getVipInfo--", new com.google.gson.Gson().toJson(p5.getData()));
        this.a.P().setValue(p5.getData());
        if ((p5.getData() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getIsVip(), "1"))) {
            this.a.I().setValue(Boolean.FALSE);
            return;
        } else {
            com.yunke.helper.ui.home.viewmodel.MainShareViewModel v1_21;
            String v0_16 = this.a.I();
            if ((!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getVipType())) && ((((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getMemberType() == null) || (((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getMemberType().getType() != 2))) {
                v1_21 = 0;
            } else {
                v1_21 = 1;
            }
            v0_16.setValue(Boolean.valueOf(v1_21));
            String v0_19 = new java.util.HashMap();
            v0_19.put("time", String.valueOf(System.currentTimeMillis()));
            if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getWxzType())) {
                this.a.q().setValue(((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getWxzType());
                com.yunke.helper.ui.home.viewmodel.MainShareViewModel v1_2 = ((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getWxzType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "body.data.wxzType");
                v0_19.put("config", v1_2);
                com.yunke.helper.ui.home.viewmodel.MainShareViewModel v1_3 = this.a;
                String v5_3 = ((com.yunke.common.net.entity.VipInfoEntity) p5.getData()).getWxzType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "body.data.wxzType");
                v1_3.j0(v5_3);
            } else {
                this.a.q().setValue("standard");
                v0_19.put("config", "standard");
                this.a.j0("standard");
            }
            com.yunke.common.utils.b0.s("key_enterprise_vip", com.yunke.util.GsonUtils.a.d(v0_19));
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
