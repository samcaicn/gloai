package com.yunke.helper.service;
public final class WindowDataUpdateService$getCustomerLable$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.WindowDataUpdateService a;
    final synthetic String b;
    final synthetic com.yunke.common.net.request.WxCustomerBody c;

    WindowDataUpdateService$getCustomerLable$1(com.yunke.helper.service.WindowDataUpdateService p1, String p2, com.yunke.common.net.request.WxCustomerBody p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        org.greenrobot.eventbus.EventBus.getDefault().postSticky(p3.getData());
        com.yunke.helper.service.WindowDataUpdateService.b(this.a, this.b, this.c);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
