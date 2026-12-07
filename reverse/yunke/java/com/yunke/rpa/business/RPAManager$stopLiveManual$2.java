package com.yunke.rpa.business;
final class RPAManager$stopLiveManual$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.EndLiveEntity $endLiveEntity;
    int label;

    public RPAManager$stopLiveManual$2(com.yunke.rpa.model.db.EndLiveEntity p1, kotlin.coroutines.c p2)
    {
        this.$endLiveEntity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.RPAManager$stopLiveManual$2(this.$endLiveEntity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$stopLiveManual$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p5);
            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(0);
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
            com.yunke.live.data.LiveRepository v5_1 = this.$endLiveEntity;
            if (v5_1 != null) {
                com.yunke.rpa.business.datareport.a.a(v5_1);
            }
            com.yunke.live.data.LiveRepository v5_3;
            com.yunke.live.data.LiveRepository v5_2 = com.yunke.rpa.business.d.c;
            if (v5_2 == null) {
                v5_3 = 0;
            } else {
                v5_3 = v5_2.getYunkeRoomId();
            }
            if ((v5_3 != null) && (v5_3.length() != 0)) {
                int v1_3;
                com.yunke.live.data.LiveRepository v5_6 = new com.yunke.live.data.LiveRepository();
                int v1_2 = com.yunke.rpa.business.d.c;
                if (v1_2 == 0) {
                    v1_3 = 0;
                } else {
                    v1_3 = v1_2.getYunkeRoomId();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                this.label = 1;
                if (v5_6.e(v1_3, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 != 1) {
                Object v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        Object v4_3 = com.yunke.rpa.business.d.a;
        if (v4_3 != null) {
            v4_3.c();
        }
        com.yunke.rpa.business.d.a = 0;
        Object v4_4 = com.yunke.rpa.business.d.b;
        if (v4_4 != null) {
            v4_4.e();
        }
        com.yunke.rpa.business.d.b = 0;
        com.yunke.rpa.business.d.j(com.yunke.rpa.business.d.c);
        com.yunke.rpa.business.d.c = 0;
        return kotlin.l.a;
    }
}
