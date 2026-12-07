package com.yunke.helper.ui.home;
public final class OnlineCustomerServiceActivity$onResume$1 extends com.yunke.net.a {

    OnlineCustomerServiceActivity$onResume$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        p2.getData();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
