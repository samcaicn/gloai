package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerFragment$setupViews$3$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerFragment this$0;

    public LiveCheckerFragment$setupViews$3$1(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$setupViews$3$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$setupViews$3$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.TaskInfo v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p6);
            String v6_3 = new com.yunke.home.data.HomeLiveRepository();
            com.yunke.api.live.model.TaskInfo v1_0 = com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.F(this.this$0);
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                v1_0 = 0;
            }
            long v3 = v1_0.getTaskInfo().getTaskId();
            this.label = 1;
            if (v6_3.w(v3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
