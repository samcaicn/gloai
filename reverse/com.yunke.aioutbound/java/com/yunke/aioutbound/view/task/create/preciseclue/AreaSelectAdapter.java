package com.yunke.aioutbound.view.task.create.preciseclue;
public final class AreaSelectAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final boolean a;
    public int b;

    public AreaSelectAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public AreaSelectAdapter(boolean p1)
    {
        this.a = p1;
        this.b = -1;
        return;
    }

    public synthetic AreaSelectAdapter(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public final void f(int p3)
    {
        int v0_0 = this.b;
        this.b = p3;
        if (v0_0 != p3) {
            if ((v0_0 >= 0) && (v0_0 < this.getItemCount())) {
                this.notifyItemChanged(v0_0);
            }
            if ((p3 >= 0) && (p3 < this.getItemCount())) {
                this.notifyItemChanged(p3);
            }
        }
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemAreaSelectBinding v3_1 = com.yunke.aioutbound.databinding.ItemAreaSelectBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v3_1.getClass();
        return new com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter$ViewHolder(this, v3_1);
    }
}
