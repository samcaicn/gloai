package com.yunke.rpa.business;
final class RPAManager$startLivePresenceReport$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveTaskId;
    int label;

    public RPAManager$startLivePresenceReport$1$1(String p1, kotlin.coroutines.c p2)
    {
        this.$liveTaskId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.RPAManager$startLivePresenceReport$1$1(this.$liveTaskId, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$startLivePresenceReport$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.c v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            String v5_5 = new com.yunke.rpa.data.h();
            com.yunke.rpa.business.c v1_4 = this.$liveTaskId;
            this.label = 1;
            p5 = v5_5.s(v1_4);
            if (p5 != v0) {
                String v5_2 = kotlinx.coroutines.flow.e.f(((kotlinx.coroutines.flow.c) p5), new com.yunke.rpa.business.RPAManager$startLivePresenceReport$1$1$1(0));
                this.label = 2;
                if (v5_2.collect(com.yunke.rpa.business.c.a, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p5);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v4_2 = new IllegalStateException;
                    v4_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_2;
                } else {
                    kotlin.e.b(p5);
                }
            }
        }
        return kotlin.l.a;
    }
}
