package com.yunke.helper.ui;
public abstract class AccurateRecoveFriendRecyclerAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    protected final android.content.Context a;
    private final java.util.ArrayList b;

    public AccurateRecoveFriendRecyclerAdapter(android.content.Context p1)
    {
        this.a = p1;
        this.b = new java.util.ArrayList();
        return;
    }

    public java.util.ArrayList a()
    {
        return this.b;
    }

    public void b(com.yunke.helper.card.RecoverFriendCard p2, int p3)
    {
        p2.f(((com.yunke.common.net.entity.RecoverFriendListEntity) this.b.get(p3)));
        return;
    }

    public com.yunke.helper.card.RecoverFriendCard c(android.view.ViewGroup p1, int p2)
    {
        return this.d(p1, p2);
    }

    protected abstract com.yunke.helper.card.RecoverFriendCard d(android.view.ViewGroup p0, int p1);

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
        this.b(((com.yunke.helper.card.RecoverFriendCard) p1), p2);
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.c(p1, p2);
    }
}
