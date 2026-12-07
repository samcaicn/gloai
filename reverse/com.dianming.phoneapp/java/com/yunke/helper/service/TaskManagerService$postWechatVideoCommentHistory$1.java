package com.yunke.helper.service;
public final class TaskManagerService$postWechatVideoCommentHistory$1 extends com.yunke.net.a {

    TaskManagerService$postWechatVideoCommentHistory$1()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStringArrayEntity p3)
    {
        String v3_2;
        super.onError(p3);
        if (p3 == null) {
            v3_2 = 0;
        } else {
            v3_2 = p3.getMessage();
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("postWechatVideoCommentHistory--发送记录失败: ");
        v0_1.append(v3_2);
        com.yunke.util.j.d(v0_1.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStringArrayEntity p8)
    {
        if ((p8 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p8.getCode(), "10000"))) {
            String v0_1;
            String v0_9 = p8.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "body.data");
            if (v0_9.length != 0) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            if (v0_1 == null) {
                String v0_4 = com.yunke.util.GsonUtils.a.d(p8.getData());
                kotlinx.coroutines.CoroutineScope v1_2 = new StringBuilder();
                v1_2.append("postWechatVideoCommentHistory--发送记录成功--");
                v1_2.append(v0_4);
                com.yunke.util.j.d(v1_2.toString());
                String v0_7 = com.yunke.login.l0.C().userId;
                if (v0_7 == null) {
                    v0_7 = "";
                }
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.service.TaskManagerService$postWechatVideoCommentHistory$1$a(p8, v0_7, 0), 3, 0);
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStringArrayEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_2 = p3.getMessage();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("postWechatVideoCommentHistory---发送记录失败--网络异常: ");
        v3_2.append(v2_2);
        com.yunke.util.j.d(v3_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStringArrayEntity) p1));
        return;
    }
}
