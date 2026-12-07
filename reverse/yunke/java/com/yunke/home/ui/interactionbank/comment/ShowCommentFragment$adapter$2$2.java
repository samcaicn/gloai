package com.yunke.home.ui.interactionbank.comment;
final class ShowCommentFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentFragment this$0;

    public ShowCommentFragment$adapter$2$2(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4)
    {
        com.yunke.home.model.db.table.CommentMaterialEntity v4_2 = ((com.yunke.home.model.db.table.CommentMaterialEntity) com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.O(this.this$0).getItem(p4));
        if (v4_2 != null) {
            int v0_2 = com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.P(this.this$0);
            if (v0_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
                v0_2 = 0;
            }
            android.content.Intent v3_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
            v0_2.launch(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity.Companion.build2(v3_2, v4_2));
            return;
        } else {
            return;
        }
    }
}
