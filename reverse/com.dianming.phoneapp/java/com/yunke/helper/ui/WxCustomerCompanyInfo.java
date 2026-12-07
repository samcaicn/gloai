package com.yunke.helper.ui;
public class WxCustomerCompanyInfo extends android.widget.FrameLayout {
    private androidx.recyclerview.widget.RecyclerView a;
    private com.yunke.helper.ui.CustomeBaseRecyclerAdapter b;

    public WxCustomerCompanyInfo(android.content.Context p1)
    {
        super(p1);
        super.a(p1);
        return;
    }

    void a(android.content.Context p3)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560524, this);
        com.yunke.helper.ui.WxCustomerCompanyInfo$1 v0_5 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.a = v0_5;
        v0_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(p3));
        com.yunke.helper.ui.WxCustomerCompanyInfo$1 v0_2 = new com.yunke.helper.ui.WxCustomerCompanyInfo$1(this, p3, p3);
        this.b = v0_2;
        this.a.setAdapter(v0_2);
        return;
    }

    public void b()
    {
        this.b.f(new java.util.ArrayList());
        this.b.notifyDataSetChanged();
        return;
    }

    public void c(java.util.List p2)
    {
        this.b.f(p2);
        this.b.notifyDataSetChanged();
        return;
    }
}
