package com.yunke.home.ui.liveStream.paster.choose;
public final synthetic class a implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.model.vo.TreeGroupVO a;
    public final synthetic com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public synthetic a(com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter.w(this.a, this.b, this.c, p3);
        return;
    }
}
