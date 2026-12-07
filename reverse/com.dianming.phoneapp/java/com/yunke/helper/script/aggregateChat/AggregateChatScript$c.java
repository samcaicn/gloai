package com.yunke.helper.script.aggregateChat;
final class AggregateChatScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.repository.db.table.AggregateChatModel c;

    AggregateChatScript$c(com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.script.aggregateChat.AggregateChatScript$c v0_1 = new com.yunke.helper.script.aggregateChat.AggregateChatScript$c(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aggregateChat.AggregateChatScript$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.Unit v4_5;
            kotlin.ResultKt.throwOnFailure(p4);
            String v0_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
            kotlin.Unit v4_4 = com.yunke.repository.db.AppDB.Companion.get(v0_1).getAggregateChatDao().selectPrivateSendMessageFromId(this.c.getChatId());
            if (v4_4 == null) {
                v4_5 = 0;
            } else {
                String v0_5 = com.yunke.helper.script.Script.a.n();
                kotlin.Unit v4_7 = com.yunke.util.GsonUtils.a.d(v4_4);
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("----当前要执行的对象存在---");
                v1_3.append(v4_7);
                com.yunke.util.j.c(v0_5, v1_3.toString());
                v4_5 = kotlin.Unit.INSTANCE;
            }
            if (v4_5 == null) {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----当前要执行的对象不存在啊");
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
