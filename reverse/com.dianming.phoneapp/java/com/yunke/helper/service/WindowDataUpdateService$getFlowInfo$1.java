package com.yunke.helper.service;
public final class WindowDataUpdateService$getFlowInfo$1 extends com.yunke.net.a {
    final synthetic String a;

    WindowDataUpdateService$getFlowInfo$1(String p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        if ((p3.getData() != null) && (((com.yunke.common.net.entity.GenjinEntity) p3.getData()).getCutomerTags() != null)) {
            com.yunke.helper.event.WxCustomerLabels v0_2 = new com.yunke.helper.event.WxCustomerLabels();
            v0_2.setCustomerId(this.a);
            v0_2.setCutomerTags(((com.yunke.common.net.entity.GenjinEntity) p3.getData()).getCutomerTags());
            org.greenrobot.eventbus.EventBus.getDefault().postSticky(v0_2);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
