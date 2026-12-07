package com.yunke.helper.script.aggregateChat;
final class AggregateChatScript$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AggregateChatModel b;
    final synthetic int c;
    final synthetic String d;
    final synthetic int e;

    AggregateChatScript$f(com.yunke.repository.db.table.AggregateChatModel p1, int p2, String p3, int p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.script.aggregateChat.AggregateChatScript$f(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aggregateChat.AggregateChatScript$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p10);
            Integer v10_1 = com.yunke.util.GsonUtils.a.d(this.b);
            android.app.Application v0_2 = new StringBuilder();
            v0_2.append("updateModel111----");
            v0_2.append(v10_1);
            com.yunke.util.j.a("AutoTaskQueueService", v0_2.toString());
            if (((!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getPushType(), "message_reply_wechat")) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.getPushType(), "message_reply_qw"))) || (this.c != 1)) {
                Integer v10_14;
                android.app.Application v0_5 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "mContext");
                com.yunke.repository.db.dao.AggregateChatDao v3_1 = com.yunke.repository.db.AppDB.Companion.get(v0_5).getAggregateChatDao();
                int v4 = this.e;
                String v5 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a();
                String v6 = this.d;
                int v7 = this.c;
                if (v7 <= 1) {
                    v10_14 = 0;
                } else {
                    v10_14 = (this.b.getFailuresNumber() + 1);
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_1.updateAggregateChatSend(v4, v5, v6, v7, v10_14));
            } else {
                String v2_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                Integer v10_22 = com.yunke.repository.db.AppDB.Companion.get(v2_1).getAggregateChatDao().deleteTask(this.d);
                StringBuilder v1_5 = new StringBuilder();
                v1_5.append("deleteTask1111---删除结果---");
                v1_5.append(v10_22);
                com.yunke.util.j.a("AutoTaskQueueService", v1_5.toString());
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
