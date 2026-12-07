package com.yunke.helper.ui.home.frag;
public final class HomeAddressFragment$bindLiveData$2$1 implements com.yunke.helper.ui.wxcontacts.dialog.AddressSyncTipsDialog$DialogCallBack {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;

    HomeAddressFragment$bindLiveData$2$1(com.yunke.helper.ui.home.frag.HomeAddressFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog v0_2 = new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog().s(com.yunke.helper.ui.home.frag.HomeAddressFragment.y(this.a).d());
        v0_2.u(new com.yunke.helper.ui.home.frag.HomeAddressFragment$bindLiveData$2$1$sync$1(this.a));
        v0_2.show(this.a.getChildFragmentManager(), "");
        return;
    }

    public void cancel()
    {
        com.yunke.helper.ui.home.frag.HomeAddressFragment.A(this.a, Boolean.FALSE);
        return;
    }
}
