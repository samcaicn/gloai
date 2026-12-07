package com.yunke.helper.ui;
public class MyAddressBookEndAddFragemnt extends com.yunke.helper.ui.RefreshAddressBookRecyclerViewFragment {

    public MyAddressBookEndAddFragemnt()
    {
        return;
    }

    protected com.yunke.helper.card.AddressBookCard I(android.view.ViewGroup p1, int p2, android.app.Activity p3)
    {
        return new com.yunke.helper.card.AddressBookCard(p1, p3);
    }

    protected void S(int p4, int p5, com.yunke.net.a p6)
    {
        com.yunke.common.net.d.with().L0(new com.yunke.common.net.request.MyAddressBookListBody().setIsAdd("2").setPageNum(p4).setPageSize(p5)).enqueue(p6);
        return;
    }

    protected void V(boolean p1)
    {
        return;
    }

    public android.view.View o()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        return super.o();
    }

    public void onDestroy()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDestroy();
        return;
    }

    public void onVoiceCreated(com.yunke.helper.event.UpdateAddressBookEvent p1)
    {
        this.R();
        return;
    }
}
