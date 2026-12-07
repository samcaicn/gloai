package com.yunke.helper.newScript.wechat;
public final class WechatGroupScriptUtil$pushTaskResult$1 extends com.yunke.net.a {
    final synthetic String a;

    WechatGroupScriptUtil$pushTaskResult$1(String p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p3)
    {
        String v3_1;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            v3_1 = p3.getMsg();
        }
        String v0_2 = new StringBuilder();
        v0_2.append("---任务上报失败---");
        v0_2.append(v3_1);
        com.yunke.util.j.c("WechatGroupScript", v0_2.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p3)
    {
        String v3_0 = this.a;
        String v0_1 = new StringBuilder();
        v0_1.append("---任务上报成功---taskKey=");
        v0_1.append(v3_0);
        com.yunke.util.j.a("WechatGroupScript", v0_1.toString());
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
        com.yunke.util.j.c("WechatGroupScript", "---任务上报失败---网络错误");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
