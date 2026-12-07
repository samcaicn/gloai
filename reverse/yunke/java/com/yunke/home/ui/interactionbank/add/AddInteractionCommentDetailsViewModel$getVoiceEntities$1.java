package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$getVoiceEntities$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $mid;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel this$0;

    public AddInteractionCommentDetailsViewModel$getVoiceEntities$1(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p1, long p2, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$mid = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getVoiceEntities$1(this.this$0, this.$mid, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getVoiceEntities$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        try {
            if (v1 == 0) {
                kotlin.e.b(p6);
                java.util.List v6_5 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.b(this.this$0);
                long v3 = this.$mid;
                this.label = 1;
                p6 = v6_5.h(v3, this);
                if (p6 != v0) {
                    com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.h(this.this$0).setValue(((java.util.List) p6));
                } else {
                    return v0;
                }
            } else {
                if (v1 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (kotlin.l v5_2) {
            timber.log.Timber.a.s(v5_2);
        }
        return kotlin.l.a;
    }
}
