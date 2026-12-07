package com.yunke.helper.script.aggregateChat;
final class AggregateChatScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic Integer b;
    final synthetic String c;
    final synthetic int d;
    final synthetic int e;

    AggregateChatScript$e(Integer p1, String p2, int p3, int p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.script.aggregateChat.AggregateChatScript$e(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aggregateChat.AggregateChatScript$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            com.yunke.util.j.a("AutoTaskQueueService", "updateModel---22222222");
            kotlin.Unit v5_1 = this.b;
            if ((v5_1 == null) || (v5_1.intValue() <= 2)) {
                int v0_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.repository.db.AppDB.Companion.get(v0_1).getAggregateChatDao().updateAggregateChatSend(this.d, com.yunke.helper.script.aggregateChat.AggregateChatScript.a(), this.c, this.e));
            } else {
                String v2_2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
                kotlin.Unit v5_12 = com.yunke.repository.db.AppDB.Companion.get(v2_2).getAggregateChatDao().deleteTask(this.c);
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("deleteTask---删除结果---");
                v1_4.append(v5_12);
                com.yunke.util.j.a("AutoTaskQueueService", v1_4.toString());
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
