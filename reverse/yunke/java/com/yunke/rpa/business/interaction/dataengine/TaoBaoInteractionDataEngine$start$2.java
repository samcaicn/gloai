package com.yunke.rpa.business.interaction.dataengine;
final class TaoBaoInteractionDataEngine$start$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.interaction.dataengine.g this$0;

    public TaoBaoInteractionDataEngine$start$2(com.yunke.rpa.business.interaction.dataengine.g p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.TaoBaoInteractionDataEngine$start$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.interaction.dataengine.f v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            com.yunke.rpa.business.interaction.dataengine.f v1_2 = new com.yunke.rpa.business.interaction.dataengine.f(this.this$0);
            this.label = 1;
            if (com.yunke.rpa.business.scripts.taobao.e.b.collect(v1_2, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 == 1) {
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
