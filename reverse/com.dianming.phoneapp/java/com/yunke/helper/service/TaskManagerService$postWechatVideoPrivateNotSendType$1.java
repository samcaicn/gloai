package com.yunke.helper.service;
public final class TaskManagerService$postWechatVideoPrivateNotSendType$1 extends com.yunke.net.a {

    TaskManagerService$postWechatVideoPrivateNotSendType$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        String v3_2;
        super.onError(p3);
        if (p3 == null) {
            v3_2 = 0;
        } else {
            v3_2 = p3.getMessage();
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("postWechatVideoPrivateNotSendType--发送记录失败: ");
        v0_1.append(v3_2);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        if ((p2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p2.getCode(), "10000"))) {
            com.yunke.util.j.d("postWechatVideoPrivateNotSendType--发送记录成功-");
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_2 = p3.getMessage();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("postWechatVideoPrivateNotSendType---发送记录失败--网络异常: ");
        v3_2.append(v2_2);
        com.yunke.util.j.d(v3_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
