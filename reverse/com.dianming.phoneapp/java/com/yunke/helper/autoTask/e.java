package com.yunke.helper.autoTask;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic com.yunke.helper.autoTask.AiTaskStartActivity a;
    public final synthetic com.yunke.common.net.entity.TaskEntity b;
    public final synthetic java.util.List c;

    public synthetic e(com.yunke.helper.autoTask.AiTaskStartActivity p1, com.yunke.common.net.entity.TaskEntity p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.AiTaskStartActivity.J(this.a, this.b, this.c);
        return;
    }
}
