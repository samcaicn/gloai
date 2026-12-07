package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$e$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState b;

    PullRefreshState$e$a(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$b v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            kotlin.Unit v7_1 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$c(this.b, 0);
            this.a = 1;
            p7 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(150, v7_1, this);
            if (p7 != v0_0) {
                if (((Boolean) p7) != null) {
                    kotlin.Unit v7_5 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$a(this.b));
                    com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$b v1_3 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a$b(0);
                    this.a = 2;
                    if (kotlinx.coroutines.flow.FlowKt.first(v7_5, v1_3, this) == v0_0) {
                        return v0_0;
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(p7);
            } else {
                if (v1_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
