package com.yunke.helper.ui;
 class WxCustomerGenjinInfo$2$1 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.ui.WxCustomerGenjinInfo$2 d;

    WxCustomerGenjinInfo$2$1(com.yunke.helper.ui.WxCustomerGenjinInfo$2 p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((com.yunke.common.net.entity.CustomerLableEntity) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, com.yunke.common.net.entity.CustomerLableEntity p4)
    {
        android.view.View v2_4 = android.view.LayoutInflater.from(this.d.a.getContext()).inflate(2131559578, 0);
        ((android.widget.TextView) v2_4.findViewById(2131365595)).setText(p4.getTag());
        return v2_4;
    }
}
