package com.yunke.helper.ui.task;
final class TaskDataUtils$startWechatMassTextingTask$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.common.net.entity.TaskEntity a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    TaskDataUtils$startWechatMassTextingTask$2(com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        int v3;
        String v1_1 = com.blankj.utilcode.util.k0.v(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "toJson(taskData)");
        com.yunke.repository.db.table.AppInstanceModel v2_1 = this.b;
        if (v2_1 != null) {
            v3 = 0;
        } else {
            v3 = 1;
        }
        return Boolean.valueOf(com.yunke.helper.script.MassTextingScript.a.N0(v1_1, v3, v2_1));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
