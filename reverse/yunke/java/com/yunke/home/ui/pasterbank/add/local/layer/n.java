package com.yunke.home.ui.pasterbank.add.local.layer;
public final synthetic class n implements android.view.View$OnClickListener {
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder a;
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter b;
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.LayerItem c;

    public synthetic n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p2, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter.u(this.a, this.b, this.c, p3);
        return;
    }
}
