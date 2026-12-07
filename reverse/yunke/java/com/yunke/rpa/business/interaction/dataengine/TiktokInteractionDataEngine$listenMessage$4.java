package com.yunke.rpa.business.interaction.dataengine;
final class TiktokInteractionDataEngine$listenMessage$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.interaction.dataengine.o this$0;

    public TiktokInteractionDataEngine$listenMessage$4(com.yunke.rpa.business.interaction.dataengine.o p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.TiktokInteractionDataEngine$listenMessage$4) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.interaction.dataengine.n v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            String v5_1 = com.yunke.api.live.YKDanmakuHookManager.Companion.getInstance().d();
            com.yunke.rpa.business.interaction.dataengine.n v1_1 = new com.yunke.rpa.business.interaction.dataengine.n(this.this$0);
            this.label = 1;
            if (v5_1.collect(v1_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p5);
            } else {
                kotlin.KotlinNothingValueException v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            }
        }
        kotlin.KotlinNothingValueException v4_2 = new kotlin.KotlinNothingValueException;
        v4_2();
        throw v4_2;
    }
}
