package com.yunke.helper.service;
public final class AutoOpenAiManagerService$openOrClosed$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.service.AutoOpenAiManagerService a;

    AutoOpenAiManagerService$openOrClosed$1(com.yunke.helper.service.AutoOpenAiManagerService p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        com.yunke.util.j.a("AutoOpenAiManagerService", "--openOrClosed---关闭失败");
        this.a.g();
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        if (!com.yunke.helper.service.AutoOpenAiManagerService$Companion.a(com.yunke.helper.service.AutoOpenAiManagerService.c)) {
            if ((p2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p2.getCode(), "10000"))) {
                this.a.g();
            }
            return;
        } else {
            com.yunke.util.j.a("AutoOpenAiManagerService", "服务已停止，忽略关闭回调");
            return;
        }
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
        com.yunke.util.j.a("AutoOpenAiManagerService", "--openOrClosed---关闭失败1");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
