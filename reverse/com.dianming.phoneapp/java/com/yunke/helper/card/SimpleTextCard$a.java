package com.yunke.helper.card;
 class SimpleTextCard$a extends com.yunke.net.a {
    final synthetic com.yunke.helper.card.SimpleTextCard a;

    SimpleTextCard$a(com.yunke.helper.card.SimpleTextCard p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        org.greenrobot.eventbus.EventBus.getDefault().post(p2.getData());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
