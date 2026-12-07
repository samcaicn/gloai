package com.yunke.home.ui.dialog;
public final synthetic class i implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.model.vo.ChoosePlatformVO a;
    public final synthetic com.yunke.home.ui.dialog.ChooseLabelAdapter b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public synthetic i(com.yunke.home.model.vo.ChoosePlatformVO p1, com.yunke.home.ui.dialog.ChooseLabelAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.dialog.ChooseLabelAdapter.u(this.a, this.b, this.c, p3);
        return;
    }
}
