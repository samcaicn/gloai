package com.yunke.helper.autoTask;
final class AiTaskExecuteService$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.model.PublishScriptPayload a;

    AiTaskExecuteService$b(com.yunke.repository.model.PublishScriptPayload p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.TiktokScriptSend.M(com.yunke.helper.script.TiktokScriptSend.a, this.a.getTaskConfigJson(), this.a.getCount(), this.a.getSendContent(), 0, 0, 0, 0, 112, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
