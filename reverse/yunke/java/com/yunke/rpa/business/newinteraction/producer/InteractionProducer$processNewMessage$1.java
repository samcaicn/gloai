package com.yunke.rpa.business.newinteraction.producer;
final class InteractionProducer$processNewMessage$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $msgList;
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.producer.i this$0;

    public InteractionProducer$processNewMessage$1(java.util.List p1, com.yunke.rpa.business.newinteraction.producer.i p2, kotlin.coroutines.c p3)
    {
        this.$msgList = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.newinteraction.producer.InteractionProducer$processNewMessage$1(this.$msgList, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.producer.InteractionProducer$processNewMessage$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v3_2 = new IllegalStateException;
            v3_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_2;
        } else {
            kotlin.e.b(p4);
            kotlin.l v3_7 = this.this$0;
            String v4_1 = this.$msgList.iterator();
            while (v4_1.hasNext()) {
                com.yunke.rpa.model.db.FollowEntity v0_2 = v4_1.next();
                if (!(v0_2 instanceof com.yunke.rpa.model.db.BarrageEntity)) {
                    if (!(v0_2 instanceof com.yunke.rpa.model.db.AudienceEntity)) {
                        if (!(v0_2 instanceof com.yunke.rpa.model.db.LikeEntity)) {
                            if ((v0_2 instanceof com.yunke.rpa.model.db.FollowEntity)) {
                                if (!v3_7.a()) {
                                    com.yunke.live.interaction.LiveInteractionService v1_5 = v3_7.k;
                                    if (v1_5 != null) {
                                        v1_5.j(((com.yunke.rpa.model.db.FollowEntity) v0_2));
                                    }
                                } else {
                                    return kotlin.l.a;
                                }
                            }
                        } else {
                            if (!v3_7.a()) {
                                com.yunke.live.interaction.LiveInteractionService v1_7 = v3_7.k;
                                if (v1_7 != null) {
                                    v1_7.k(((com.yunke.rpa.model.db.LikeEntity) v0_2));
                                }
                            } else {
                                return kotlin.l.a;
                            }
                        }
                    } else {
                        if (!v3_7.a()) {
                            com.yunke.live.interaction.LiveInteractionService v1_9 = v3_7.k;
                            if (v1_9 != null) {
                                v1_9.h(((com.yunke.rpa.model.db.AudienceEntity) v0_2));
                            }
                        } else {
                            return kotlin.l.a;
                        }
                    }
                } else {
                    com.yunke.rpa.model.db.FollowEntity v0_6 = ((com.yunke.rpa.model.db.BarrageEntity) v0_2);
                    com.yunke.live.interaction.LiveInteractionService v1_10 = v0_6.getMsgType();
                    if ((v1_10 == null) || (v1_10.intValue() != 1)) {
                        com.yunke.live.YKLiveService.Companion.getInstance().isInterceptDanmu(v0_6.getMsg());
                        if (!v3_7.a()) {
                            com.yunke.live.interaction.LiveInteractionService v1_15 = v3_7.k;
                            if (v1_15 != null) {
                                v1_15.i(v0_6);
                            }
                        } else {
                            return kotlin.l.a;
                        }
                    }
                }
            }
            return kotlin.l.a;
        }
    }
}
