package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$l extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AppInstanceModel a;

    AiTaskAutoUtil$l(com.yunke.repository.db.table.AppInstanceModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.K(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.a, "", this.a, 0, 4, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
