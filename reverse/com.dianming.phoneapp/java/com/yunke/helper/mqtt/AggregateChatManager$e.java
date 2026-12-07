package com.yunke.helper.mqtt;
final class AggregateChatManager$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.mqtt.AggregateChatManager b;
    final synthetic com.yunke.repository.db.table.AggregateChatModel c;

    AggregateChatManager$e(com.yunke.helper.mqtt.AggregateChatManager p1, com.yunke.repository.db.table.AggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.mqtt.AggregateChatManager$e(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.mqtt.AggregateChatManager$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_1 = com.yunke.helper.mqtt.AggregateChatManager.d(this.b);
            com.yunke.repository.db.table.AggregateChatModel v0_2 = com.yunke.util.GsonUtils.a.d(this.c);
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("--isStarting--");
            v1_2.append(v4_1);
            v1_2.append("--AggregateChatModel===");
            v1_2.append(v0_2);
            com.yunke.util.j.c("AggregateChatManager", v1_2.toString());
            if (!com.yunke.helper.mqtt.AggregateChatManager.d(this.b).get()) {
                this.b.h(this.c);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
