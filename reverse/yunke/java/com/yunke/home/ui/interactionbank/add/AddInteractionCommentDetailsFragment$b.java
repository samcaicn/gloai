package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentDetailsFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment a;
    public final synthetic com.yunke.home.model.db.table.InteractionMaterialVoiceEntity b;
    public final synthetic int c;

    public AddInteractionCommentDetailsFragment$b(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1, com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (!com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.T(this.a).remove(this.b)) {
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.S(this.a).add(this.b);
        } else {
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.U(this.a).l(this.b.getUrl());
        }
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.J(this.a).removeAt(this.c);
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.W(this.a);
        return;
    }
}
