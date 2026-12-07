package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$x extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AggregateChatModel a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    AiTaskAutoUtil$x(com.yunke.repository.db.table.AggregateChatModel p1, com.yunke.repository.db.table.AppInstanceModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.y("", this.a, this.b));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
