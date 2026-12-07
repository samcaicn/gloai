package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerViewModel$processChecker$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel this$0;

    public LiveCheckerViewModel$processChecker$1(com.yunke.api.live.model.LiveInfo p1, com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel p2, kotlin.coroutines.c p3)
    {
        this.$liveInfo = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$processChecker$1(this.$liveInfo, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$processChecker$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v11_2;
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v1_2;
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v1_6;
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v1_9;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p11);
            v11_2 = new com.yunke.home.data.checker.a(this.$liveInfo);
            v1_2 = new java.util.ArrayList();
            com.yunke.api.live.model.LiveInfo v7_1 = com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.a(this.this$0, this.$liveInfo, 0);
            com.yunke.base.YKAppContext v8_2 = com.yunke.base.YKAppContext.Companion.getContext();
            this.L$0 = v11_2;
            this.L$1 = v1_2;
            this.label = 1;
            if (v7_1.f(v8_2, v11_2, v1_2, this) != v0) {
                com.yunke.base.YKAppContext v6_3 = this.this$0;
                com.yunke.api.live.model.LiveInfo v7_2 = this.$liveInfo;
                this.L$0 = v11_2;
                this.L$1 = 0;
                this.label = 2;
                if (com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.b(v6_3, v1_2, v7_2, this) != v0) {
                    v1_6 = v11_2;
                    com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v11_4 = new java.util.ArrayList();
                    com.yunke.home.data.checker.FinalChecker v5_1 = new com.yunke.home.data.checker.FinalChecker(this.$liveInfo);
                    com.yunke.base.YKAppContext v6_6 = com.yunke.base.YKAppContext.Companion.getContext();
                    this.L$0 = v11_4;
                    this.label = 3;
                    if (v5_1.f(v6_6, v1_6, v11_4, this) != v0) {
                        v1_9 = v11_4;
                        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v11_5 = this.this$0;
                        com.yunke.api.live.model.LiveInfo v4_1 = this.$liveInfo;
                        this.L$0 = 0;
                        this.label = 4;
                        if (com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel.b(v11_5, v1_9, v4_1, this) == v0) {
                            return v0;
                        }
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_2 = ((java.util.List) this.L$1);
                com.yunke.base.YKAppContext v6_2 = ((com.yunke.home.data.checker.a) this.L$0);
                kotlin.e.b(p11);
                v11_2 = v6_2;
            } else {
                if (v1_3 == 2) {
                    v1_6 = ((com.yunke.home.data.checker.a) this.L$0);
                    kotlin.e.b(p11);
                } else {
                    if (v1_3 == 3) {
                        v1_9 = ((java.util.List) this.L$0);
                        kotlin.e.b(p11);
                    } else {
                        if (v1_3 != 4) {
                            kotlin.l v10_2 = new IllegalStateException;
                            v10_2("call to \'resume\' before \'invoke\' with coroutine");
                            throw v10_2;
                        } else {
                            kotlin.e.b(p11);
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
