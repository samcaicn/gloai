package com.yunke.home;
final class YKHomeUIService$onNotifySaveStopLiveFromLiveProcess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $taskId;
    int label;

    public YKHomeUIService$onNotifySaveStopLiveFromLiveProcess$1(long p1, kotlin.coroutines.c p3)
    {
        this.$taskId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.YKHomeUIService$onNotifySaveStopLiveFromLiveProcess$1(this.$taskId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.YKHomeUIService$onNotifySaveStopLiveFromLiveProcess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p6);
                timber.log.Timber$a v6_4 = new com.yunke.home.data.HomeLiveRepository();
                long v3 = this.$taskId;
                this.label = 1;
                if (v6_4.w(v3, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.l v5_3) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.t(v5_3, "onNotifySaveStopLiveFromLiveProcess", v0_2);
        }
        return kotlin.l.a;
    }
}
