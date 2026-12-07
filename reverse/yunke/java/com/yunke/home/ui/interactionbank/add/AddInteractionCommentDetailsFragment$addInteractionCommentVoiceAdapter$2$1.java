package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsFragment$addInteractionCommentVoiceAdapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment this$0;

    public AddInteractionCommentDetailsFragment$addInteractionCommentVoiceAdapter$2$1(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        int v1_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.android.lib.base.utils.l.a.d(v1_2, "开始播放");
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.l(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.R(this.this$0), p4.getUrl(), 0, 2, 0);
        return;
    }
}
