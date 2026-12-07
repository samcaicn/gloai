package com.yunke.helper.service;
public final class AutoOpenAiManagerService$getVip$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.AutoOpenAiManagerService a;
    final synthetic com.yunke.repository.model.GetChooseEnterpriseBodyModel b;
    final synthetic String c;

    AutoOpenAiManagerService$getVip$1(com.yunke.helper.service.AutoOpenAiManagerService p1, com.yunke.repository.model.GetChooseEnterpriseBodyModel p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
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
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        com.yunke.util.j.c("AutoOpenAiManagerService---getVipInfo--", new com.google.gson.Gson().toJson(p3.getData()));
        if ((p3.getData() != null) && (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.VipInfoEntity) p3.getData()).getIsVip(), "1"))) {
            com.yunke.helper.service.AutoOpenAiManagerService v3_3 = ((com.yunke.common.net.entity.VipInfoEntity) p3.getData()).getWxzType();
            if ((!android.text.TextUtils.isEmpty(v3_3)) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_3, "smartHosting"))) {
                this.a.r(this.b, this.c);
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
