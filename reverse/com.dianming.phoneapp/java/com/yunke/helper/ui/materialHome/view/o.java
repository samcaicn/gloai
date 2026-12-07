package com.yunke.helper.ui.materialHome.view;
public final synthetic class o implements android.view.View$OnLayoutChangeListener {
    public final synthetic androidx.recyclerview.widget.RecyclerView a;
    public final synthetic com.yunke.helper.ui.materialHome.view.TreeIndicator b;

    public synthetic o(androidx.recyclerview.widget.RecyclerView p1, com.yunke.helper.ui.materialHome.view.TreeIndicator p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onLayoutChange(android.view.View p12, int p13, int p14, int p15, int p16, int p17, int p18, int p19, int p20)
    {
        com.yunke.helper.ui.materialHome.view.TreeIndicator.a(this.a, this.b, p12, p13, p14, p15, p16, p17, p18, p19, p20);
        return;
    }
}
