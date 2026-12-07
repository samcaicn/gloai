package com.yunke.helper.compose.components.pullrefresh;
final class PullToRefreshKt$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState b;
    final synthetic androidx.compose.runtime.State c;

    PullToRefreshKt$g(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1, androidx.compose.runtime.State p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$g(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt$g) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_2 = this.a;
        if (!v1_2) {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_5 = this.b;
            boolean v1_1 = ((Boolean) this.c.getValue()).booleanValue();
            this.a = 1;
            if (v4_5.B(v1_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
