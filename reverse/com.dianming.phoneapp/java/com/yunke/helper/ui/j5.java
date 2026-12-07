package com.yunke.helper.ui;
public final synthetic class j5 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.MyAddressBookFragemnt a;
    public final synthetic String b;

    public synthetic j5(com.yunke.helper.ui.MyAddressBookFragemnt p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.MyAddressBookFragemnt.Y(this.a, this.b);
        return;
    }
}
