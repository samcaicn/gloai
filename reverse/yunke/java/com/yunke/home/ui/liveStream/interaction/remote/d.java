package com.yunke.home.ui.liveStream.interaction.remote;
public final synthetic class d implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.model.vo.ChooseInteractionVO a;
    public final synthetic com.yunke.home.databinding.ItemChooseReplyBinding b;
    public final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter c;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder d;

    public synthetic d(com.yunke.home.model.vo.ChooseInteractionVO p1, com.yunke.home.databinding.ItemChooseReplyBinding p2, com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter p3, com.android.lib.base.adapter.recycler.BindingViewHolder p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter.u(this.a, this.b, this.c, this.d, p4);
        return;
    }
}
