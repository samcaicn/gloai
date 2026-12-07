package com.yunke.home.ui.task;
public final synthetic class b implements android.view.View$OnClickListener {
    public final synthetic com.yunke.home.ui.task.LiveTaskAdapter a;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder b;

    public synthetic b(com.yunke.home.ui.task.LiveTaskAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onClick(android.view.View p2)
    {
        com.yunke.home.ui.task.LiveTaskAdapter.u(this.a, this.b, p2);
        return;
    }
}
