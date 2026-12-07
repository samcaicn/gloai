package com.yunke.helper.ui;
public abstract class CustomeBaseRecyclerAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    protected final android.content.Context a;
    protected final java.util.ArrayList b;

    protected CustomeBaseRecyclerAdapter(android.content.Context p1)
    {
        this.a = p1;
        this.b = new java.util.ArrayList();
        return;
    }

    public void a(com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p3)
    {
        this.b.add(0, p3);
        return;
    }

    public void b(java.util.List p2)
    {
        this.b.addAll(p2);
        return;
    }

    public void c(com.yunke.helper.card.CustomeFiledCard p2, int p3)
    {
        p2.a(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) this.b.get(p3)));
        return;
    }

    public com.yunke.helper.card.CustomeFiledCard d(android.view.ViewGroup p1, int p2)
    {
        return this.e(p1, p2);
    }

    protected abstract com.yunke.helper.card.CustomeFiledCard e(android.view.ViewGroup p0, int p1);

    public void f(java.util.List p2)
    {
        this.b.clear();
        this.b.addAll(p2);
        return;
    }

    public int getItemCount()
    {
        return this.b.size();
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.c(((com.yunke.helper.card.CustomeFiledCard) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }
}
