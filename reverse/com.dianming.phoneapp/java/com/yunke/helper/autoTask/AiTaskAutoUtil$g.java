package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$g extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AppInstanceModel a;

    AiTaskAutoUtil$g(com.yunke.repository.db.table.AppInstanceModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.WechatVideoGetSendPrivateMsg.a.v("", this.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
