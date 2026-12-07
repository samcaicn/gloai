package com.yunke.rpa.business.scripts.kuaishou;
final class KSScript$captureLiveData$1$6 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.EndLiveEntity $endLiveEntity;
    int label;

    public KSScript$captureLiveData$1$6(com.yunke.rpa.model.db.EndLiveEntity p1, kotlin.coroutines.c p2)
    {
        this.$endLiveEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.scripts.kuaishou.KSScript$captureLiveData$1$6(this.$endLiveEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.kuaishou.KSScript$captureLiveData$1$6) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            String v1_2 = this.$endLiveEntity;
            Object[] v4_0 = new StringBuilder();
            v4_0.append("上报直播结束数据=");
            v4_0.append(v1_2);
            Object[] v4_1 = new Object[0];
            timber.log.Timber.a.k(v4_0.toString(), v4_1);
            com.yunke.rpa.business.newinteraction.c v7_1 = this.$endLiveEntity;
            this.label = 1;
            if (com.yunke.rpa.data.d.e(v7_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        com.yunke.rpa.business.d.e(this.$endLiveEntity);
        com.yunke.rpa.business.scripts.kuaishou.d.e = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.a = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.b = 0;
        com.yunke.rpa.business.scripts.kuaishou.d.d = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        return kotlin.l.a;
    }
}
