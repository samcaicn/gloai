package com.yunke.aioutbound.view.clue;
public final class ClueFollowContactAdapter extends com.yunke.module_base.view.adapter.BaseAdapter implements i24 {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final kotlin.jvm.functions.Function1 b;
    public final kotlin.jvm.functions.Function0 c;
    public boolean d;
    public kotlin.jvm.functions.Function0 e;
    public boolean f;
    public final java.util.LinkedHashSet g;

    public ClueFollowContactAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.g = new java.util.LinkedHashSet();
        return;
    }

    public synthetic ClueFollowContactAdapter(com.yunke.lib_common.listener.OnItemClickListener p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public final java.util.LinkedHashSet a()
    {
        return this.g;
    }

    public final java.util.List a()
    {
        return kotlin.collections.CollectionsKt.toList(this.g);
    }

    public final void addData(java.util.List p4)
    {
        p4.getClass();
        int v0_1 = this.getMList().size();
        this.getMList().addAll(((java.util.Collection) p4));
        if (v0_1 <= 0) {
            this.notifyDataSetChanged();
            return;
        } else {
            this.notifyItemRangeInserted(v0_1, p4.size());
            return;
        }
    }

    public final boolean b()
    {
        return this.f;
    }

    public final boolean c()
    {
        java.util.LinkedHashSet v0_0 = this.f;
        this.f = (v0_0 ^ 1);
        if (v0_0 != null) {
            this.g.clear();
        }
        this.notifyDataSetChanged();
        return this.f;
    }

    public final void f()
    {
        this.g.clear();
        this.notifyDataSetChanged();
        kotlin.jvm.functions.Function1 v1_1 = this.b;
        if (v1_1 != null) {
            v1_1.invoke(Integer.valueOf(0));
        }
        return;
    }

    public final java.util.List g()
    {
        java.util.Iterator v0_1 = ((Iterable) this.getMList());
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            Object v2_0 = v0_2.next();
            if (this.g.contains(((com.yunke.module_api.bean.ClueFollowItem) v2_0).getId())) {
                v1_1.add(v2_0);
            }
        }
        return v1_1;
    }

    public final int getItemCount()
    {
        return (this.getMList().size() + this.d);
    }

    public final int getItemViewType(int p2)
    {
        if ((!this.d) || (p2 != this.getMList().size())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void h()
    {
        if (!this.getMList().isEmpty()) {
            Integer v0_4 = this.g;
            v0_4.clear();
            java.util.Iterator v1_2 = ((Iterable) this.getMList());
            java.util.ArrayList v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_2));
            java.util.Iterator v1_0 = v1_2.iterator();
            while (v1_0.hasNext()) {
                v2_1.add(((com.yunke.module_api.bean.ClueFollowItem) v1_0.next()).getId());
            }
            v0_4.addAll(v2_1);
            this.notifyDataSetChanged();
            kotlin.jvm.functions.Function1 v4_1 = this.b;
            if (v4_1 != null) {
                v4_1.invoke(Integer.valueOf(v0_4.size()));
            }
        }
        return;
    }

    public final void i(boolean p2)
    {
        if (this.d != p2) {
            this.d = p2;
            if (p2 == 0) {
                this.notifyItemRemoved(this.getMList().size());
            } else {
                this.notifyItemInserted(this.getMList().size());
                return;
            }
        }
        return;
    }

    public final bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder) p1), p2);
        return;
    }

    public final void onBindViewHolder(com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p2, int p3)
    {
        p2.getClass();
        if ((!this.d) || (p3 != this.getMList().size())) {
            super.onBindViewHolder(p2, p3);
            return;
        } else {
            p2.itemView.setOnClickListener(new i(this, 19));
            return;
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        if (p4 != 1) {
            com.yunke.aioutbound.databinding.ItemClueFollowContactBinding v0_2 = com.yunke.aioutbound.databinding.ItemClueFollowContactBinding.inflate(this.getLayoutInflater(p3), p3, 0);
            v0_2.getClass();
            return new com.yunke.aioutbound.view.clue.ClueFollowContactAdapter$ViewHolder(p3, v0_2, this.a, this);
        } else {
            com.yunke.aioutbound.view.clue.ClueFollowContactAdapter$LoadMoreViewHolder v2_1 = new com.yunke.aioutbound.view.clue.ClueFollowContactAdapter$LoadMoreViewHolder;
            com.yunke.aioutbound.databinding.ItemSkbLoadMoreBinding v3_1 = com.yunke.aioutbound.databinding.ItemSkbLoadMoreBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
            v3_1.getClass();
            v2_1(v3_1);
            return v2_1;
        }
    }
}
