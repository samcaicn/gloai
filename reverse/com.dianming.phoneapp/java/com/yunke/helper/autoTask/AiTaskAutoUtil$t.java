package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$t extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AppInstanceModel a;

    AiTaskAutoUtil$t(com.yunke.repository.db.table.AppInstanceModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.XHSGetMineWorksDetailsScript.L(com.yunke.helper.script.XHSGetMineWorksDetailsScript.a, 0, 0, this.a, 3, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
