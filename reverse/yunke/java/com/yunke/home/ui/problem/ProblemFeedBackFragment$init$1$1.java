package com.yunke.home.ui.problem;
final class ProblemFeedBackFragment$init$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.problem.ProblemFeedBackFragment this$0;

    public ProblemFeedBackFragment$init$1$1(com.yunke.home.ui.problem.ProblemFeedBackFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.h0 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            this.this$0.showLoadingDialog();
            Object[] v7_1 = kotlinx.coroutines.x0.b();
            kotlinx.coroutines.h0 v1_1 = new com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$checkLogSuccess$1(this.this$0, 0);
            this.label = 1;
            p7 = kotlinx.coroutines.g.e(v7_1, v1_1, this);
            if (p7 != v0_0) {
                if (!((Boolean) p7).booleanValue()) {
                    this.this$0.dismissLoadingDialog();
                    Object[] v0_1 = new Object[0];
                    com.blankj.utilcode.util.ToastUtils.r("未检测到日志文件，请确认日志路径是否正确", v0_1);
                    String v6_3 = com.yunke.home.ui.problem.ProblemFeedBackFragment.D(this.this$0).size();
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("未检测到日志文件，yunkeLogFiles大小: ");
                    v0_3.append(v6_3);
                    Object[] v0_4 = new Object[0];
                    timber.log.Timber.a.a(v0_3.toString(), v0_4);
                } else {
                    com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$1 v3_2 = com.yunke.home.ui.problem.ProblemFeedBackFragment.C(this.this$0);
                    if (v3_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yunKeLogZipFilePath");
                        v3_2 = 0;
                    }
                    Object[] v7_8 = new java.io.File(v3_2);
                    if (!v7_8.exists()) {
                        this.this$0.dismissLoadingDialog();
                        Object[] v7_9 = new Object[0];
                        com.blankj.utilcode.util.ToastUtils.r("日志文件不存在", v7_9);
                    } else {
                        kotlinx.coroutines.h0 v1_4 = kotlinx.coroutines.x0.b();
                        com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$1 v3_6 = new com.yunke.home.ui.problem.ProblemFeedBackFragment$init$1$1$1(this.this$0, v7_8, 0);
                        this.label = 2;
                        if (kotlinx.coroutines.g.e(v1_4, v3_6, this) == v0_0) {
                            return v0_0;
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1_2 != 2) {
                    String v6_8 = new IllegalStateException;
                    v6_8("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_8;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.l.a;
    }
}
