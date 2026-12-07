package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$3 extends com.yunke.helper.ui.AddressBookBaseRecyclerAdapter {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment c;

    RefreshAddressBookRecyclerViewFragment$3(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1, android.content.Context p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    protected com.yunke.helper.card.AddressBookCard e(android.view.ViewGroup p3, int p4)
    {
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment v0 = this.c;
        return v0.I(p3, p4, v0.getActivity());
    }
}
