package com.yunke.home.ui.pasterbank.add.local.new;
public final class LocalPasterNewAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;
    public final j4.p e;

    public LocalPasterNewAdapter()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public LocalPasterNewAdapter(j4.l p3, j4.l p4, j4.l p5, j4.p p6)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        return;
    }

    public synthetic LocalPasterNewAdapter(j4.l p2, j4.l p3, j4.l p4, j4.p p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static final void A(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter.z(p0, p1, p2);
        return;
    }

    public static final void y(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void z(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterNewAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.invoke(Integer.valueOf(p1));
        return;
    }

    public com.yunke.home.databinding.ItemPasterBinding B(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemPasterBinding v0_1 = com.yunke.home.databinding.ItemPasterBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.x(p1, ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.B(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p5, com.yunke.home.model.db.table.PasterLayerConfigEntity p6)
    {
        com.yunke.home.ui.pasterbank.add.local.new.c v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        com.yunke.home.ui.pasterbank.add.local.new.d v0_4 = p5.getAbsoluteAdapterPosition();
        com.yunke.home.ui.pasterbank.add.local.new.c v1_9 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a());
        v1_9.tvName.setText(p6.getPasterName());
        v1_9.getRoot().setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.new.b(this, p5));
        com.yunke.home.ui.pasterbank.add.local.new.c v1_1 = p6.getRatioType();
        if (v1_1 == null) {
            v1_2 = "原始比例";
        } else {
            if (v1_1 == 1) {
                v1_2 = "横屏4:3";
            } else {
                if (v1_1 == 2) {
                    v1_2 = "横屏16:9";
                } else {
                    v1_2 = "未知比例";
                }
            }
        }
        androidx.appcompat.widget.AppCompatTextView v3_4 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).tvPasterInfo;
        androidx.appcompat.widget.AppCompatImageView v6_2 = (p6.getLayerCount() - 1);
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append(v6_2);
        v2_4.append("个图层• ");
        v2_4.append(v1_2);
        v3_4.setText(v2_4.toString());
        androidx.appcompat.widget.AppCompatImageView v6_7 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).ivDown;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "ivDown");
        x.c.e(v6_7);
        androidx.appcompat.widget.AppCompatImageView v6_10 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).ivUp;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_10, "ivUp");
        x.c.e(v6_10);
        androidx.appcompat.widget.AppCompatImageView v6_13 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).vLine;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_13, "vLine");
        x.c.e(v6_13);
        androidx.appcompat.widget.AppCompatImageView v6_16 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).vLine02;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_16, "vLine02");
        x.c.e(v6_16);
        androidx.appcompat.widget.AppCompatImageView v6_19 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).ivShowChange;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_19, "ivShowChange");
        x.c.r(v6_19);
        if (this.d != null) {
            androidx.appcompat.widget.AppCompatImageView v6_23 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).ivRename;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_23, "ivRename");
            x.c.r(v6_23);
            ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).ivRename.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.new.c(this, v0_4));
        }
        ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.new.d(this, p5));
        return;
    }
}
