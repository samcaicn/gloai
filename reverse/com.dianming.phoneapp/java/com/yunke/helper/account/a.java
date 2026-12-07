package com.yunke.helper.account;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.helper.account.ReadLocalConfig a;
    public final synthetic String b;

    public synthetic a(com.yunke.helper.account.ReadLocalConfig p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.account.ReadLocalConfig.a(this.a, this.b);
        return;
    }
}
