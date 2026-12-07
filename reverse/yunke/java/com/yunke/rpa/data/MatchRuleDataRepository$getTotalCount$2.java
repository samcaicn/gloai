package com.yunke.rpa.data;
final class MatchRuleDataRepository$getTotalCount$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $taskId;
    int label;

    public MatchRuleDataRepository$getTotalCount$2(long p1, kotlin.coroutines.c p3)
    {
        this.$taskId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.data.MatchRuleDataRepository$getTotalCount$2(this.$taskId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.MatchRuleDataRepository$getTotalCount$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Long v2_5 = new IllegalStateException;
            v2_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_5;
        } else {
            kotlin.e.b(p3);
            try {
                Long v2_2 = ((long) com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveAudienceDao().getTotalCount(this.$taskId));
            } catch (Long v2_3) {
                timber.log.Timber.a.s(v2_3);
                v2_2 = 0;
            }
            return d4.a.d(v2_2);
        }
    }
}
