package com.yunke.helper.ui.notificationAuto;
public final class NotificationSendAutoService$pushPopMsg$1 extends com.yunke.net.a {

    NotificationSendAutoService$pushPopMsg$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p4)
    {
        super.onError(p4);
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("----onError--");
        v1_2.append(v4_2);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("----onSuccess--");
        v1_2.append(v4_2);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.LogUtils.a.c("----网络异常");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
