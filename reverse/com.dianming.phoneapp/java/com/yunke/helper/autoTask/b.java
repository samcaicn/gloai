package com.yunke.helper.autoTask;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic String a;
    public final synthetic int b;
    public final synthetic com.yunke.common.net.entity.TaskEntity c;

    public synthetic b(String p1, int p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.b(this.a, this.b, this.c);
        return;
    }
}
