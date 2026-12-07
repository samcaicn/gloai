package com.yunke.aioutbound.view.main.customer.assist;
public final class WechatAccountPopup extends com.lxj.xpopup.impl.PartShadowPopupView {
    public final java.util.List t;
    public final vs0 u;
    public final cy0 v;
    public final fy0 w;

    public WechatAccountPopup(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatActivity p1, java.util.List p2, vs0 p3, cy0 p4, fy0 p5)
    {
        p3.getClass();
        super(p1);
        super.t = p2;
        super.u = p3;
        super.v = p4;
        super.w = p5;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_wechat_account;
    }

    public final void k()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(jo3.rv_list));
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        v0_2.setAdapter(new c05(this));
        return;
    }

    public final void l()
    {
        this.r = 0;
        this.w.invoke();
        return;
    }
}
