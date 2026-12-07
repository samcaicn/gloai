package com.yunke.helper.autoTask;
public final class AiTaskAutoUtil$processNetworkFiles$2$1 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    AiTaskAutoUtil$processNetworkFiles$2$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        Object v0_1 = new StringBuilder();
        v0_1.append("网络资源下载失败: ");
        v0_1.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_1.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }

    public void b(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        com.yunke.util.j.c("AutoTaskQueueService", "网络资源下载成功");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
        }
        return;
    }
}
