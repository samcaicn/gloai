package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$saveInteraction$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.InteractionAction $interactionAction;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel this$0;

    public AddInteractionCommentDetailsViewModel$saveInteraction$2(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p1, com.yunke.api.live.model.InteractionAction p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$interactionAction = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$saveInteraction$2(this.this$0, this.$interactionAction, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$saveInteraction$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.InteractionAction v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p4);
                timber.log.Timber$a v4_4 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.c(this.this$0);
                com.yunke.api.live.model.InteractionAction v1_1 = this.$interactionAction;
                this.label = 1;
                if (v4_4.c(v1_1, this) == v0) {
                    return v0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v3_2 = new IllegalStateException;
                    v3_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v3_2;
                } else {
                    kotlin.e.b(p4);
                }
            }
        } catch (kotlin.l v3_3) {
            timber.log.Timber.a.s(v3_3);
        }
        return kotlin.l.a;
    }
}
