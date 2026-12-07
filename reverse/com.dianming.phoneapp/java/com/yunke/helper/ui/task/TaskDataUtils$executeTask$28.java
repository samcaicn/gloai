package com.yunke.helper.ui.task;
final class TaskDataUtils$executeTask$28 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;
    final synthetic int b;
    final synthetic String c;
    final synthetic com.yunke.repository.db.table.AppInstanceModel d;

    TaskDataUtils$executeTask$28(String p1, int p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final String invoke()
    {
        String v1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "json");
        return com.yunke.helper.script.XhsPublishingWorksScript.a.p(v1, this.b, this.c, this.d);
    }
}
