package com.yunke.home.ui.interactionbank.add.remote;
final class AddInteractionDetailsFragment$addInteractionCommentTextAdapter$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment this$0;

    public AddInteractionDetailsFragment$addInteractionCommentTextAdapter$2(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter invoke()
    {
        int v0_3;
        int v0_2 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.K(this.this$0);
        if (v0_2 == 0) {
            v0_3 = com.yunke.api.live.model.LivePlatform.CUSTOM;
        } else {
            v0_3 = v0_2.getLivePlatform();
            if (v0_3 == 0) {
            }
        }
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter(a3.g.a.a(v0_3), new com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment$addInteractionCommentTextAdapter$2$1(this.this$0));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
