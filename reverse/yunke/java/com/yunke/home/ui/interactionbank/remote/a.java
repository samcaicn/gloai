package com.yunke.home.ui.interactionbank.remote;
public final synthetic class a implements android.view.View$OnClickListener {
    public final synthetic com.yunke.api.live.model.InteractionAction a;
    public final synthetic com.yunke.home.databinding.ItemRemoteInteractionBinding b;
    public final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter c;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder d;

    public synthetic a(com.yunke.api.live.model.InteractionAction p1, com.yunke.home.databinding.ItemRemoteInteractionBinding p2, com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter p3, com.android.lib.base.adapter.recycler.BindingViewHolder p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter.u(this.a, this.b, this.c, this.d, p4);
        return;
    }
}
