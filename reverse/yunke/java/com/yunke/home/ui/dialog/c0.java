package com.yunke.home.ui.dialog;
public final synthetic class c0 implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.ui.dialog.ChooseVersionLabelAdapter a;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder b;
    public final synthetic com.yunke.home.model.vo.PlatformVersionVo c;

    public synthetic c0(com.yunke.home.ui.dialog.ChooseVersionLabelAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.model.vo.PlatformVersionVo p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.dialog.ChooseVersionLabelAdapter.u(this.a, this.b, this.c, p3);
        return;
    }
}
