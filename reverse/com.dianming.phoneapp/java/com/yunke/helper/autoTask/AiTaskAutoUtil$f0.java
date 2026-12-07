package com.yunke.helper.autoTask;
final class AiTaskAutoUtil$f0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.common.net.entity.TaskEntity a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;

    AiTaskAutoUtil$f0(com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        String v1_1;
        String v1_0 = this.a;
        if (v1_0 == null) {
            v1_1 = "";
        } else {
            v1_1 = com.yunke.util.GsonUtils.a.d(v1_0);
        }
        return Boolean.valueOf(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentGetSendPrivateMsg.a.E(v1_1, this.b));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
