package com.yunke.home.ui.pasterbank.add.local;
public final class LocalPasterAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;
    public final j4.p e;

    public LocalPasterAdapter()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public LocalPasterAdapter(j4.l p3, j4.l p4, j4.l p5, j4.p p6)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        return;
    }

    public synthetic LocalPasterAdapter(j4.l p2, j4.l p3, j4.l p4, j4.p p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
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

    public static final void A(com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(int p0, com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 > 0) {
            int v2_1 = (p0 - 1);
            p1.F(p0, v2_1);
            p1.notifyItemChanged(p0);
            p1.notifyItemChanged(v2_1);
        }
        return;
    }

    public static final void C(com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.invoke(Integer.valueOf(p1));
        return;
    }

    public static final void D(int p0, com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 <= p1.getItemCount()) {
            int v2_2 = (p0 + 1);
            p1.F(p0, v2_2);
            p1.notifyItemChanged(p0);
            p1.notifyItemChanged(v2_2);
        }
        return;
    }

    public static final void E(com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    private final void move(int p2, int p3)
    {
        if ((p2 >= 0) && ((p2 < this.getItemCount()) && ((p3 >= 0) && (p3 < this.getItemCount())))) {
            this.m(p2, p3);
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter.C(p0, p1, p2);
        return;
    }

    public static synthetic void v(int p0, com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter.D(p0, p1, p2);
        return;
    }

    public static synthetic void w(int p0, com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter.B(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void y(com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterAdapter.E(p0, p1, p2);
        return;
    }

    public final void F(int p4, int p5)
    {
        if ((p4 != p5) && ((p4 < this.f()) && (p5 < this.f()))) {
            int v0_4 = this.getItem(p4);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
            int v0_1 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v0_4).getOrder();
            com.yunke.home.model.db.table.PasterMaterialEntity v1_0 = this.getItem(p4);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            com.yunke.home.model.db.table.PasterMaterialEntity v1_1 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v1_0);
            int v2_0 = this.getItem(p5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            v1_1.setOrder(((com.yunke.home.model.db.table.PasterMaterialEntity) v2_0).getOrder());
            com.yunke.home.model.db.table.PasterMaterialEntity v1_2 = this.getItem(p5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            ((com.yunke.home.model.db.table.PasterMaterialEntity) v1_2).setOrder(v0_1);
            this.move(p4, p5);
            j4.p v3_1 = this.e;
            if (v3_1 != null) {
                v3_1.invoke(Integer.valueOf(p4), Integer.valueOf(p5));
            }
        }
        return;
    }

    public com.yunke.home.databinding.ItemPasterBinding G(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemPasterBinding v0_1 = com.yunke.home.databinding.ItemPasterBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.z(p1, ((com.yunke.home.model.db.table.PasterMaterialEntity) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.G(p1, p2);
    }

    public void z(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.home.model.db.table.PasterMaterialEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.home.ui.pasterbank.add.local.s v0_4 = p6.getAbsoluteAdapterPosition();
        com.yunke.home.ui.pasterbank.add.local.r v1_12 = ((com.yunke.home.databinding.ItemPasterBinding) p6.a());
        v1_12.tvName.setText(p7.getPasterName());
        v1_12.getRoot().setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.o(this, p6));
        if (this.e != null) {
            int v3_0;
            androidx.appcompat.widget.AppCompatImageView v7_9 = ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).ivShowChange;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "ivShowChange");
            x.c.r(v7_9);
            androidx.appcompat.widget.AppCompatImageView v7_10 = p6.a();
            com.yunke.home.ui.pasterbank.add.local.r v1_5 = 8;
            int v2_0 = 0;
            if (v0_4 != null) {
                v3_0 = 0;
            } else {
                v3_0 = 8;
            }
            int v4_2;
            ((com.yunke.home.databinding.ItemPasterBinding) v7_10).ivUp.setVisibility(v3_0);
            if ((v0_4 != null) && (v0_4 != (this.getItemCount() - 1))) {
                v4_2 = 0;
            } else {
                v4_2 = 8;
            }
            ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).vLine.setVisibility(v4_2);
            if ((v0_4 != null) && (v0_4 != (this.getItemCount() - 1))) {
                v1_5 = 0;
            }
            ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).vLine02.setVisibility(v1_5);
            androidx.appcompat.widget.AppCompatImageView v7_21 = ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).ivDown;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_21, "ivDown");
            if (v0_4 != (this.getItemCount() - 1)) {
                v2_0 = 1;
            }
            x.c.s(v7_21, v2_0);
            ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).ivUp.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.p(v0_4, this));
            if (this.d != null) {
                androidx.appcompat.widget.AppCompatImageView v7_28 = ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).ivRename;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_28, "ivRename");
                x.c.r(v7_28);
                ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).ivRename.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.q(this, v0_4));
            }
            ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).ivDown.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.r(v0_4, this));
            ((com.yunke.home.databinding.ItemPasterBinding) p6.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.s(this, p6));
        }
        return;
    }
}
