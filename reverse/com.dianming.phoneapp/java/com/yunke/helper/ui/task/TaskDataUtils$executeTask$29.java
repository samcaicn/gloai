package com.yunke.helper.ui.task;
final class TaskDataUtils$executeTask$29 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;
    final synthetic int b;
    final synthetic String c;
    final synthetic com.yunke.repository.db.table.AppInstanceModel d;
    final synthetic com.yunke.common.net.entity.TaskEntity e;

    TaskDataUtils$executeTask$29(String p1, int p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, com.yunke.common.net.entity.TaskEntity p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        String v1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "json");
        return Boolean.valueOf(com.yunke.helper.script.TiktokScriptSend.M(com.yunke.helper.script.TiktokScriptSend.a, v1, this.b, this.c, this.d, 0, 0, this.e.getTiktokVideoPromotionConfig(), 48, 0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
