package com.yunke.home.ui.interactionbank.add.remote;
final class AddInteractionDetailsFragment$addInteractionCommentVoiceAdapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment this$0;

    public AddInteractionDetailsFragment$addInteractionCommentVoiceAdapter$2$1(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.live.model.InteractionReplyDetail) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.live.model.InteractionReplyDetail p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        int v1_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.android.lib.base.utils.l.a.d(v1_2, "开始播放");
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer v3_2 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.N(this.this$0);
        String v4_1 = p4.getReply();
        if (v4_1 != null) {
            com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.l(v3_2, v4_1, 0, 2, 0);
            return;
        } else {
            return;
        }
    }
}
