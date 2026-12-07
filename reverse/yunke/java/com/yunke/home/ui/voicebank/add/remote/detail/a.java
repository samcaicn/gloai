package com.yunke.home.ui.voicebank.add.remote.detail;
public final synthetic class a implements android.view.View$OnClickListener {
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder a;
    public final synthetic com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter b;
    public final synthetic com.yunke.home.model.vo.AudioVO c;

    public synthetic a(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter p2, com.yunke.home.model.vo.AudioVO p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter.u(this.a, this.b, this.c, p3);
        return;
    }
}
