package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$9 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment a;

    RefreshAddressBookRecyclerViewFragment$9(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p4)
    {
        if (com.yunke.helper.f0.a()) {
            if ((com.yunke.common.utils.b0.n()) || (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.t(this.a) != 2)) {
                String v4_2 = new java.util.ArrayList();
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment v0_0 = this.a;
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.A(v0_0, com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.r(v0_0).b());
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment v0_3 = com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.q(this.a).iterator();
                while (v0_3.hasNext()) {
                    String v1_4 = ((com.yunke.common.net.request.AddressBookEntity) v0_3.next());
                    if (v1_4.isFlag()) {
                        v4_2.add(v1_4.getId());
                    }
                }
                if (v4_2.size() <= 0) {
                    com.yunke.helper.util.f.a("请选择需要删除的号码");
                } else {
                    com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.H(this.a, v4_2);
                    return;
                }
            } else {
                new com.yunke.helper.s0(this.a.getActivity(), 1, 72).show();
                return;
            }
        }
        return;
    }
}
