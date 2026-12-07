package com.yunke.helper.service;
public final class WindowDataUpdateService$getContactInfo$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WindowDataUpdateService a;
    final synthetic com.yunke.common.net.request.WxCustomerBody b;

    WindowDataUpdateService$getContactInfo$2(com.yunke.helper.service.WindowDataUpdateService p1, com.yunke.common.net.request.WxCustomerBody p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.common.net.request.WxCustomerBody v0_2 = this.a;
        String v1_3 = ((com.yunke.common.net.entity.YunkeContactInfoEntity) p4.getData()).getInfo().getPlanCustomerId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "body.data.info.planCustomerId");
        com.yunke.helper.service.WindowDataUpdateService.a(v0_2, v1_3, this.b);
        org.greenrobot.eventbus.EventBus.getDefault().postSticky(p4.getData());
        com.yunke.helper.service.WindowDataUpdateService.c(this.a, this.b);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
