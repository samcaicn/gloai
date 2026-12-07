package com.yunke.live.interaction.filter;
final class BarrageFilterManager$cleanupAfterLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveTaskId;
    int label;
    final synthetic com.yunke.live.interaction.filter.BarrageFilterManager this$0;

    public BarrageFilterManager$cleanupAfterLive$1(com.yunke.live.interaction.filter.BarrageFilterManager p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$liveTaskId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.interaction.filter.BarrageFilterManager$cleanupAfterLive$1(this.this$0, this.$liveTaskId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.filter.BarrageFilterManager$cleanupAfterLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v7_1 = new IllegalStateException;
            v7_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_1;
        } else {
            kotlin.e.b(p8);
            com.yunke.live.interaction.filter.ViolationWordCollector v1_1 = this.this$0.getStatistics(this.$liveTaskId);
            String v2_1 = timber.log.Timber.a;
            String v3_0 = v2_1.v("BarrageFilterManager");
            String v4_0 = this.$liveTaskId;
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("直播结束统计 - 任务ID: ");
            v5_1.append(v4_0);
            v5_1.append(", 统计: ");
            v5_1.append(v1_1);
            String v4_2 = new Object[0];
            v3_0.a(v5_1.toString(), v4_2);
            com.yunke.live.interaction.filter.ViolationWordCollector v1_6 = com.yunke.live.interaction.filter.ViolationWordCollector.c(com.yunke.live.interaction.filter.BarrageFilterManager.access$getViolationWordCollector$p(this.this$0), 0, 1, 0);
            if (!v1_6.isEmpty()) {
                String v2_2 = v2_1.v("BarrageFilterManager");
                String v3_4 = new StringBuilder();
                v3_4.append("高频违规词发现: ");
                v3_4.append(v1_6);
                String v3_5 = new Object[0];
                v2_2.a(v3_4.toString(), v3_5);
            }
            com.yunke.live.interaction.filter.ViolationWordCollector v1_11 = ((com.yunke.live.interaction.filter.BarragePreFilter) com.yunke.live.interaction.filter.BarrageFilterManager.access$getFilters$p(this.this$0).remove(this.$liveTaskId));
            if (v1_11 != null) {
                v1_11.b();
            }
            com.yunke.live.interaction.filter.BarrageFilterManager.access$getFilterStats$p(this.this$0).remove(this.$liveTaskId);
            com.yunke.live.interaction.filter.BarrageFilterManager.access$getViolationWordCollector$p(this.this$0).e(this.$liveTaskId);
            return kotlin.l.a;
        }
    }
}
