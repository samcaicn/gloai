package com.yunke.live;
final class YKLiveService$stopTask$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $taskId;
    final synthetic long $taskNumber;
    int label;
    final synthetic com.yunke.live.YKLiveService this$0;

    public YKLiveService$stopTask$2(com.yunke.live.YKLiveService p1, String p2, long p3, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        this.$taskNumber = p3;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.live.YKLiveService$stopTask$2(this.this$0, this.$taskId, this.$taskNumber, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.YKLiveService$stopTask$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        long v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            com.yunke.live.business.guitask.TaskExecutor.Companion.getInstance().g();
            com.yunke.live.YKLiveService v6_2 = com.yunke.live.YKLiveService.access$getLiveRepository(this.this$0);
            String v1_1 = new com.yunke.live.model.response.EndLive(this.$taskId);
            this.label = 1;
            if (v6_2.f(v1_1, this) != v0_0) {
                com.yunke.live.YKLiveService v6_5 = com.yunke.live.YKLiveService.access$getLiveRepository(this.this$0);
                String v1_3 = this.$taskId;
                this.label = 2;
                if (v6_5.g(v1_3, 2, this) == v0_0) {
                    return v0_0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p6);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        }
        com.yunke.live.YKLiveService.access$notifyMainSaveStopLive(this.this$0, this.$taskNumber);
        return kotlin.l.a;
    }
}
