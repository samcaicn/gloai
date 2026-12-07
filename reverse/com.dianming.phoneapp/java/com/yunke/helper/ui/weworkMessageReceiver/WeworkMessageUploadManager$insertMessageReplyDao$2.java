package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$insertMessageReplyDao$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic java.util.List b;

    WeworkMessageUploadManager$insertMessageReplyDao$2(java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.dao.MessageReplyDao v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p8);
                Object v8_1 = com.yunke.login.l0.C().userId;
                if (v8_1 == null) {
                    v8_1 = "";
                }
                if (v8_1.length() != 0) {
                    com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2$1 v4_0 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "mContext");
                    com.yunke.repository.db.dao.MessageReplyDao v1_4 = com.yunke.repository.db.AppDB.Companion.get(v4_0).getMessageReplyDao();
                    com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2$1 v4_2 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$insertMessageReplyDao$2$1(this.b, v1_4, v8_1, 0);
                    this.a = 1;
                    if (v1_4.executeInTransaction(v4_2, this) != v0_0) {
                        Object v8_11 = this.b.size();
                        StringBuilder v0_5 = new StringBuilder();
                        v0_5.append("insertMessageReplyDao--批量插入消息成功，共");
                        v0_5.append(v8_11);
                        v0_5.append("条");
                        com.yunke.util.j.a("WeworkMessageUploadManager", v0_5.toString());
                    } else {
                        return v0_0;
                    }
                } else {
                    com.yunke.util.j.c("WeworkMessageUploadManager", "insertMessageReplyDao--userId为空，跳过插入");
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        } catch (Object v8_7) {
            Object v8_8 = v8_7.getMessage();
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("insertMessageReplyDao--数据库操作失败: ");
            v0_3.append(v8_8);
            com.yunke.util.j.c("WeworkMessageUploadManager", v0_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
