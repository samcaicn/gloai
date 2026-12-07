package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$s extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.repository.db.table.AppInstanceModel a;

    AiTaskAutoUtil$s(com.yunke.repository.db.table.AppInstanceModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.C(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a, 0, 0, this.a, 3, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
