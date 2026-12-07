package com.yunke.helper.service;
final class PrivateSendMessageTaskQueueService$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AggregateChatModel a;

    PrivateSendMessageTaskQueueService$c(com.yunke.repository.db.table.AggregateChatModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.y(com.yunke.helper.script.sendprivatemsg.TiktokScriptSendPrivateMsgNew.a, "", this.a, 0, 4, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
