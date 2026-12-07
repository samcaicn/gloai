package com.yunke.helper.card;
 class CustomeFiledTextCard1$c extends com.yunke.net.a {
    final synthetic com.yunke.helper.card.CustomeFiledTextCard1 a;

    CustomeFiledTextCard1$c(com.yunke.helper.card.CustomeFiledTextCard1 p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        com.yunke.helper.card.CustomeFiledTextCard1.f(this.a).f(p2.getData());
        com.yunke.helper.card.CustomeFiledTextCard1.f(this.a).notifyDataSetChanged();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
