package com.yunke.home.ui.problem;
public final class ProblemFeedBackFragment$pushLogFile$1 implements retrofit2.Callback {
    public final synthetic com.yunke.home.ui.problem.ProblemFeedBackFragment a;

    public ProblemFeedBackFragment$pushLogFile$1(com.yunke.home.ui.problem.ProblemFeedBackFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        this.a.I().p();
        com.blankj.utilcode.util.n.i(new Object[] {p3.getMessage()}));
        String v1_2 = p3.getMessage();
        Object[] v2_2 = new StringBuilder();
        v2_2.append("反馈失败");
        v2_2.append(v1_2);
        Object[] v2_5 = new Object[0];
        com.blankj.utilcode.util.ToastUtils.r(v2_2.toString(), v2_5);
        return;
    }

    public void onResponse(retrofit2.Call p7, retrofit2.Response p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "response");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this.a), 0, 0, new com.yunke.home.ui.problem.ProblemFeedBackFragment$pushLogFile$1$onResponse$1(this.a, 0), 3, 0);
        return;
    }
}
