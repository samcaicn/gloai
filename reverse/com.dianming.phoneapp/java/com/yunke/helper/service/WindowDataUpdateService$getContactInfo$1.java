package com.yunke.helper.service;
public final class WindowDataUpdateService$getContactInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.request.WxCustomerBody a;

    WindowDataUpdateService$getContactInfo$1(com.yunke.common.net.request.WxCustomerBody p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStringDataEntity p2)
    {
        super.onError(p2);
        com.yunke.util.j.c("wxz", "----更新失败--");
        return;
    }

    public void b(com.yunke.entity.YunkeStringDataEntity p3)
    {
        com.yunke.util.j.c("wxz", "----更新成功");
        if ((p3 != null) && (!android.text.TextUtils.isEmpty(p3.getData()))) {
            this.a.setId(p3.getData());
            org.greenrobot.eventbus.EventBus.getDefault().postSticky(this.a);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c("wxz", "----更新网络错误");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }
}
