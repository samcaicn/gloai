package com.yunke.rpa.data;
final class LivingDataRepository$saveShare$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.ShareEntity $shareEntity;
    int label;

    public LivingDataRepository$saveShare$2(com.yunke.rpa.model.db.ShareEntity p1, kotlin.coroutines.c p2)
    {
        this.$shareEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.data.LivingDataRepository$saveShare$2(this.$shareEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.LivingDataRepository$saveShare$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            try {
                com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveShareDao().upsert(this.$shareEntity);
            } catch (kotlin.l v1_2) {
                timber.log.Timber.a.s(v1_2);
            }
            return kotlin.l.a;
        }
    }
}
