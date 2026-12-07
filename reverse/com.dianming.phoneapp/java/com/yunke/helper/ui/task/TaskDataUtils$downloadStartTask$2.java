package com.yunke.helper.ui.task;
public final class TaskDataUtils$downloadStartTask$2 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.common.net.entity.TaskEntity b;
    final synthetic boolean c;

    TaskDataUtils$downloadStartTask$2(android.app.Activity p1, com.yunke.common.net.entity.TaskEntity p2, boolean p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p3)
    {
        if (p3 == null) {
            p3 = "msg为空";
        }
        int v0_2 = new StringBuilder();
        v0_2.append("-------下载失败2222 ");
        v0_2.append(p3);
        com.yunke.util.j.c("wxz", v0_2.toString());
        com.yunke.helper.util.f.a("下载失败!");
        if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
            com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
        }
        return;
    }

    public void b(java.util.ArrayList p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "data");
        com.yunke.helper.ui.task.TaskDataUtils.q(com.yunke.helper.ui.task.TaskDataUtils.a, this.a, this.b, p11, 0, 0, this.c, 24, 0);
        return;
    }
}
