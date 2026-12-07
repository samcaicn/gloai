package com.yunke.home.ui.videobank.add.local;
public final synthetic class c implements android.view.View$OnClickListener {
    public final synthetic int a;
    public final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter b;
    public final synthetic com.yunke.home.model.vo.GroupVO c;

    public synthetic c(int p1, com.yunke.home.ui.videobank.add.local.GroupListAdapter p2, com.yunke.home.model.vo.GroupVO p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p3)
    {
        com.yunke.home.ui.videobank.add.local.GroupListAdapter.u(this.a, this.b, this.c, p3);
        return;
    }
}
