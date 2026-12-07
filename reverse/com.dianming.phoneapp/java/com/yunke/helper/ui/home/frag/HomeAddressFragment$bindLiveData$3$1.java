package com.yunke.helper.ui.home.frag;
public final class HomeAddressFragment$bindLiveData$3$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$DialogCallBack {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;
    final synthetic int b;

    HomeAddressFragment$bindLiveData$3$1(com.yunke.helper.ui.home.frag.HomeAddressFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        if (!com.yunke.helper.utils.k.f()) {
            int v1_1;
            androidx.fragment.app.FragmentActivity v0_2 = this.a.requireActivity();
            if (this.b != 0) {
                v1_1 = 0;
            } else {
                v1_1 = 1;
            }
            int v2_3;
            if (com.yunke.helper.ui.home.frag.HomeAddressFragment.x(this.a).size() <= 0) {
                v2_3 = 0;
            } else {
                v2_3 = com.yunke.helper.ui.home.frag.HomeAddressFragment.x(this.a);
            }
            com.yunke.helper.task.m4.h4(v0_2, v1_1, v2_3);
        }
        return;
    }
}
