package com.yunke.helper.ui.wxcontacts.viewmodel;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic com.yunke.entity.DataEntity a;
    public final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel b;

    public synthetic b(com.yunke.entity.DataEntity p1, com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel$getWeChatFriends$2.a(this.a, this.b);
        return;
    }
}
