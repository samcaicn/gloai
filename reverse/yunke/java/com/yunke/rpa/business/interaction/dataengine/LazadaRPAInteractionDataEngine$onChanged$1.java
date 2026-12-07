package com.yunke.rpa.business.interaction.dataengine;
final class LazadaRPAInteractionDataEngine$onChanged$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.android.lib.base.utils.g $message;
    Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.interaction.dataengine.r0 this$0;

    public LazadaRPAInteractionDataEngine$onChanged$1(com.yunke.rpa.business.interaction.dataengine.r0 p1, com.android.lib.base.utils.g p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$message = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$onChanged$1(this.this$0, this.$message, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.LazadaRPAInteractionDataEngine$onChanged$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.l v4_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        j4.l v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            String v5_4 = this.this$0;
            j4.l v1_1 = v5_4.b;
            String v5_2 = ((com.yunke.rpa.business.interaction.msgparser.g) v5_4.e.getValue());
            String v3_1 = this.$message.a();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            String v3_2 = ((String) v3_1);
            this.L$0 = v1_1;
            this.label = 1;
            p5 = v5_2.b(v3_2, this);
            if (p5 != v0) {
                v4_1 = v1_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                v4_1 = ((j4.l) this.L$0);
                kotlin.e.b(p5);
            }
        }
        v4_1.invoke(p5);
        return kotlin.l.a;
    }
}
