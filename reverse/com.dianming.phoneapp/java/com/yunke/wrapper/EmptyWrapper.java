package com.yunke.wrapper;
public class EmptyWrapper extends androidx.recyclerview.widget.RecyclerView$Adapter {
    public static final int d = 2147483646;
    private androidx.recyclerview.widget.RecyclerView$Adapter a;
    private android.view.View b;
    private int c;

    public EmptyWrapper(androidx.recyclerview.widget.RecyclerView$Adapter p1)
    {
        this.a = p1;
        return;
    }

    static bridge synthetic boolean a(com.yunke.wrapper.EmptyWrapper p0)
    {
        return p0.b();
    }

    private boolean b()
    {
        if (((this.b == null) && (this.c == 0)) || (this.a.getItemCount() != 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public int getItemCount()
    {
        if (!this.b()) {
            return this.a.getItemCount();
        } else {
            return 1;
        }
    }

    public int getItemViewType(int p2)
    {
        if (!this.b()) {
            return this.a.getItemViewType(p2);
        } else {
            return 2147483646;
        }
    }

    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView p3)
    {
        com.yunke.wrapper.b.a(this.a, p3, new com.yunke.wrapper.EmptyWrapper$a(this));
        return;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p2, int p3)
    {
        if (!this.b()) {
            this.a.onBindViewHolder(p2, p3);
            return;
        } else {
            return;
        }
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        if (!this.b()) {
            return this.a.onCreateViewHolder(p2, p3);
        } else {
            if (this.b == null) {
                return com.yunke.wrapper.ViewHolder.b(p2.getContext(), p2, this.c);
            } else {
                return com.yunke.wrapper.ViewHolder.a(p2.getContext(), this.b);
            }
        }
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        this.a.onViewAttachedToWindow(p2);
        if (this.b()) {
            com.yunke.wrapper.b.b(p2);
        }
        return;
    }

    public void setEmptyView(int p1)
    {
        this.c = p1;
        return;
    }

    public void setEmptyView(android.view.View p1)
    {
        this.b = p1;
        return;
    }
}
