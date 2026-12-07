package com.yunke.helper.script.wechat;
public final class WechatArticleMassSendGroupScript$updateAndResult$1 extends com.yunke.net.a {

    WechatArticleMassSendGroupScript$updateAndResult$1()
    {
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        String v4_3;
        super.onError(p4);
        String v0_1 = com.yunke.helper.script.Script.a.n();
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = p4.getData();
        }
        String v4_1 = com.yunke.util.GsonUtils.a.d(v4_3);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("---上传失败----");
        v1_1.append(v4_1);
        com.yunke.util.j.c(v0_1, v1_1.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p4)
    {
        android.content.Context v4_5;
        android.content.Intent v0_1 = com.yunke.helper.script.Script.a.n();
        if (p4 == null) {
            v4_5 = 0;
        } else {
            v4_5 = p4.getData();
        }
        android.content.Context v4_6 = com.yunke.util.GsonUtils.a.d(v4_5);
        android.content.Context v1_1 = new StringBuilder();
        v1_1.append("---上传成功---");
        v1_1.append(v4_6);
        com.yunke.util.j.c(v0_1, v1_1.toString());
        com.yunke.helper.a0.n().p().a().startService(new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.helper.service.BackgroundRefreshService));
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
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---网络异常----");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
