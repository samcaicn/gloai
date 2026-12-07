package com.yunke.helper.mqtt;
final class AggregateChatManager$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.mqtt.AggregateChatManager b;
    final synthetic com.yunke.repository.db.table.AggregateChatModel c;

    AggregateChatManager$a(com.yunke.helper.mqtt.AggregateChatManager p1, com.yunke.repository.db.table.AggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.mqtt.AggregateChatManager$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.mqtt.AggregateChatManager$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            String v0_3 = com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.mqtt.AggregateChatManager.a(this.b)).getAggregateChatDao().aggregateChatInsert(this.c);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("---insert--");
            v2_1.append(v0_3);
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            return kotlin.Unit.INSTANCE;
        }
    }
}
