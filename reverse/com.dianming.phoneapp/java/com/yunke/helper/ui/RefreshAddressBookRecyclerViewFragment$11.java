package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$11 implements android.content.DialogInterface$OnClickListener {
    final synthetic java.util.List a;
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment b;

    RefreshAddressBookRecyclerViewFragment$11(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1, java.util.List p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.content.DialogInterface p2, int p3)
    {
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.F(this.b, this.a);
        p2.dismiss();
        return;
    }
}
