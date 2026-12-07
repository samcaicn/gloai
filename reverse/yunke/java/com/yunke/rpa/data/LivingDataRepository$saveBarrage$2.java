package com.yunke.rpa.data;
final class LivingDataRepository$saveBarrage$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.BarrageEntity $barrageEntity;
    int label;

    public LivingDataRepository$saveBarrage$2(com.yunke.rpa.model.db.BarrageEntity p1, kotlin.coroutines.c p2)
    {
        this.$barrageEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.data.LivingDataRepository$saveBarrage$2(this.$barrageEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.LivingDataRepository$saveBarrage$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            this.$barrageEntity.setId(com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveBarrageDao().upsert(this.$barrageEntity));
            return kotlin.l.a;
        }
    }
}
