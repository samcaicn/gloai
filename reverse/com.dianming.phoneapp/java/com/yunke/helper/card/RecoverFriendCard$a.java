package com.yunke.helper.card;
 class RecoverFriendCard$a implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.net.entity.RecoverFriendListEntity a;
    final synthetic com.yunke.helper.card.RecoverFriendCard b;

    RecoverFriendCard$a(com.yunke.helper.card.RecoverFriendCard p1, com.yunke.common.net.entity.RecoverFriendListEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p3)
    {
        org.greenrobot.eventbus.EventBus v3_0 = this.a;
        v3_0.setSelect((v3_0.isSelect() ^ 1));
        com.yunke.helper.card.RecoverFriendCard.e(this.b).setChecked(this.a.isSelect());
        org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.RecoverTitleTextEvent(this.a.isSelect()));
        return;
    }
}
