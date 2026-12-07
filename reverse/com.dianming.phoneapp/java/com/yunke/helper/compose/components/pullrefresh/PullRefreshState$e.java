package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState c;

    PullRefreshState$e(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e v0_1 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        Throwable v0_1;
        Object v1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Throwable v0_0 = this.a;
        try {
            if (v0_0 == null) {
                kotlin.ResultKt.throwOnFailure(p15);
                v0_1 = kotlinx.coroutines.BuildersKt.launch$default(((kotlinx.coroutines.CoroutineScope) this.b), 0, 0, new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$b(this.c, 0), 3, 0);
                Object v15_4 = new com.yunke.helper.compose.components.pullrefresh.PullRefreshState$e$a(this.c, 0);
                this.b = v0_1;
                this.a = 1;
                if (kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(15000, v15_4, this) != v1) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
                    com.yunke.helper.compose.components.pullrefresh.PullRefreshState.g(this.c, 0);
                    com.yunke.helper.compose.components.pullrefresh.PullRefreshState.j(this.c, 0);
                    Object v15_12 = this.c;
                    this.b = 0;
                    this.a = 2;
                    if (com.yunke.helper.compose.components.pullrefresh.PullRefreshState.a(v15_12, 0, this) != v1) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        return v1;
                    }
                } else {
                    return v1;
                }
            } else {
                if (v0_0 == 1) {
                    v0_1 = ((kotlinx.coroutines.Job) this.b);
                    kotlin.ResultKt.throwOnFailure(p15);
                } else {
                    if (v0_0 == 2) {
                        kotlin.ResultKt.throwOnFailure(p15);
                        return kotlin.Unit.INSTANCE;
                    } else {
                        if (v0_0 == 3) {
                            Throwable v0_3 = ((Throwable) this.b);
                            kotlin.ResultKt.throwOnFailure(p15);
                        } else {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                }
            }
        } catch (Throwable v0_3) {
            com.yunke.helper.compose.components.pullrefresh.PullRefreshState.g(this.c, 0);
            com.yunke.helper.compose.components.pullrefresh.PullRefreshState.j(this.c, 0);
            Object v15_8 = this.c;
            this.b = v0_3;
            this.a = 3;
            if (com.yunke.helper.compose.components.pullrefresh.PullRefreshState.a(v15_8, 0, this) == v1) {
                return v1;
            }
        }
        throw v0_3;
    }
}
