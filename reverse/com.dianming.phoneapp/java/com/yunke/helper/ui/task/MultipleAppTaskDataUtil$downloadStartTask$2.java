package com.yunke.helper.ui.task;
public final class MultipleAppTaskDataUtil$downloadStartTask$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.TaskEntity a;
    final synthetic java.util.ArrayList b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;
    final synthetic com.yunke.service.DownloadResourcesCallBack d;

    MultipleAppTaskDataUtil$downloadStartTask$2(com.yunke.common.net.entity.TaskEntity p1, java.util.ArrayList p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.service.DownloadResourcesCallBack p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void a(String p3)
    {
        if (p3 == null) {
            p3 = "msg为空";
        }
        com.yunke.service.DownloadResourcesCallBack v0_6 = new StringBuilder();
        v0_6.append("-------下载失败333 ");
        v0_6.append(p3);
        com.yunke.util.j.c("wxz", v0_6.toString());
        com.yunke.helper.util.f.a("下载失败!");
        com.yunke.util.j.c("AutoTaskQueueService", "-------下载失败");
        if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
            com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
        }
        this.d.a("下载失败!");
        return;
    }

    public void b(java.util.ArrayList p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "data");
        com.yunke.util.j.c("AutoTaskQueueService", "----下载成功去执行任务333---");
        com.yunke.helper.ui.task.TaskDataUtils.q(com.yunke.helper.ui.task.TaskDataUtils.a, 0, this.a, this.b, 0, this.c, 0, 32, 0);
        return;
    }
}
