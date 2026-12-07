package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.api.live.model.InteractionAction a;
    public final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment b;
    public final synthetic int c;

    public RemoteInteractionFragment$a(com.yunke.api.live.model.InteractionAction p1, com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.a.setName(p2);
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment.O(this.b).s(this.a, this.c);
        return;
    }
}
