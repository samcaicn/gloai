package com.yunke.wrapper;
public class LoadMoreWrapper extends androidx.recyclerview.widget.RecyclerView$Adapter {
    public static final int h = 2147483645;
    private android.widget.TextView a;
    private android.widget.LinearLayout b;
    private androidx.recyclerview.widget.RecyclerView$Adapter c;
    private com.yunke.wrapper.LoadMoreView d;
    private int e;
    private boolean f;
    private com.yunke.wrapper.LoadMoreWrapper$b g;

    public LoadMoreWrapper(androidx.recyclerview.widget.RecyclerView$Adapter p2, android.content.Context p3)
    {
        this.f = 1;
        this.c = p2;
        com.yunke.wrapper.LoadMoreView v2_2 = new com.yunke.wrapper.LoadMoreView(p3);
        this.d = v2_2;
        v2_2.setNeeded(this.f);
        return;
    }

    static bridge synthetic boolean a(com.yunke.wrapper.LoadMoreWrapper p0, int p1)
    {
        return p0.e(p1);
    }

    private boolean c()
    {
        if ((this.d == null) && (this.e == 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean d(int p3)
    {
        if (p3 != (this.c.getItemCount() - 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean e(int p2)
    {
        if ((!this.c()) || (p2 < this.c.getItemCount())) {
            return 0;
        } else {
            return 1;
        }
    }

    private void f()
    {
        this.d.e();
        return;
    }

    private void setFullSpan(androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams v2_2 = p2.itemView.getLayoutParams();
        if ((v2_2 != null) && ((v2_2 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams))) {
            ((androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams) v2_2).setFullSpan(1);
        }
        return;
    }

    public int b()
    {
        return this.c.getItemCount();
    }

    public void g(int p2)
    {
        if (p2 != 0) {
            this.notifyItemRangeInserted(this.c.getItemCount(), p2);
            return;
        } else {
            this.f();
            if (this.b() == 0) {
                this.j();
            }
            return;
        }
    }

    public int getItemCount()
    {
        return (this.c.getItemCount() + this.c());
    }

    public int getItemViewType(int p2)
    {
        if (!this.e(p2)) {
            return this.c.getItemViewType(p2);
        } else {
            return 2147483645;
        }
    }

    public void h()
    {
        this.c.notifyItemInserted(0);
        return;
    }

    public void i()
    {
        this.d.d();
        return;
    }

    public void j()
    {
        this.d.a();
        return;
    }

    public void k()
    {
        this.notifyDataSetChanged();
        return;
    }

    public void l(boolean p2)
    {
        this.f = p2;
        this.d.setNeeded(p2);
        return;
    }

    public com.yunke.wrapper.LoadMoreWrapper m(com.yunke.wrapper.LoadMoreWrapper$b p1)
    {
        if (p1 != null) {
            this.g = p1;
        }
        return this;
    }

    public void onAttachedToRecyclerView(androidx.recyclerview.widget.RecyclerView p3)
    {
        com.yunke.wrapper.b.a(this.c, p3, new com.yunke.wrapper.LoadMoreWrapper$a(this));
        return;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p2, int p3)
    {
        if (!this.e(p3)) {
            this.c.onBindViewHolder(p2, p3);
            return;
        } else {
            if (this.d != null) {
                if (this.c.getItemCount() != 0) {
                    this.d.setVisibility(0);
                } else {
                    this.d.setVisibility(4);
                    return;
                }
            }
            if (this.g != null) {
                com.yunke.wrapper.LoadMoreWrapper$b v2_4 = this.d;
                if (v2_4 != null) {
                    v2_4.c();
                }
                this.g.a();
            }
            return;
        }
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p2, int p3)
    {
        if (p3 != 2147483645) {
            return this.c.onCreateViewHolder(p2, p3);
        } else {
            if (this.d == null) {
                return com.yunke.wrapper.ViewHolder.b(p2.getContext(), p2, this.e);
            } else {
                return com.yunke.wrapper.ViewHolder.a(p2.getContext(), this.d);
            }
        }
    }

    public void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder p2)
    {
        this.c.onViewAttachedToWindow(p2);
        if (this.e(p2.getLayoutPosition())) {
            this.setFullSpan(p2);
        }
        return;
    }
}
