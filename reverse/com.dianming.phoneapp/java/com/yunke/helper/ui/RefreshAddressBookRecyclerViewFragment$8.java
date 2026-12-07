package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$8 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment a;

    RefreshAddressBookRecyclerViewFragment$8(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p5)
    {
        if (com.yunke.helper.f0.a()) {
            if ((com.yunke.common.utils.b0.n()) || (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.t(this.a) == 1)) {
                String v5_2 = new java.util.concurrent.LinkedBlockingQueue();
                androidx.fragment.app.FragmentActivity v0_1 = new java.util.HashMap();
                retrofit2.Call v1_0 = this.a;
                com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.A(v1_0, com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.r(v1_0).b());
                retrofit2.Call v1_3 = com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.q(this.a).iterator();
                while (v1_3.hasNext()) {
                    com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$8$1 v2_9 = ((com.yunke.common.net.request.AddressBookEntity) v1_3.next());
                    if (v2_9.isFlag()) {
                        v2_9.getPhone();
                        v5_2.add(v2_9.getPhone());
                        v0_1.put(v2_9.getPhone(), v2_9.getId());
                    }
                }
                if (v5_2.size() <= 0) {
                    com.yunke.helper.util.f.a("请选择需要添加的号码");
                } else {
                    com.yunke.common.net.d.with().T0(new com.yunke.common.net.request.GetFriendSetBody().setSelected("2")).enqueue(new com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$8$1(this, v5_2, v0_1));
                    return;
                }
            } else {
                if (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.t(this.a) != 2) {
                    if (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.t(this.a) == 0) {
                        new com.yunke.helper.r0(this.a.getActivity()).show();
                        return;
                    }
                } else {
                    new com.yunke.helper.s0(this.a.getActivity(), 1, 72).show();
                    return;
                }
            }
        }
        return;
    }
}
