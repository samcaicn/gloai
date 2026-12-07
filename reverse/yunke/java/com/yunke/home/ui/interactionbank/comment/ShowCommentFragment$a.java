package com.yunke.home.ui.interactionbank.comment;
public final class ShowCommentFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.model.db.table.CommentMaterialEntity a;
    public final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentFragment b;
    public final synthetic int c;

    public ShowCommentFragment$a(com.yunke.home.model.db.table.CommentMaterialEntity p1, com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.a.setName(p3);
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.O(this.b).notifyItemChanged(this.c);
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.S(this.b).g(this.a.getId(), p3);
        return;
    }
}
