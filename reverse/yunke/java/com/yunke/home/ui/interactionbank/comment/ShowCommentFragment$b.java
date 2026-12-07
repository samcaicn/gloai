package com.yunke.home.ui.interactionbank.comment;
public final class ShowCommentFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.db.table.CommentMaterialEntity c;

    public ShowCommentFragment$b(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p1, int p2, com.yunke.home.model.db.table.CommentMaterialEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.O(this.a).f() != 1) {
            com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.O(this.a).removeAt(this.b);
        } else {
            com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.O(this.a).clear();
        }
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.S(this.a).d(this.c.getId());
        return;
    }
}
