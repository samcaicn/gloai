package com.yunke.live.business;
final class DirectorController$scheduleStopLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $advancedTime;
    final synthetic kotlin.jvm.internal.Ref$LongRef $executeStopLiveRPARemainTime;
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;
    final synthetic com.yunke.live.business.DirectorController this$0;

    public DirectorController$scheduleStopLive$1(kotlin.jvm.internal.Ref$LongRef p1, com.yunke.api.live.model.LiveInfo p2, long p3, com.yunke.live.business.DirectorController p5, kotlin.coroutines.c p6)
    {
        this.$executeStopLiveRPARemainTime = p1;
        this.$liveInfo = p2;
        this.$advancedTime = p3;
        this.this$0 = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.live.business.DirectorController$scheduleStopLive$1(this.$executeStopLiveRPARemainTime, this.$liveInfo, this.$advancedTime, this.this$0, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.DirectorController$scheduleStopLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p10);
            int v10_1 = timber.log.Timber.a.v("DirectorController");
            long v6_0 = this.$executeStopLiveRPARemainTime.element;
            String v1_2 = new StringBuilder();
            v1_2.append("stopLive after: ");
            v1_2.append(v6_0);
            long v6_1 = new Object[0];
            v10_1.k(v1_2.toString(), v6_1);
            long v6_2 = this.$executeStopLiveRPARemainTime.element;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(v6_2, this) != v0_0) {
                int v10_5 = com.yunke.rpa.YKRpaService.Companion.getInstance();
                String v1_7 = d4.a.d(this.$liveInfo.getTaskInfo().getTaskId());
                long v6_5 = this.$liveInfo.getLiveTaskId();
                if (v6_5 == 0) {
                    v6_5 = "";
                }
                v10_5.stopLive(v1_7, v6_5);
                long v6_6 = this.$advancedTime;
                this.label = 2;
                if (kotlinx.coroutines.DelayKt.b(v6_6, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.e.b(p10);
            } else {
                if (v1_3 != 2) {
                    kotlin.l v9_1 = new IllegalStateException;
                    v9_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_1;
                } else {
                    kotlin.e.b(p10);
                }
            }
        }
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.v("DirectorController").k("stopLive now", v0_1);
        com.yunke.live.business.DirectorController.G(this.this$0, 0, 1, 0);
        return kotlin.l.a;
    }
}
