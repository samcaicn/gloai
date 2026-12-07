package com.yunke.helper.script.aggregateChat;
final class WhatsAppAggregateChat$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic String c;
    final synthetic int d;
    final synthetic com.yunke.repository.db.table.AggregateChatModel e;

    WhatsAppAggregateChat$e(int p1, String p2, int p3, com.yunke.repository.db.table.AggregateChatModel p4, kotlin.coroutines.Continuation p5)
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
        return new com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$e(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            int v9_7;
            kotlin.ResultKt.throwOnFailure(p9);
            int v9_13 = this.b;
            if ((v9_13 != 1) && (v9_13 != 3)) {
                int v9_3;
                com.yunke.repository.db.dao.AggregateChatDao v2_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                com.yunke.repository.db.dao.AggregateChatDao v2_2 = com.yunke.repository.db.AppDB.Companion.get(v2_1).getAggregateChatDao();
                int v3 = this.d;
                String v4 = com.yunke.helper.script.aggregateChat.WhatsAppAggregateChat.a();
                String v5 = this.c;
                int v6 = this.b;
                if (v6 <= 1) {
                    v9_3 = 0;
                } else {
                    v9_3 = (this.e.getFailuresNumber() + 1);
                }
                v9_7 = v2_2.updateAggregateChatSend(v3, v4, v5, v6, v9_3);
            } else {
                android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                v9_7 = com.yunke.repository.db.AppDB.Companion.get(v1_1).getAggregateChatDao().deleteTask(this.c);
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v9_7);
        }
    }
}
