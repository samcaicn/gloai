package com.yunke.home.ui.interactionbank.detail;
public final class ShowInteractionFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.model.vo.InteractionVO a;
    public final synthetic com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment b;
    public final synthetic int c;

    public ShowInteractionFragment$a(com.yunke.home.model.vo.InteractionVO p1, com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.a.getAudioInfo().setName(p4);
        com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.N(this.b).notifyItemChanged(this.c);
        com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.Q(this.b).i(Long.parseLong(this.a.getAudioInfo().getId()), p4);
        return;
    }
}
