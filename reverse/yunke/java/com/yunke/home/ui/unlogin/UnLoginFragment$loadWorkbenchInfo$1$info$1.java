package com.yunke.home.ui.unlogin;
final class UnLoginFragment$loadWorkbenchInfo$1$info$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;

    public UnLoginFragment$loadWorkbenchInfo$1$info$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.ui.unlogin.UnLoginFragment$loadWorkbenchInfo$1$info$1;
        this(p2);
        this.L$0 = p1;
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.unlogin.UnLoginFragment$loadWorkbenchInfo$1$info$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v1_6 = new IllegalStateException;
            v1_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_6;
        } else {
            kotlin.e.b(p2);
            try {
                int v1_3 = kotlin.Result.constructor-impl(com.yunke.base.data.d.a.n(1));
            } catch (int v1_4) {
                v1_3 = kotlin.Result.constructor-impl(kotlin.e.a(v1_4));
            }
            if (kotlin.Result.isFailure-impl(v1_3)) {
                v1_3 = 0;
            }
            return v1_3;
        }
    }
}
