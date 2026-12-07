package com.yunke.home.ui.pasterbank.add.local.layer;
public final class LayerListAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public int c;

    public LayerListAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onLayerAction");
        super(0, 1, 0);
        super.b = p3;
        super.c = -1;
        return;
    }

    public static final void A(com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.android.lib.base.utils.l v2_2 = p2.getBindingAdapterPosition();
        boolean v0_4 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p3.getItem(v2_2));
        if ((v0_4) && (v0_4.g())) {
            if (v0_4.a()) {
                p3.J(v2_2);
                p3.b.invoke(new com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$d(v2_2));
                return;
            } else {
                j4.l v3_2 = p4.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v3_2, "摄像头图层无法选中");
                return;
            }
        } else {
            return;
        }
    }

    public static final void B(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v1_1 = p1.getBindingAdapterPosition();
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$e v3_5 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p2.getItem(v1_1));
        if (v3_5 != null) {
            v3_5.j((v3_5.g() ^ 1));
            p2.notifyItemChanged(v1_1);
            p2.b.invoke(new com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$e(v1_1));
            return;
        } else {
            return;
        }
    }

    public static final void C(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$item");
        int v0_1 = p0.getBindingAdapterPosition();
        p1.G(p2.c(), v0_1, (v0_1 + 1));
        return;
    }

    public static final void D(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$item");
        int v0_1 = p0.getBindingAdapterPosition();
        p1.G(p2.c(), v0_1, (v0_1 - 1));
        return;
    }

    public static final void E(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.b.invoke(new com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$a(p0.getBindingAdapterPosition()));
        return;
    }

    private final void move(int p2, int p3)
    {
        if ((p2 >= 0) && ((p2 < this.getItemCount()) && ((p3 >= 0) && (p3 < this.getItemCount())))) {
            this.m(p2, p3);
        }
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p2, android.view.View p3)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter.D(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter.E(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter.B(p0, p1, p2);
        return;
    }

    public static synthetic void y(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter p1, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p2, android.view.View p3)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter.C(p0, p1, p2, p3);
        return;
    }

    public final int F()
    {
        return this.c;
    }

    public final void G(String p4, int p5, int p6)
    {
        if ((p5 != p6) && ((p5 < this.f()) && (p6 < this.f()))) {
            int v0_4 = this.getItem(p5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
            int v0_1 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v0_4).f();
            com.yunke.home.ui.pasterbank.add.local.layer.LayerItem v1_0 = this.getItem(p5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            com.yunke.home.ui.pasterbank.add.local.layer.LayerItem v1_1 = ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v1_0);
            int v2_0 = this.getItem(p6);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            v1_1.i(((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v2_0).f());
            com.yunke.home.ui.pasterbank.add.local.layer.LayerItem v1_2 = this.getItem(p6);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) v1_2).i(v0_1);
            this.move(p5, p6);
            this.notifyItemChanged(p5);
            this.notifyItemChanged(p6);
            if (p5 <= p6) {
                this.b.invoke(new com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$c(p4));
            } else {
                this.b.invoke(new com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$b(p4));
                return;
            }
        }
        return;
    }

    public com.yunke.home.databinding.ItemPasterLayerBinding H(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemPasterLayerBinding v0_1 = com.yunke.home.databinding.ItemPasterLayerBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final void I(int p1)
    {
        this.c = p1;
        return;
    }

    public final void J(int p4)
    {
        int v0_1;
        int v0_0 = this.c;
        if ((v0_0 < 0) || (v0_0 >= this.getItemCount())) {
            v0_1 = -1;
        } else {
            v0_1 = this.c;
        }
        this.I(p4);
        if (v0_1 != -1) {
            this.notifyItemChanged(v0_1);
        }
        if (p4 != -1) {
            this.notifyItemChanged(p4);
        }
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.z(p1, ((com.yunke.home.ui.pasterbank.add.local.layer.LayerItem) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.H(p1, p2);
    }

    public void z(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.ui.pasterbank.add.local.layer.LayerItem p9, int p10)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        com.yunke.home.databinding.ItemPasterLayerBinding v0_3 = ((com.yunke.home.databinding.ItemPasterLayerBinding) p8.a());
        v0_3.tvLayerName.setText(p9.e());
        int v3 = 1065353216;
        if (p10 != this.c) {
            v2_1 = 1058642330;
        } else {
            v2_1 = 1065353216;
        }
        int v2_3;
        v0_3.tvLayerName.setAlpha(v2_1);
        if (!p9.g()) {
            v2_3 = com.yunke.home.R$drawable.icon_eye_close;
        } else {
            v2_3 = com.yunke.home.R$drawable.icon_eye_open;
        }
        com.yunke.home.ui.pasterbank.add.local.layer.n v1_4;
        v0_3.ivVisibility.setImageResource(v2_3);
        int v4_0 = 0;
        if (p10 != (this.getItemCount() - 1)) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        if (p10 == null) {
            v4_0 = 1;
        }
        int v6_0;
        if (v1_4 == null) {
            v6_0 = 1065353216;
        } else {
            v6_0 = 1050253722;
        }
        int v6_1;
        v0_3.ivMoveUp.setAlpha(v6_0);
        if (v4_0 == 0) {
            v6_1 = 1065353216;
        } else {
            v6_1 = 1050253722;
        }
        v0_3.ivMoveDown.setAlpha(v6_1);
        v0_3.ivMoveDown.setEnabled((v4_0 ^ 1));
        v0_3.ivMoveUp.setEnabled((v1_4 ^ 1));
        v0_3.ivDelete.setEnabled(p9.a());
        if (!p9.a()) {
            v3 = 1050253722;
        }
        v0_3.ivDelete.setAlpha(v3);
        v0_3.getRoot().setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.k(p8, this));
        v0_3.ivVisibility.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.l(p8, this));
        v0_3.ivMoveUp.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.m(p8, this, p9));
        v0_3.ivMoveDown.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.n(p8, this, p9));
        v0_3.ivDelete.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.o(p8, this));
        return;
    }
}
