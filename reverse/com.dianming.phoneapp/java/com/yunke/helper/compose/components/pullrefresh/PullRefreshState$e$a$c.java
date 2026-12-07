package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$e$a$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState b;

    PullRefreshState$e$a$c(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c$b v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            IllegalStateException v5_1 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c$a(this.b));
            com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c$b v1_1 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c$b(0);
            this.a = 1;
            IllegalStateException v5_2 = kotlinx.coroutines.flow.FlowKt.first(v5_1, v1_1, this);
            if (v5_2 != v0_0) {
                return v5_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
