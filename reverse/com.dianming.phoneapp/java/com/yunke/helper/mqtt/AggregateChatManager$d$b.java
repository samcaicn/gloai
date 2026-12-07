package com.yunke.helper.mqtt;
final class AggregateChatManager$d$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.mqtt.AggregateChatManager b;

    AggregateChatManager$d$b(com.yunke.helper.mqtt.AggregateChatManager p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.mqtt.AggregateChatManager$d$b(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.mqtt.AggregateChatManager$d$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(3000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        if (com.yunke.helper.mqtt.AggregateChatManager.c(this.b).get()) {
            com.yunke.helper.mqtt.AggregateChatManager.c(this.b).set(0);
        }
        return kotlin.Unit.INSTANCE;
    }
}
