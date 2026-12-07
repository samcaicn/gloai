package com.yunke.helper.action;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic com.yunke.helper.action.WechatCurrentActivity a;
    public final synthetic String b;

    public synthetic d(com.yunke.helper.action.WechatCurrentActivity p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.action.WechatCurrentActivity.a(this.a, this.b);
        return;
    }
}
