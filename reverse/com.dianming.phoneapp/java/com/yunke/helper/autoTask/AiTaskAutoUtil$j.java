package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$j extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AppInstanceModel a;

    AiTaskAutoUtil$j(com.yunke.repository.db.table.AppInstanceModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a.K("", this.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
