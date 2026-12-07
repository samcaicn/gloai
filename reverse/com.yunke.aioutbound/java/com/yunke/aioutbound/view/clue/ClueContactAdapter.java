package com.yunke.aioutbound.view.clue;
public final class ClueContactAdapter extends com.yunke.module_base.view.adapter.BaseAdapter implements i24 {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final kotlin.jvm.functions.Function1 b;
    public final kotlin.jvm.functions.Function0 c;
    public final kotlin.jvm.functions.Function0 d;
    public boolean e;
    public boolean f;
    public final java.util.LinkedHashSet g;

    public ClueContactAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.g = new java.util.LinkedHashSet();
        return;
    }

    public synthetic ClueContactAdapter(com.yunke.lib_common.listener.OnItemClickListener p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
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

    public final int getItemCount()
    {
        return (this.getMList().size() + this.e);
    }

    public final int getItemViewType(int p2)
    {
        if ((!this.e) || (p2 != this.getMList().size())) {
            return 0;
        } else {
            return 1;
        }
    }

    public final bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder) p1), p2);
        return;
    }

    public final void onBindViewHolder(com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p2, int p3)
    {
        p2.getClass();
        if ((!this.e) || (p3 != this.getMList().size())) {
            super.onBindViewHolder(p2, p3);
            return;
        } else {
            p2.itemView.setOnClickListener(new i(this, 16));
            return;
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        if (p4 != 1) {
            com.yunke.aioutbound.databinding.ItemClueContactBinding v0_2 = com.yunke.aioutbound.databinding.ItemClueContactBinding.inflate(this.getLayoutInflater(p3), p3, 0);
            v0_2.getClass();
            return new com.yunke.aioutbound.view.clue.ClueContactAdapter$ViewHolder(p3, v0_2, this.a, this);
        } else {
            com.yunke.aioutbound.view.clue.ClueContactAdapter$LoadMoreViewHolder v2_1 = new com.yunke.aioutbound.view.clue.ClueContactAdapter$LoadMoreViewHolder;
            com.yunke.aioutbound.databinding.ItemSkbLoadMoreBinding v3_1 = com.yunke.aioutbound.databinding.ItemSkbLoadMoreBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
            v3_1.getClass();
            v2_1(v3_1);
            return v2_1;
        }
    }
}
