package com.yunke.helper.ui;
 class WxCustomerGenjinInfo$1 extends com.yunke.helper.ui.TimeLineBaseRecyclerAdapter {
    final synthetic android.content.Context c;
    final synthetic com.yunke.helper.ui.WxCustomerGenjinInfo d;

    WxCustomerGenjinInfo$1(com.yunke.helper.ui.WxCustomerGenjinInfo p1, android.content.Context p2, android.content.Context p3)
    {
        this.d = p1;
        this.c = p3;
        super(p2);
        return;
    }

    protected com.yunke.helper.card.TimeLineCard e(android.view.ViewGroup p2, int p3)
    {
        return new com.yunke.helper.card.TimeLineCard(p2, this.c);
    }
}
