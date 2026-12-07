package com.yunke.rpa.business.interaction.dataengine;
final class KSInteractionDataEngine$listenMessage$3$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $list;
    final synthetic java.util.List $messageNanos;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.rpa.business.interaction.dataengine.o0 this$0;

    public KSInteractionDataEngine$listenMessage$3$1$1(java.util.List p1, com.yunke.rpa.business.interaction.dataengine.o0 p2, java.util.List p3, kotlin.coroutines.c p4)
    {
        this.$messageNanos = p1;
        this.this$0 = p2;
        this.$list = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$3$1$1(this.$messageNanos, this.this$0, this.$list, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$listenMessage$3$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.yunke.rpa.business.interaction.dataengine.o0 v4_0;
        java.util.List v3_1;
        java.util.Iterator v1_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            v3_1 = this.$list;
            v4_0 = this.this$0;
            v1_0 = this.$messageNanos.iterator();
        } else {
            if (v1_2 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                v1_0 = ((java.util.Iterator) this.L$2);
                v3_1 = ((java.util.List) this.L$1);
                v4_0 = ((com.yunke.rpa.business.interaction.dataengine.o0) this.L$0);
                kotlin.e.b(p7);
                if (p7 != null) {
                    v3_1.add(p7);
                }
            }
        }
        if (!v1_0.hasNext()) {
            return kotlin.l.a;
        } else {
            Object v7_5 = ((com.yunke.api.live.model.BaseMessageNano) v1_0.next());
            com.yunke.rpa.business.interaction.msgparser.e v5_2 = ((com.yunke.rpa.business.interaction.msgparser.e) v4_0.k.getValue());
            this.L$0 = v4_0;
            this.L$1 = v3_1;
            this.L$2 = v1_0;
            this.label = 1;
            p7 = v5_2.a(v7_5, this);
            if (p7 != v0) {
            } else {
                return v0;
            }
        }
    }
}
