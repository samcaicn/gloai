package com.yunke.helper.script;
public final class WechatWakeUpSendMessageScript$updateTaskStatus$1 extends com.yunke.net.a {

    WechatWakeUpSendMessageScript$updateTaskStatus$1()
    {
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        String v4_2;
        super.onError(p4);
        String v0_1 = com.yunke.helper.script.Script.a.n();
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = p4.getMessage();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("updateTaskStatus---onError--");
        v1_1.append(v4_2);
        com.yunke.util.j.c(v0_1, v1_1.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p2)
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "updateTaskStatus---onSuccess");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "updateTaskStatus---onFailure--");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
