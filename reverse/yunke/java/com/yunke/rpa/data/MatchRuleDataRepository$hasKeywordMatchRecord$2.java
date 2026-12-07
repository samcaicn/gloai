package com.yunke.rpa.data;
final class MatchRuleDataRepository$hasKeywordMatchRecord$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.BarrageEntity $barrageEntity;
    final synthetic String $ruleId;
    final synthetic long $taskId;
    private synthetic Object L$0;
    int label;

    public MatchRuleDataRepository$hasKeywordMatchRecord$2(long p1, String p3, com.yunke.rpa.model.db.BarrageEntity p4, kotlin.coroutines.c p5)
    {
        this.$taskId = p1;
        this.$ruleId = p3;
        this.$barrageEntity = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        com.yunke.rpa.data.MatchRuleDataRepository$hasKeywordMatchRecord$2 v0_1 = new com.yunke.rpa.data.MatchRuleDataRepository$hasKeywordMatchRecord$2(this.$taskId, this.$ruleId, this.$barrageEntity, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.MatchRuleDataRepository$hasKeywordMatchRecord$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v7_4 = new IllegalStateException;
            v7_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_4;
        } else {
            kotlin.e.b(p8);
            if (com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveMatchingRulesDao().queryLastKeywordResult(this.$taskId, this.$ruleId, this.$barrageEntity.getNickname(), this.$barrageEntity.getMsg()) == null) {
                return d4.a.a(0);
            } else {
                return d4.a.a(1);
            }
        }
    }
}
