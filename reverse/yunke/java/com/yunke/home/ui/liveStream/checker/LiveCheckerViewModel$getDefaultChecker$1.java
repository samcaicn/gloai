package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerViewModel$getDefaultChecker$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel this$0;

    public LiveCheckerViewModel$getDefaultChecker$1(com.yunke.api.live.model.LiveInfo p1, com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p2, kotlin.coroutines.c p3)
    {
        this.$liveInfo = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$getDefaultChecker$1(this.$liveInfo, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$getDefaultChecker$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        long v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p9);
            com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v9_1 = new com.yunke.home.data.checker.a(this.$liveInfo);
            v1_1 = new java.util.ArrayList();
            com.yunke.home.data.checker.BaseChecker v5_1 = com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.j(this.this$0, this.$liveInfo, 0, 2, 0);
            com.yunke.base.YKAppContext v6_2 = com.yunke.base.YKAppContext.Companion.getContext();
            this.L$0 = v1_1;
            this.label = 1;
            if (v5_1.b(v6_2, v9_1, v1_1, this) != v0) {
                com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v1_1));
                this.this$0.k(v1_1);
                this.L$0 = 0;
                this.label = 2;
                if (kotlinx.coroutines.DelayKt.b(1000, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((java.util.List) this.L$0);
                kotlin.e.b(p9);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    kotlin.e.b(p9);
                }
            }
        }
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.g(this.this$0, this.$liveInfo);
        return kotlin.l.a;
    }
}
