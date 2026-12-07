package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerDeleteSeaPopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int v;
    public final java.util.List s;
    public final tt0 t;
    public int u;

    public CustomerDeleteSeaPopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, java.util.List p2, tt0 p3)
    {
        p2.getClass();
        super(p1);
        super.s = p2;
        super.t = p3;
        super.u = -1;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_delete_sea;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) this.getContext().getResources().getDisplayMetrics().heightPixels) * 1061158912));
    }

    public final void k()
    {
        android.view.View v0_6 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.rv_public_sea_list));
        v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        v0_6.setAdapter(new qt0(this));
        this.findViewById(jo3.tv_cancel).setOnClickListener(new pt0(this, 0));
        this.findViewById(jo3.tv_confirm).setOnClickListener(new pt0(this, 1));
        return;
    }
}
