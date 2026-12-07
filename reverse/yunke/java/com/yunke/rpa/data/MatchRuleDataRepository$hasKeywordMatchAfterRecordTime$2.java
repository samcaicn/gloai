package com.yunke.rpa.data;
final class MatchRuleDataRepository$hasKeywordMatchAfterRecordTime$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.BarrageEntity $barrageEntity;
    final synthetic long $taskId;
    int label;

    public MatchRuleDataRepository$hasKeywordMatchAfterRecordTime$2(long p1, com.yunke.rpa.model.db.BarrageEntity p3, kotlin.coroutines.c p4)
    {
        this.$taskId = p1;
        this.$barrageEntity = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.data.MatchRuleDataRepository$hasKeywordMatchAfterRecordTime$2(this.$taskId, this.$barrageEntity, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.MatchRuleDataRepository$hasKeywordMatchAfterRecordTime$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v10_5 = new IllegalStateException;
            v10_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v10_5;
        } else {
            kotlin.e.b(p11);
            try {
                Boolean v10_3;
                if (com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveMatchingRulesDao().queryLastKeywordResultAfterRecordTime(this.$taskId, (System.currentTimeMillis() - ((long) 180000)), this.$barrageEntity.getMsg()) <= 0) {
                    v10_3 = 0;
                } else {
                    v10_3 = 1;
                }
            } catch (timber.log.Timber$a v0_4) {
                timber.log.Timber.a.s(v0_4);
                return d4.a.a(0);
            }
            return d4.a.a(v10_3);
        }
    }
}
