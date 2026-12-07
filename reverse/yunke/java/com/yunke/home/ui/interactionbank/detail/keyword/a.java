package com.yunke.home.ui.interactionbank.detail.keyword;
public final synthetic class a implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.model.vo.ChooseLabelVO a;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder b;
    public final synthetic com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter c;

    public synthetic a(com.yunke.home.model.vo.ChooseLabelVO p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter.u(this.a, this.b, this.c, p3);
        return;
    }
}
