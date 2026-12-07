package com.yunke.home.ui.liveStream.video.remote;
public final synthetic class c implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.databinding.ItemChooseVideoBinding a;
    public final synthetic com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public synthetic c(com.yunke.home.databinding.ItemChooseVideoBinding p1, com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter.v(this.a, this.b, this.c, p3);
        return;
    }
}
