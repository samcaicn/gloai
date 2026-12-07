package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.vo.InteractionDetailVO c;

    public LocalInteractionFragment$b(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p1, int p2, com.yunke.home.model.vo.InteractionDetailVO p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.M(this.a).getItemCount() != 1) {
            com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.M(this.a).removeAt(this.b);
        } else {
            com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.M(this.a).clear();
            this.a.q();
        }
        com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.P(this.a).d(this.c.getInteractionMaterialEntity());
        return;
    }
}
