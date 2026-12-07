package com.yunke.home.ui.problem;
final class ProblemFeedBackFragment$init$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.io.File $logFile;
    int label;
    final synthetic com.yunke.home.ui.problem.ProblemFeedBackFragment this$0;

    public ProblemFeedBackFragment$init$1$1$1(com.yunke.home.ui.problem.ProblemFeedBackFragment p1, java.io.File p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$logFile = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$1(this.this$0, this.$logFile, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_2 = new IllegalStateException;
            v1_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_2;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.ui.problem.ProblemFeedBackFragment.E(this.this$0, this.$logFile);
            return kotlin.l.a;
        }
    }
}
