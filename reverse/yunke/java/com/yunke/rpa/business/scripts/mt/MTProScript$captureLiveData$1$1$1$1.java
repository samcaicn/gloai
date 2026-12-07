package com.yunke.rpa.business.scripts.mt;
final class MTProScript$captureLiveData$1$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.EndLiveEntity $endLiveEntity;
    int label;

    public MTProScript$captureLiveData$1$1$1$1(com.yunke.rpa.model.db.EndLiveEntity p1, kotlin.coroutines.c p2)
    {
        this.$endLiveEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.mt.MTProScript$captureLiveData$1$1$1$1(this.$endLiveEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.mt.MTProScript$captureLiveData$1$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p4);
            int v4_3 = this.$endLiveEntity;
            this.label = 1;
            if (com.yunke.rpa.data.d.e(v4_3, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        com.yunke.rpa.business.d.e(this.$endLiveEntity);
        com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
        com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
        return kotlin.l.a;
    }
}
