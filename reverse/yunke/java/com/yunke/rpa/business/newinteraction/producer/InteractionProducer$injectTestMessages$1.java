package com.yunke.rpa.business.newinteraction.producer;
final class InteractionProducer$injectTestMessages$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $msgList;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.i this$0;

    public InteractionProducer$injectTestMessages$1(java.util.List p1, com.yunke.rpa.business.newinteraction.producer.i p2, kotlin.coroutines.c p3)
    {
        this.$msgList = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$injectTestMessages$1(this.$msgList, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.InteractionProducer$injectTestMessages$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        int v1_0;
        com.yunke.rpa.business.newinteraction.producer.InteractionProducer$processNewMessage$1 v5_1;
        java.util.List v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p9);
            v5_1 = new com.yunke.rpa.data.d();
            v1_0 = this.$msgList.iterator();
        } else {
            if ((v1_1 != 1) && ((v1_1 != 2) && (v1_1 != 3))) {
                IllegalStateException v8_1 = new IllegalStateException;
                v8_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_1;
            } else {
                v1_0 = ((java.util.Iterator) this.L$1);
                v5_1 = ((com.yunke.rpa.data.d) this.L$0);
                kotlin.e.b(p9);
            }
        }
        while (v1_0.hasNext()) {
            Object v9_7 = v1_0.next();
            if (!(v9_7 instanceof com.yunke.rpa.model.db.AudienceEntity)) {
                if (!(v9_7 instanceof com.yunke.rpa.model.db.LikeEntity)) {
                    if ((v9_7 instanceof com.yunke.rpa.model.db.FollowEntity)) {
                        Object v9_8 = ((com.yunke.rpa.model.db.FollowEntity) v9_7);
                        this.L$0 = v5_1;
                        this.L$1 = v1_0;
                        this.label = 3;
                        if (v5_1.f(v9_8, this) == v0_0) {
                        }
                    }
                } else {
                    Object v9_10 = ((com.yunke.rpa.model.db.LikeEntity) v9_7);
                    this.L$0 = v5_1;
                    this.L$1 = v1_0;
                    this.label = 2;
                    if (v5_1.g(v9_10, this) == v0_0) {
                    }
                }
            } else {
                Object v9_12 = ((com.yunke.rpa.model.db.AudienceEntity) v9_7);
                this.L$0 = v5_1;
                this.L$1 = v1_0;
                this.label = 1;
                if (v5_1.c(v9_12, this) == v0_0) {
                }
            }
            return v0_0;
        }
        Object v9_4 = this.this$0;
        kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) v9_4.f.getValue()), 0, 0, new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$processNewMessage$1(this.$msgList, v9_4, 0), 3, 0);
        this.this$0.e.invoke(this.$msgList);
        return kotlin.l.a;
    }
}
