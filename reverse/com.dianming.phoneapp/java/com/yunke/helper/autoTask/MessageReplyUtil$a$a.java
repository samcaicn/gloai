package com.yunke.helper.autoTask;
final class MessageReplyUtil$a$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic Boolean b;

    MessageReplyUtil$a$a(Boolean p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.MessageReplyUtil$a$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.MessageReplyUtil$a$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                com.yunke.helper.autoTask.MessageReplyUtil.a.o();
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
