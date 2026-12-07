package com.yunke.home.ui.problem;
final class ProblemFeedBackFragment$pushLogFile$1$onResponse$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.problem.ProblemFeedBackFragment this$0;

    public ProblemFeedBackFragment$pushLogFile$1$onResponse$1(com.yunke.home.ui.problem.ProblemFeedBackFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.problem.ProblemFeedBackFragment$pushLogFile$1$onResponse$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.problem.ProblemFeedBackFragment$pushLogFile$1$onResponse$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(3000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        this.this$0.I().p();
        com.yunke.home.ui.problem.ProblemFeedBackFragment v4_5 = new Object[0];
        com.blankj.utilcode.util.ToastUtils.r("反馈成功", v4_5);
        String v0_3 = com.yunke.home.ui.problem.ProblemFeedBackFragment.C(this.this$0);
        String v1_1 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
            v0_3 = 0;
        }
        if (new java.io.File(v0_3).exists()) {
            com.yunke.home.ui.problem.ProblemFeedBackFragment v4_9 = this.this$0;
            String v0_4 = com.yunke.home.ui.problem.ProblemFeedBackFragment.C(v4_9);
            if (v0_4 != null) {
                v1_1 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
            }
            com.yunke.home.ui.problem.ProblemFeedBackFragment.B(v4_9, v1_1);
        }
        this.this$0.requireActivity().finish();
        return kotlin.l.a;
    }
}
