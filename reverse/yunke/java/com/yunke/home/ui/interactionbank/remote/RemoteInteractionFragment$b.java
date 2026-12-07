package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment a;
    public final synthetic com.yunke.api.live.model.InteractionAction b;
    public final synthetic int c;

    public RemoteInteractionFragment$b(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p1, com.yunke.api.live.model.InteractionAction p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel v0_1 = com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment.O(this.a);
        String v1_1 = this.b.getId();
        if (v1_1 != null) {
            v0_1.h(v1_1, this.c);
            return;
        } else {
            return;
        }
    }
}
