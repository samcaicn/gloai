package com.yunke.home.ui.main.quick;
final class QuickBroadcastingViewModel$getPreLiveTask$1$liveInfoList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $fromRemote;
    int label;

    public QuickBroadcastingViewModel$getPreLiveTask$1$liveInfoList$1(boolean p1, kotlin.coroutines.c p2)
    {
        this.$fromRemote = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getPreLiveTask$1$liveInfoList$1(this.$fromRemote, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getPreLiveTask$1$liveInfoList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        boolean v1_1 = this.label;
        if (!v1_1) {
            kotlin.e.b(p4);
            java.util.List v4_4 = k2.b.a.a();
            if (v4_4 == null) {
                return 0;
            } else {
                boolean v1_0 = this.$fromRemote;
                this.label = 1;
                p4 = v4_4.c(v1_0, this);
                if (p4 == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 != 1) {
                int v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
            }
        }
        return ((java.util.List) p4);
    }
}
