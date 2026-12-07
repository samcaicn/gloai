package com.yunke.material;
public abstract class MaterialGroupDetailsAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    protected final android.content.Context a;
    private final java.util.ArrayList b;

    protected MaterialGroupDetailsAdapter(android.content.Context p1)
    {
        this.a = p1;
        this.b = new java.util.ArrayList();
        return;
    }

    public java.util.ArrayList a()
    {
        return this.b;
    }

    public void b(com.yunke.material.card.MaterialGroupDetailsCard p3, int p4)
    {
        p3.e(((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) this.b.get(p4)), p4, this.b);
        return;
    }

    public com.yunke.material.card.MaterialGroupDetailsCard c(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }

    protected abstract com.yunke.material.card.MaterialGroupDetailsCard d(android.view.ViewGroup p0, int p1);

    public void e(java.util.List p2)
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
        this.b(((com.yunke.material.card.MaterialGroupDetailsCard) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.c(p1, p2);
    }
}
