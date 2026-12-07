package com.yunke.home.ui.interactionbank.add.remote;
public final synthetic class h implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter a;
    public final synthetic com.yunke.api.live.model.InteractionReplyDetail b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public synthetic h(com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter p1, com.yunke.api.live.model.InteractionReplyDetail p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter.v(this.a, this.b, this.c, p3);
        return;
    }
}
