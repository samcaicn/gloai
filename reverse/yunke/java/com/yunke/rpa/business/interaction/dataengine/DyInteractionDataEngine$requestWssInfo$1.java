package com.yunke.rpa.business.interaction.dataengine;
final class DyInteractionDataEngine$requestWssInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomCode;
    int label;
    final synthetic com.yunke.rpa.business.interaction.dataengine.d0 this$0;

    public DyInteractionDataEngine$requestWssInfo$1(com.yunke.rpa.business.interaction.dataengine.d0 p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomCode = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$requestWssInfo$1(this.this$0, this.$roomCode, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$requestWssInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.interaction.dataengine.c0 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            String v5_6 = this.this$0.c;
            com.yunke.rpa.business.interaction.dataengine.c0 v1_5 = this.$roomCode;
            this.label = 1;
            p5 = v5_6.p(v1_5);
            if (p5 != v0) {
                String v5_3 = kotlinx.coroutines.flow.e.f(kotlinx.coroutines.flow.e.z(((kotlinx.coroutines.flow.c) p5), kotlinx.coroutines.x0.b()), new com.yunke.rpa.business.interaction.dataengine.DyInteractionDataEngine$requestWssInfo$1$1(0));
                this.label = 2;
                if (v5_3.collect(com.yunke.rpa.business.interaction.dataengine.c0.a, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p5);
            } else {
                if (v1_1 != 2) {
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
