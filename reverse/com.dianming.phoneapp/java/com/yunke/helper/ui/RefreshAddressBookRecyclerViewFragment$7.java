package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$7 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment a;

    RefreshAddressBookRecyclerViewFragment$7(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        androidx.recyclerview.widget.RecyclerView$Adapter v3_0 = this.a;
        com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.A(v3_0, com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.r(v3_0).b());
        if (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.p(this.a)) {
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.w(this.a).setChecked(0);
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.v(this.a).clearCheck();
            androidx.recyclerview.widget.RecyclerView$Adapter v3_7 = com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.q(this.a).iterator();
            while (v3_7.hasNext()) {
                ((com.yunke.common.net.request.AddressBookEntity) v3_7.next()).setFlag(0);
            }
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.z(this.a, 0);
        } else {
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.w(this.a).setChecked(1);
            androidx.recyclerview.widget.RecyclerView$Adapter v3_13 = com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.q(this.a).iterator();
            while (v3_13.hasNext()) {
                ((com.yunke.common.net.request.AddressBookEntity) v3_13.next()).setFlag(1);
            }
            com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.z(this.a, 1);
        }
        this.a.e.getAdapter().notifyDataSetChanged();
        return;
    }
}
