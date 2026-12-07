package com.yunke.rpa.business;
final class RPAManager$onStartLiveSuccess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;

    public RPAManager$onStartLiveSuccess$1(com.yunke.api.live.model.LiveInfo p1, kotlin.coroutines.c p2)
    {
        this.$liveInfo = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.RPAManager$onStartLiveSuccess$1(this.$liveInfo, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$onStartLiveSuccess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
            com.yunke.rpa.business.d.h();
            com.yunke.rpa.business.datareport.h v2_2 = com.yunke.rpa.business.d.a;
            if (v2_2 != null) {
                v2_2.c();
            }
            com.yunke.rpa.business.d.a = 0;
            com.yunke.rpa.business.datareport.h v2_5 = new com.yunke.rpa.business.newinteraction.c(this.$liveInfo);
            v2_5.b();
            com.yunke.rpa.business.d.a = v2_5;
            com.yunke.rpa.business.datareport.h v2_7 = new com.yunke.rpa.business.datareport.h(this.$liveInfo);
            com.yunke.rpa.business.d.b = v2_7;
            v2_7.d();
            return kotlin.l.a;
        }
    }
}
