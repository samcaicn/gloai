package com.yunke.helper.newScript.wechat;
public final class WakeUpSendMessageScript$updateTaskStatus$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.newScript.wechat.WakeUpSendMessageScript a;

    WakeUpSendMessageScript$updateTaskStatus$1(com.yunke.helper.newScript.wechat.WakeUpSendMessageScript p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        String v4_2;
        String v0_1 = this.a.v();
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = p4.getMessage();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("状态更新失败: ");
        v1_1.append(v4_2);
        com.yunke.util.j.c(v0_1, v1_1.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p2)
    {
        com.yunke.util.j.c(this.a.v(), "状态更新成功");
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
        com.yunke.util.j.c(this.a.v(), "状态更新网络错误");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
