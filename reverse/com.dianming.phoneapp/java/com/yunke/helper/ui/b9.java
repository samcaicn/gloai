package com.yunke.helper.ui;
public final synthetic class b9 implements java.lang.Runnable {
    public final synthetic com.yunke.common.net.request.WxCustomerBody a;

    public synthetic b9(com.yunke.common.net.request.WxCustomerBody p1)
    {
        this.a = p1;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.WindowContactInfo.a(this.a);
        return;
    }
}
