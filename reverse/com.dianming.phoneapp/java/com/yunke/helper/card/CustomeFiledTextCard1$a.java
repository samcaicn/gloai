package com.yunke.helper.card;
 class CustomeFiledTextCard1$a extends com.yunke.view.BaseRecyclerAdapter {
    final synthetic com.yunke.helper.card.CustomeFiledTextCard1 c;

    CustomeFiledTextCard1$a(com.yunke.helper.card.CustomeFiledTextCard1 p1, android.content.Context p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    protected bridge synthetic com.yunke.view.YunkeCard e(android.view.ViewGroup p1, int p2)
    {
        return this.h(p1, p2);
    }

    public void g(com.yunke.helper.card.SimpleTextCard p1, int p2)
    {
        return;
    }

    protected com.yunke.helper.card.SimpleTextCard h(android.view.ViewGroup p2, int p3)
    {
        return new com.yunke.helper.card.SimpleTextCard(p2, com.yunke.common.utils.a.d());
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.g(((com.yunke.helper.card.SimpleTextCard) p1), p2);
        return;
    }
}
