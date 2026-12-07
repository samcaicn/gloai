package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$checkAudio$1$success$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel this$0;

    public AddInteractionCommentDetailsViewModel$checkAudio$1$success$1(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p1, com.luck.picture.lib.entity.LocalMedia p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$localMedia = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$checkAudio$1$success$1(this.this$0, this.$localMedia, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$checkAudio$1$success$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.luck.picture.lib.entity.LocalMedia v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            String v4_2 = this.this$0;
            com.luck.picture.lib.entity.LocalMedia v1_1 = this.$localMedia;
            this.label = 1;
            IllegalStateException v3_1 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.a(v4_2, v1_1, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
