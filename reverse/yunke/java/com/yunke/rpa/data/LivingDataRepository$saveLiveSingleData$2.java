package com.yunke.rpa.data;
final class LivingDataRepository$saveLiveSingleData$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.LiveSingleDataEntity $liveSingleDataEntity;
    int label;

    public LivingDataRepository$saveLiveSingleData$2(com.yunke.rpa.model.db.LiveSingleDataEntity p1, kotlin.coroutines.c p2)
    {
        this.$liveSingleDataEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.data.LivingDataRepository$saveLiveSingleData$2(this.$liveSingleDataEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.LivingDataRepository$saveLiveSingleData$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveSingleDataDao().upsert(this.$liveSingleDataEntity);
            return kotlin.l.a;
        }
    }
}
