package com.yunke.helper.ui;
 class RefreshAddressBookRecyclerViewFragment$8$1 extends com.yunke.net.a {
    final synthetic java.util.concurrent.LinkedBlockingQueue a;
    final synthetic java.util.Map b;
    final synthetic com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$8 c;

    RefreshAddressBookRecyclerViewFragment$8$1(com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment$8 p1, java.util.concurrent.LinkedBlockingQueue p2, java.util.Map p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p6)
    {
        int v6_1 = p6.getData();
        String v0_0 = 0;
        if (v6_1 != 0) {
            int v6_16 = v6_1.iterator();
            while (v6_16.hasNext()) {
                boolean v1_2 = ((com.yunke.common.net.entity.FriendSetMessageEntity) v6_16.next());
                if (!"1".equals(v1_2.getType())) {
                    if ("2".equals(v1_2.getType())) {
                        boolean v1_3 = v1_2.getContent();
                        if (!"不限性别".equals(v1_3)) {
                            if (!"只加男用户".equals(v1_3)) {
                                if ("只加女用户".equals(v1_3)) {
                                    v0_0 = "2";
                                }
                            } else {
                                v0_0 = "1";
                            }
                        } else {
                            v0_0 = "0";
                        }
                    }
                } else {
                    com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.D(this.c.a, v1_2.getContent());
                }
            }
        }
        if ((com.yunke.helper.task.m4.M4(this.c.a.getActivity(), this.a, this.b, com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.u(this.c.a), v0_0)) && (this.c.a.getActivity() != null)) {
            if ((!com.yunke.common.utils.b0.n()) && (com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment.t(this.c.a) == 1)) {
                com.yunke.helper.task.data.b0.b(72, 10);
            }
            this.c.a.getActivity().finish();
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
