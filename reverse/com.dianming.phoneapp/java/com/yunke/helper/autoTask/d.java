package com.yunke.helper.autoTask;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic com.yunke.helper.autoTask.AiTaskExecuteService a;
    public final synthetic String b;
    public final synthetic com.yunke.common.net.entity.TaskEntity c;

    public synthetic d(com.yunke.helper.autoTask.AiTaskExecuteService p1, String p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.a(this.a, this.b, this.c);
        return;
    }
}
