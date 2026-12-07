package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$e$a$c$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic boolean b;

    PullRefreshState$e$a$c$b(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c$b v0_1 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c$b(p3);
        v0_1.b = ((Boolean) p2).booleanValue();
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((Boolean) p1).booleanValue(), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(boolean p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c$b) this.create(Boolean.valueOf(p1), p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.b);
        }
    }
}
