package com.yunke.live.interaction;
final class EnhancedUserActionReplyHandler$sendLikeCountThanks$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $people;
    int label;
    final synthetic com.yunke.live.interaction.EnhancedUserActionReplyHandler this$0;

    public EnhancedUserActionReplyHandler$sendLikeCountThanks$1(com.yunke.live.interaction.EnhancedUserActionReplyHandler p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$people = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendLikeCountThanks$1(this.this$0, this.$people, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$sendLikeCountThanks$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.interaction.EnhancedUserActionReplyHandler v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p10);
            String v10_3 = kotlin.text.t.B(((String) kotlin.collections.CollectionsKt___CollectionsKt.s0(com.yunke.live.interaction.EnhancedUserActionReplyHandler.f(this.this$0), kotlin.random.Random.Default)), "{count}", String.valueOf(this.$people), 0, 4, 0);
            com.yunke.live.interaction.EnhancedUserActionReplyHandler v1_1 = this.this$0;
            this.label = 1;
            if (com.yunke.live.interaction.EnhancedUserActionReplyHandler.q(v1_1, v10_3, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_LIKE, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                kotlin.e.b(p10);
            }
        }
        return kotlin.l.a;
    }
}
