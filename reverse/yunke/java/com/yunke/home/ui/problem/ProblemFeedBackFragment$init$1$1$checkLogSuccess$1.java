package com.yunke.home.ui.problem;
final class ProblemFeedBackFragment$init$1$1$checkLogSuccess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.problem.ProblemFeedBackFragment this$0;

    public ProblemFeedBackFragment$init$1$1$checkLogSuccess$1(com.yunke.home.ui.problem.ProblemFeedBackFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$checkLogSuccess$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$checkLogSuccess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p4);
            String v4_2 = this.this$0;
            this.label = 1;
            IllegalStateException v3_2 = com.yunke.home.ui.problem.ProblemFeedBackFragment.A(v4_2, this);
            if (v3_2 != v0) {
                return v3_2;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
