package com.yunke.helper.script;
public final class TiktokScriptSend$retryPendingComplete$1$1 extends com.yunke.net.a {
    final synthetic com.yunke.util.TaskCompleteFailRecord$FailModel a;

    TiktokScriptSend$retryPendingComplete$1$1(com.yunke.util.TaskCompleteFailRecord$FailModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.util.TaskCompleteFailRecord v4_3 = com.yunke.helper.script.Script.a.n();
        String v0_5 = this.a.getKey();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("补交taskComplete成功---");
        v1_1.append(v0_5);
        com.yunke.util.j.c(v4_3, v1_1.toString());
        com.yunke.util.TaskCompleteFailRecord.INSTANCE.remove(this.a.getKey());
        return;
    }

    public void onFailure(retrofit2.Call p4, Throwable p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "t");
        super.onFailure(p4, p5);
        String v4_2 = com.yunke.helper.script.Script.a.n();
        String v0_1 = this.a.getKey();
        String v5_1 = p5.getMessage();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("补交taskComplete失败---");
        v1_1.append(v0_1);
        v1_1.append("---");
        v1_1.append(v5_1);
        com.yunke.util.j.c(v4_2, v1_1.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
