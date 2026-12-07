package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsFragment$addInteractionCommentVoiceAdapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment this$0;

    public AddInteractionCommentDetailsFragment$addInteractionCommentVoiceAdapter$2$2(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.H(this.this$0, p2, p3);
        return;
    }
}
