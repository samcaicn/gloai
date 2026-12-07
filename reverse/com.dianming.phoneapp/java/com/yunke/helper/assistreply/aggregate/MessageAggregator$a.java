package com.yunke.helper.assistreply.aggregate;
final class MessageAggregator$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.assistreply.aggregate.MessageAggregator b;
    final synthetic com.yunke.helper.assistreply.aggregate.TriggerSource c;

    MessageAggregator$a(com.yunke.helper.assistreply.aggregate.MessageAggregator p1, com.yunke.helper.assistreply.aggregate.TriggerSource p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.assistreply.aggregate.MessageAggregator$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.aggregate.MessageAggregator$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p12)
    {
        com.yunke.helper.assistreply.aggregate.TriggerSource v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        int v2 = 1;
        if ((v1 != 0) && (v1 != 1)) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p12);
            do {
                long v3 = System.currentTimeMillis();
                long v5_1 = (com.yunke.helper.assistreply.aggregate.MessageAggregator.b(this.b) + 2000);
                long v7_2 = (com.yunke.helper.assistreply.aggregate.MessageAggregator.c(this.b) + 30000);
                long v5_3 = (Math.min(v5_1, v7_2) - v3);
                if (v5_3 > 0) {
                    this.a = 1;
                } else {
                    if (v3 < v7_2) {
                        v2 = 0;
                    }
                    if (v2 != 0) {
                        com.yunke.util.j.d("AssistReply [AGG] 达最长等待 30s，强制触发");
                    }
                    com.yunke.helper.assistreply.aggregate.MessageAggregator.a(this.b, this.c, v2);
                    return kotlin.Unit.INSTANCE;
                }
            } while(kotlinx.coroutines.DelayKt.delay(v5_3, this) != v0_0);
            return v0_0;
        }
    }
}
