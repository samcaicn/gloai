package com.yunke.helper.autoTask;
public final class AiTaskAutoUtil$processLocalFiles$2$1 implements com.yunke.service.FilesCopyCallBack {
    final synthetic kotlinx.coroutines.CancellableContinuation a;

    AiTaskAutoUtil$processLocalFiles$2$1(kotlinx.coroutines.CancellableContinuation p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        Object v0_1 = new StringBuilder();
        v0_1.append("本地文件复制失败: ");
        v0_1.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_1.toString());
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.FALSE));
        }
        return;
    }

    public void b()
    {
        com.yunke.util.j.c("AutoTaskQueueService", "本地文件复制成功");
        if (this.a.isActive()) {
            this.a.resumeWith(kotlin.Result.constructor-impl(Boolean.TRUE));
        }
        return;
    }
}
