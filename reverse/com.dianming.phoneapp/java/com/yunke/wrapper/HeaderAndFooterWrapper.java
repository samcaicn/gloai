package com.yunke.wrapper;
public class HeaderAndFooterWrapper extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private static final int d = 100000;
    private static final int e = 200000;
    private androidx.collection.SparseArrayCompat a;
    private androidx.collection.SparseArrayCompat b;
    private androidx.recyclerview.widget.RecyclerView$Adapter c;

    public HeaderAndFooterWrapper(androidx.recyclerview.widget.RecyclerView$Adapter p2)
    {
        this.a = new androidx.collection.SparseArrayCompat();
        this.b = new androidx.collection.SparseArrayCompat();
        this.c = p2;
        return;
    }

    static bridge synthetic androidx.collection.SparseArrayCompat a(com.yunke.wrapper.HeaderAndFooterWrapper p0)
    {
        return p0.b;
    }

    static bridge synthetic androidx.collection.SparseArrayCompat b(com.yunke.wrapper.HeaderAndFooterWrapper p0)
    {
        return p0.a;
    }

    private int g()
    {
        return this.c.getItemCount();
    }

    private boolean h(int p3)
    {
        if (p3 < (this.f() + this.g())) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean i(int p2)
    {
        if (p2 >= this.f()) {
            return 0;
        } else {
            return 1;
        }
    }

    public void c(android.view.View p4)
    {
        androidx.collection.SparseArrayCompat v0 = this.b;
        v0.put((v0.size() + 200000), p4);
        return;
    }

    public void d(android.view.View p4)
    {
        androidx.collection.SparseArrayCompat v0 = this.a;
        v0.put((v0.size() + 100000), p4);
        return;
    }

    public int e()
    {
        return this.b.size();
    }

    public int f()
    {
        return this.a.size();
    }

    public int getItemCount()
    {
        return ((this.f() + this.e()) + this.g());
    }

    public int getItemViewType(int p3)
    {
        if (!this.i(p3)) {
            if (!this.h(p3)) {
                return this.c.getItemViewType((p3 - this.f()));
            } else {
                return this.b.keyAt(((p3 - this.f()) - this.g()));
            }
        } else {
            return this.a.keyAt(p3);
        }
    }

    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView p3)
    {
        com.yunke.wrapper.b.a(this.c, p3, new com.yunke.wrapper.HeaderAndFooterWrapper$a(this));
        return;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p3, int p4)
    {
        if ((!this.i(p4)) && (!this.h(p4))) {
            this.c.onBindViewHolder(p3, (p4 - this.f()));
            return;
        } else {
            return;
        }
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        if (this.a.get(p3) == null) {
            if (this.b.get(p3) == null) {
                return this.c.onCreateViewHolder(p2, p3);
            } else {
                return com.yunke.wrapper.ViewHolder.a(p2.getContext(), ((android.view.View) this.b.get(p3)));
            }
        } else {
            return com.yunke.wrapper.ViewHolder.a(p2.getContext(), ((android.view.View) this.a.get(p3)));
        }
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p3)
    {
        this.c.onViewAttachedToWindow(p3);
        boolean v0_1 = p3.getLayoutPosition();
        if ((!this.i(v0_1)) && (!this.h(v0_1))) {
            return;
        } else {
            com.yunke.wrapper.b.b(p3);
            return;
        }
    }
}
