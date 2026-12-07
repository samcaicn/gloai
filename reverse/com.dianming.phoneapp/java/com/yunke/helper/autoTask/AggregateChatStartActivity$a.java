package com.yunke.helper.autoTask;
final class AggregateChatStartActivity$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.autoTask.AggregateChatStartActivity b;
    final synthetic com.yunke.repository.db.table.AggregateChatModel c;

    AggregateChatStartActivity$a(com.yunke.helper.autoTask.AggregateChatStartActivity p1, com.yunke.repository.db.table.AggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.autoTask.AggregateChatStartActivity$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AggregateChatStartActivity$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            com.yunke.helper.mqtt.AggregateChatManager.d.b(this.b).h(this.c);
            return kotlin.Unit.INSTANCE;
        }
    }
}
