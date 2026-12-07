package com.yunke.helper.card;
 class AccurateGuestCard$a implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.net.entity.GuestEntity a;
    final synthetic com.yunke.helper.card.AccurateGuestCard b;

    AccurateGuestCard$a(com.yunke.helper.card.AccurateGuestCard p1, com.yunke.common.net.entity.GuestEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        org.greenrobot.eventbus.EventBus v2_0 = this.a;
        v2_0.setSelected((v2_0.isSelected() ^ 1));
        this.a.isSelected();
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.ChooseChecxEvent());
        return;
    }
}
