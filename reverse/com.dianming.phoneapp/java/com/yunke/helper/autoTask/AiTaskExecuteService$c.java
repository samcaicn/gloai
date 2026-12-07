package com.yunke.helper.autoTask;
final class AiTaskExecuteService$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.model.PublishScriptPayload a;

    AiTaskExecuteService$c(com.yunke.repository.model.PublishScriptPayload p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final String invoke()
    {
        return com.yunke.helper.script.XhsPublishingWorksScript.a.p(this.a.getTaskConfigJson(), this.a.getCount(), this.a.getSendContent(), 0);
    }
}
