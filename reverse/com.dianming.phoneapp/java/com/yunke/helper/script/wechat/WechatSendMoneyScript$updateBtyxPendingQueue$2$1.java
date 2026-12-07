package com.yunke.helper.script.wechat;
public final class WechatSendMoneyScript$updateBtyxPendingQueue$2$1 extends com.yunke.net.a {
    final synthetic kotlinx.coroutines.CompletableDeferred a;

    WechatSendMoneyScript$updateBtyxPendingQueue$2$1(kotlinx.coroutines.CompletableDeferred p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p4)
    {
        super.onError(p4);
        Boolean v0_2 = com.yunke.helper.script.Script.a.n();
        kotlinx.coroutines.CompletableDeferred v4_3 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("--updateBtyxPendingQueue-onError--");
        v1_2.append(v4_3);
        com.yunke.util.j.c(v0_2, v1_2.toString());
        this.a.complete(Boolean.TRUE);
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p4)
    {
        Boolean v0_2 = com.yunke.helper.script.Script.a.n();
        kotlinx.coroutines.CompletableDeferred v4_3 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("--updateBtyxPendingQueue-onSuccess--");
        v1_2.append(v4_3);
        com.yunke.util.j.c(v0_2, v1_2.toString());
        this.a.complete(Boolean.TRUE);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        kotlinx.coroutines.CompletableDeferred v3_3 = com.yunke.helper.script.Script.a.n();
        Boolean v4_3 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("--updateBtyxPendingQueue-onFailure--");
        v0_2.append(v4_3);
        com.yunke.util.j.c(v3_3, v0_2.toString());
        this.a.complete(Boolean.FALSE);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
