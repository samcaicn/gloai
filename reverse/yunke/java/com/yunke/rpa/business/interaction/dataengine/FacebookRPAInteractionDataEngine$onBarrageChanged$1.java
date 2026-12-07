package com.yunke.rpa.business.interaction.dataengine;
final class FacebookRPAInteractionDataEngine$onBarrageChanged$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $content;
    final synthetic String $nickname;
    Object L$0;
    int label;
    final synthetic com.yunke.rpa.business.interaction.dataengine.h0 this$0;

    public FacebookRPAInteractionDataEngine$onBarrageChanged$1(com.yunke.rpa.business.interaction.dataengine.h0 p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$nickname = p2;
        this.$content = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.interaction.dataengine.FacebookRPAInteractionDataEngine$onBarrageChanged$1(this.this$0, this.$nickname, this.$content, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.FacebookRPAInteractionDataEngine$onBarrageChanged$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.l v5_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        j4.l v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            String v6_4 = this.this$0;
            j4.l v1_1 = v6_4.b;
            String v6_2 = ((com.yunke.rpa.business.interaction.msgparser.d) v6_4.d.getValue());
            String v3 = this.$nickname;
            String v4 = this.$content;
            this.L$0 = v1_1;
            this.label = 1;
            p6 = v6_2.b(v3, v4, this);
            if (p6 != v0) {
                v5_1 = v1_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                v5_1 = ((j4.l) this.L$0);
                kotlin.e.b(p6);
            }
        }
        v5_1.invoke(p6);
        return kotlin.l.a;
    }
}
