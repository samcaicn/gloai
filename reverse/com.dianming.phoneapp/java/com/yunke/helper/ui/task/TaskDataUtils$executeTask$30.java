package com.yunke.helper.ui.task;
final class TaskDataUtils$executeTask$30 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;
    final synthetic int b;
    final synthetic String c;
    final synthetic com.yunke.repository.db.table.AppInstanceModel d;
    final synthetic com.yunke.common.net.entity.TaskEntity e;

    TaskDataUtils$executeTask$30(String p1, int p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, com.yunke.common.net.entity.TaskEntity p5)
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
        int v4;
        String v1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "json");
        Integer v2_2 = Integer.valueOf(this.b);
        com.yunke.repository.db.table.AppInstanceModel v5 = this.d;
        if (v5 != null) {
            v4 = 0;
        } else {
            v4 = 1;
        }
        return Boolean.valueOf(com.yunke.helper.script.WechatPublishVideoAccount.a.v(v1, v2_2, this.c, v4, v5, this.e.getWechatVideoTaskConfig()));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
