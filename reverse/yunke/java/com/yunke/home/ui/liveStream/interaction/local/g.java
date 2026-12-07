package com.yunke.home.ui.liveStream.interaction.local;
public final synthetic class g implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.model.vo.ChooseInteractionVO a;
    public final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public synthetic g(com.yunke.home.model.vo.ChooseInteractionVO p1, com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter.w(this.a, this.b, this.c, p3);
        return;
    }
}
