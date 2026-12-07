package com.yunke.helper.service;
public final class BackgroundService$updatePendingReply$1 extends com.yunke.net.a {

    BackgroundService$updatePendingReply$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_3 = new StringBuilder();
        v0_3.append("----updatePendingReply----onError---");
        v0_3.append(v3_2);
        com.yunke.util.j.c("BackgroundService", v0_3.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.util.j.c("BackgroundService", "----updatePendingReply----onSuccess");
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
        com.yunke.util.j.c("BackgroundService", "----updatePendingReply----onFailure---");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
