package com.yunke.home;
final class YKHomeUIService$toLiveChecker$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;

    public YKHomeUIService$toLiveChecker$2(android.content.Context p1, com.yunke.api.live.model.LiveInfo p2, kotlin.coroutines.c p3)
    {
        this.$context = p1;
        this.$liveInfo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.YKHomeUIService$toLiveChecker$2(this.$context, this.$liveInfo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.YKHomeUIService$toLiveChecker$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p4);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(1000, this) == v0_0) {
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
        com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity.Companion.start(this.$context, this.$liveInfo);
        return kotlin.l.a;
    }
}
