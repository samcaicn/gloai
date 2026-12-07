package com.yunke.home.ui.ttsbank.remote;
public final synthetic class c implements android.widget.CompoundButton$OnCheckedChangeListener {
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder a;
    public final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter b;

    public synthetic c(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onCheckedChanged(android.widget.CompoundButton p2, boolean p3)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailAdapter.u(this.a, this.b, p2, p3);
        return;
    }
}
