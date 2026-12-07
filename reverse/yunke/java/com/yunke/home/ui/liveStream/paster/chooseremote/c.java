package com.yunke.home.ui.liveStream.paster.chooseremote;
public final synthetic class c implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.databinding.ItemPasterChooseBinding a;
    public final synthetic com.yunke.home.model.vo.TreeGroupVO b;
    public final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter c;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder d;

    public synthetic c(com.yunke.home.databinding.ItemPasterChooseBinding p1, com.yunke.home.model.vo.TreeGroupVO p2, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p3, com.android.lib.base.adapter.recycler.BindingViewHolder p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter.v(this.a, this.b, this.c, this.d, p4);
        return;
    }
}
