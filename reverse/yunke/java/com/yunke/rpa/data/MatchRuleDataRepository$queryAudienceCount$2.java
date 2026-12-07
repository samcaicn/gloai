package com.yunke.rpa.data;
final class MatchRuleDataRepository$queryAudienceCount$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.Date $currentTime;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic java.util.Date $recordTime;
    final synthetic long $taskId;
    int label;

    public MatchRuleDataRepository$queryAudienceCount$2(com.yunke.api.live.model.LivePlatform p1, long p2, java.util.Date p4, java.util.Date p5, kotlin.coroutines.c p6)
    {
        this.$livePlatform = p1;
        this.$taskId = p2;
        this.$recordTime = p4;
        this.$currentTime = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.rpa.data.MatchRuleDataRepository$queryAudienceCount$2(this.$livePlatform, this.$taskId, this.$recordTime, this.$currentTime, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.MatchRuleDataRepository$queryAudienceCount$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Integer v3_4 = new IllegalStateException;
            v3_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_4;
        } else {
            kotlin.e.b(p4);
            try {
                Integer v3_1;
                if (this.$livePlatform == com.yunke.api.live.model.LivePlatform.TB) {
                    v3_1 = com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveAudienceDao().getTotalCount(this.$taskId);
                } else {
                    v3_1 = com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveAudienceDao().queryLiveAudienceCount(this.$taskId, this.$recordTime, this.$currentTime);
                }
            } catch (Integer v3_3) {
                timber.log.Timber.a.s(v3_3);
                v3_1 = 0;
            }
            return d4.a.c(v3_1);
        }
    }
}
