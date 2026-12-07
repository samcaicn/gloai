package com.yunke.helper.service;
final class TaskManagerService$postWechatVideoCommentHistory$1$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.entity.YunkeStringArrayEntity b;
    final synthetic String c;

    TaskManagerService$postWechatVideoCommentHistory$1$a(com.yunke.entity.YunkeStringArrayEntity p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.service.TaskManagerService$postWechatVideoCommentHistory$1$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.service.TaskManagerService$postWechatVideoCommentHistory$1$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                String v1_5 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "mContext");
                kotlin.Unit v8_2 = com.yunke.repository.db.AppDB.Companion.get(v1_5).getWechatVideoCommentMessageReplyDao();
                String v1_1 = new com.yunke.helper.service.TaskManagerService$postWechatVideoCommentHistory$1$a$a(this.b, v8_2, this.c, 0);
                this.a = 1;
                if (v8_2.executeInTransaction(v1_1, this) != v0_0) {
                    kotlin.Unit v8_11 = this.b.getData().length;
                    StringBuilder v0_5 = new StringBuilder();
                    v0_5.append("批量插入消息成功，共");
                    v0_5.append(v8_11);
                    v0_5.append("条");
                    com.yunke.util.j.a("postWechatVideoCommentHistory", v0_5.toString());
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        } catch (kotlin.Unit v8_6) {
            kotlin.Unit v8_7 = v8_6.getMessage();
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("数据库操作失败: ");
            v0_3.append(v8_7);
            com.yunke.util.j.c("postWechatVideoCommentHistory", v0_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
