package com.yunke.home.ui.liveStream.paster.remote;
public final synthetic class a implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.model.vo.ChoosePasterGroupVO a;
    public final synthetic com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public synthetic a(com.yunke.home.model.vo.ChoosePasterGroupVO p1, com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter.v(this.a, this.b, this.c, p3);
        return;
    }
}
