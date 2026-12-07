package com.yunke.helper.ui;
public abstract class SaleProgressBaseRecyclerAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    protected final android.content.Context a;
    protected java.util.ArrayList b;
    protected java.util.ArrayList c;

    protected SaleProgressBaseRecyclerAdapter(android.content.Context p1)
    {
        this.a = p1;
        this.b = new java.util.ArrayList();
        this.c = new java.util.ArrayList();
        return;
    }

    public void a(com.yunke.common.net.entity.SaleProgressEntity p3)
    {
        this.b.add(0, p3);
        return;
    }

    public java.util.ArrayList b()
    {
        return this.c;
    }

    public void c(com.yunke.helper.card.SaleProgressCard p2, int p3)
    {
        p2.e(((com.yunke.common.net.entity.SaleProgressEntity) this.b.get(p3)));
        return;
    }

    public com.yunke.helper.card.SaleProgressCard d(android.view.ViewGroup p1, int p2)
    {
        return this.e(p1, p2);
    }

    protected abstract com.yunke.helper.card.SaleProgressCard e(android.view.ViewGroup p0, int p1);

    public void f(java.util.ArrayList p1)
    {
        this.b = p1;
        return;
    }

    public void g()
    {
        this.b = this.c;
        return;
    }

    public int getItemCount()
    {
        return this.b.size();
    }

    public void h(java.util.List p2)
    {
        this.b.clear();
        this.b.addAll(p2);
        this.c = this.b;
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.c(((com.yunke.helper.card.SaleProgressCard) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }
}
