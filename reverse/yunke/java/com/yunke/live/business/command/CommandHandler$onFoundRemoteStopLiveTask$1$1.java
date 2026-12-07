package com.yunke.live.business.command;
final class CommandHandler$onFoundRemoteStopLiveTask$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $it;
    final synthetic String $taskId;
    final synthetic long $taskNumber;
    int label;

    public CommandHandler$onFoundRemoteStopLiveTask$1$1(long p1, String p3, com.yunke.api.live.model.LiveInfo p4, kotlin.coroutines.c p5)
    {
        this.$taskNumber = p1;
        this.$taskId = p3;
        this.$it = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.live.business.command.CommandHandler$onFoundRemoteStopLiveTask$1$1(this.$taskNumber, this.$taskId, this.$it, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.command.CommandHandler$onFoundRemoteStopLiveTask$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_2 = this.label;
        if (v1_2 == 0) {
            kotlin.e.b(p7);
            int v7_4 = com.yunke.live.YKLiveService.Companion;
            v7_4.getInstance().closeLiveByRpa(this.$taskNumber, this.$taskId);
            v7_4.getInstance().stopTask(this.$it);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(15000, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
        return kotlin.l.a;
    }
}
