package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$h extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AppInstanceModel a;

    AiTaskAutoUtil$h(com.yunke.repository.db.table.AppInstanceModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.P(com.yunke.helper.script.sendprivatemsg.WechatGetSendPrivateMsg.a, "", this.a, 0, 4, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
