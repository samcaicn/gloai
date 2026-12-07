package com.yunke.helper.autoTask;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic boolean a;
    public final synthetic com.yunke.repository.model.PublishScriptPayload b;

    public synthetic c(boolean p1, com.yunke.repository.model.PublishScriptPayload p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.autoTask.AiTaskExecuteService.c(this.a, this.b);
        return;
    }
}
