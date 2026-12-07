package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState b;

    PullRefreshState$d(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$d(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_4 = this.b;
            this.a = 1;
            if (com.yunke.helper.compose.components.pullrefresh.PullRefreshState.f(v4_4, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
