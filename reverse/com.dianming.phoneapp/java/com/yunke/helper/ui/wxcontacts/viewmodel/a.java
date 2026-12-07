package com.yunke.helper.ui.wxcontacts.viewmodel;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic java.util.HashMap a;
    public final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel b;

    public synthetic a(java.util.HashMap p1, com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel.a(this.a, this.b);
        return;
    }
}
