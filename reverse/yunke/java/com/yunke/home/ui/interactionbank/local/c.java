package com.yunke.home.ui.interactionbank.local;
public final synthetic class c implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter a;
    public final synthetic com.yunke.home.model.vo.InteractionDetailVO b;

    public synthetic c(com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter p1, com.yunke.home.model.vo.InteractionDetailVO p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onClick(android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter.v(this.a, this.b, p2);
        return;
    }
}
