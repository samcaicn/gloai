package com.yunke.home.ui.liveStream.audio.remote.bygroup;
public final synthetic class b implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.databinding.ItemChooseAudioBinding a;
    public final synthetic com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioAdapter b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public synthetic b(com.yunke.home.databinding.ItemChooseAudioBinding p1, com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioAdapter.v(this.a, this.b, this.c, p3);
        return;
    }
}
