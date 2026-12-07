package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.model.vo.InteractionDetailVO a;
    public final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionFragment b;
    public final synthetic int c;

    public LocalInteractionFragment$a(com.yunke.home.model.vo.InteractionDetailVO p1, com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.a.getInteractionMaterialEntity().setName(p4);
        com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.M(this.b).notifyItemChanged(this.c);
        com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.P(this.b).i(this.a.getInteractionMaterialEntity().getId(), p4);
        return;
    }
}
