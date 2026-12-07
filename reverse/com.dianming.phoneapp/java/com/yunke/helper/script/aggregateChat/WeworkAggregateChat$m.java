package com.yunke.helper.script.aggregateChat;
final class WeworkAggregateChat$m extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AggregateChatModel b;

    WeworkAggregateChat$m(com.yunke.repository.db.table.AggregateChatModel p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.aggregateChat.WeworkAggregateChat$m(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.aggregateChat.WeworkAggregateChat$m) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_2 = this.a;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_9 = com.yunke.helper.script.Script.a.n();
            long v1_0 = this.b.getIndex();
            String v3_1 = new StringBuilder();
            v3_1.append("----index---");
            v3_1.append(v1_0);
            com.yunke.util.j.c(v6_9, v3_1.toString());
            com.yunke.helper.util.g.T(com.yunke.helper.UiApp.mContext);
            com.yunke.helper.a0.n().p().r0("企业微信", this.b.getIndex());
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(3000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
