package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsFragment$addInteractionCommentTextAdapter$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment this$0;

    public AddInteractionCommentDetailsFragment$addInteractionCommentTextAdapter$2(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter invoke()
    {
        int v0_5;
        int v0_3 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.M(this.this$0);
        if (v0_3 == 0) {
            v0_5 = com.yunke.api.live.model.LivePlatform.CUSTOM.getValue();
        } else {
            v0_5 = v0_3.getLivePlatform();
        }
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter(a3.g.a.a(com.yunke.api.live.model.LivePlatformKt.intToLivePlatform(v0_5)), new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$addInteractionCommentTextAdapter$2$1(this.this$0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
