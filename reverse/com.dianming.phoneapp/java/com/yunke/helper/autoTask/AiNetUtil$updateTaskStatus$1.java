package com.yunke.helper.autoTask;
public final class AiNetUtil$updateTaskStatus$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.autoTask.AiNetUtil$TaskCallback a;
    final synthetic String b;
    final synthetic String c;

    AiNetUtil$updateTaskStatus$1(com.yunke.helper.autoTask.AiNetUtil$TaskCallback p1, String p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        com.yunke.helper.autoTask.AiNetUtil$TaskCallback v4_3;
        super.onError(p4);
        String v0_2 = com.yunke.helper.script.Script.a.n();
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = p4.getMessage();
        }
        String v1_2 = new StringBuilder();
        v1_2.append("updateTaskStatus---onError--");
        v1_2.append(v4_3);
        com.yunke.util.j.c(v0_2, v1_2.toString());
        this.a.a(this.b, this.c, "startWakeUpTask");
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p4)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "AutoTaskQueueService---onSuccess");
        this.a.a(this.b, this.c, "startWakeUpTask");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "AutoTaskQueueService---onFailure--");
        this.a.a(this.b, this.c, "startWakeUpTask");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
