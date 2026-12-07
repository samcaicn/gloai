package com.yunke.helper.autoTask;
final class AiNetUtil$getExecuteId$1$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.model.TiktokTaskConfigModel a;
    final synthetic String b;
    final synthetic com.yunke.repository.db.table.AppInstanceModel c;

    AiNetUtil$getExecuteId$1$a(com.yunke.repository.model.TiktokTaskConfigModel p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.XhsExtensionGuestScript.a.S0(this.a, this.b, Boolean.TRUE, 0, this.c));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
