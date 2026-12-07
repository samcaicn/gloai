package com.yunke.helper.task.data;
 class e$c implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic com.yunke.common.net.entity.TaskEntity a;

    e$c(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        com.yunke.util.LogUtils.a.c("-------下载失败");
        return;
    }

    public void b(java.util.ArrayList p1)
    {
        com.yunke.helper.task.data.e.f(this.a);
        return;
    }
}
