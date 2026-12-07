package com.yunke.helper.ui.wxWindows;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic com.yunke.common.net.request.WxCustomerBody a;
    public final synthetic int b;

    public synthetic b(com.yunke.common.net.request.WxCustomerBody p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.wxWindows.CustomersInfoUtil.b(this.a, this.b);
        return;
    }
}
