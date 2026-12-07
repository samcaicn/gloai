package com.yunke.live.interaction;
final class LiveInteractionService$onAudienceEnter$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.rpa.model.db.AudienceEntity $entity;
    int label;
    final synthetic com.yunke.live.interaction.LiveInteractionService this$0;

    public LiveInteractionService$onAudienceEnter$1(com.yunke.live.interaction.LiveInteractionService p1, com.yunke.rpa.model.db.AudienceEntity p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$entity = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.interaction.LiveInteractionService$onAudienceEnter$1(this.this$0, this.$entity, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.LiveInteractionService$onAudienceEnter$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_4 = new IllegalStateException;
            v4_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_4;
        } else {
            kotlin.e.b(p5);
            if ((com.yunke.live.interaction.LiveInteractionService.a(this.this$0) == null) || ((com.yunke.live.interaction.LiveInteractionService.a(this.this$0) instanceof com.yunke.rpa.business.newinteraction.producer.c))) {
                com.yunke.live.interaction.LiveInteractionService.g(this.this$0).x(this.$entity);
                String v1_9 = timber.log.Timber.a.v("LiveInteractionService");
                kotlin.l v4_2 = this.$entity.getNickname();
                Object[] v2_2 = new StringBuilder();
                v2_2.append("已由增强版进场处理器处理: ");
                v2_2.append(v4_2);
                Object[] v2_3 = new Object[0];
                v1_9.a(v2_2.toString(), v2_3);
            } else {
                String v1_11 = com.yunke.live.interaction.LiveInteractionService.a(this.this$0);
                if (v1_11 != null) {
                    v1_11.c(this.$entity);
                }
                Object[] v2_4 = new Object[0];
                timber.log.Timber.a.v("LiveInteractionService").a("已由数字人处理", v2_4);
                return kotlin.l.a;
            }
            return kotlin.l.a;
        }
    }
}
