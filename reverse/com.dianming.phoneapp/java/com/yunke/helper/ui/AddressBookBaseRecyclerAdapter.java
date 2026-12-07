package com.yunke.helper.ui;
public abstract class AddressBookBaseRecyclerAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    protected final android.content.Context a;
    protected final java.util.ArrayList b;

    public AddressBookBaseRecyclerAdapter(android.content.Context p1)
    {
        this.a = p1;
        this.b = new java.util.ArrayList();
        return;
    }

    public void a(java.util.List p2)
    {
        this.b.addAll(p2);
        return;
    }

    public java.util.ArrayList b()
    {
        return this.b;
    }

    public void c(com.yunke.helper.card.AddressBookCard p3, int p4)
    {
        p3.f(((com.yunke.common.net.request.AddressBookEntity) this.b.get(p4)), p4, this.b);
        return;
    }

    public com.yunke.helper.card.AddressBookCard d(android.view.ViewGroup p1, int p2)
    {
        return this.e(p1, p2);
    }

    protected abstract com.yunke.helper.card.AddressBookCard e(android.view.ViewGroup p0, int p1);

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
        this.c(((com.yunke.helper.card.AddressBookCard) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }
}
