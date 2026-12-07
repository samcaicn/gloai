package com.yunke.helper.script.sendMsg;
public final class WechatSendGrowToOnlyMsg$pushResult$1 extends com.yunke.net.a {

    WechatSendGrowToOnlyMsg$pushResult$1()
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
        v1_1.append("pushResult 上传失败: ");
        v1_1.append(v4_2);
        com.yunke.util.j.c(v0_1, v1_1.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p4)
    {
        String v0_1 = com.yunke.helper.script.Script.a.n();
        String v4_2 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("pushResult 上传成功: ");
        v1_2.append(v4_2);
        com.yunke.util.j.a(v0_1, v1_2.toString());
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
        String v3_2 = com.yunke.helper.script.Script.a.n();
        String v4_2 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("pushResult 网络请求失败: ");
        v0_2.append(v4_2);
        com.yunke.util.j.c(v3_2, v0_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
