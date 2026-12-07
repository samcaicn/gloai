package com.yunke.home.ui.liveStream.paster.choose;
public final class ChooseLocalPasterAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.p d;

    public ChooseLocalPasterAdapter()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ChooseLocalPasterAdapter(j4.l p3, j4.l p4, j4.p p5)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        return;
    }

    public synthetic ChooseLocalPasterAdapter(j4.l p2, j4.l p3, j4.p p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static final void A(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(com.yunke.home.databinding.ItemPasterChooseBinding p0, com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        Boolean v0_1 = p0.cbPasterSelect.isChecked();
        p1.setSelected(v0_1);
        j4.p v1_1 = p2.d;
        if (v1_1 != null) {
            v1_1.invoke(Integer.valueOf(p3.getBindingAdapterPosition()), Boolean.valueOf(v0_1));
        }
        return;
    }

    public static final void C(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.databinding.ItemPasterChooseBinding p1, com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        int v4_1 = (p0.isSelected() ^ 1);
        p0.setSelected(v4_1);
        p1.cbPasterSelect.setChecked(v4_1);
        j4.p v0_2 = p2.d;
        if (v0_2 != null) {
            v0_2.invoke(Integer.valueOf(p3.getBindingAdapterPosition()), Boolean.valueOf(v4_1));
        }
        return;
    }

    public static synthetic void u(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.databinding.ItemPasterChooseBinding p1, com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter.C(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void v(com.yunke.home.databinding.ItemPasterChooseBinding p0, com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter.B(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void w(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter.z(p0, p1, p2, p3);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter.A(p0, p1, p2);
        return;
    }

    public static final void z(com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        if ((!p1.getHasChild()) && (p1.getCount() <= 0)) {
            Integer v2_1 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v2_1, "该分组为空");
            return;
        } else {
            com.android.lib.base.utils.l v1_3 = p2.c;
            if (v1_3 != null) {
                v1_3.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
            }
            return;
        }
    }

    public com.yunke.home.databinding.ItemPasterChooseBinding D(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemPasterChooseBinding v0_1 = com.yunke.home.databinding.ItemPasterChooseBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.y(p1, ((com.yunke.home.model.vo.TreeGroupVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.D(p1, p2);
    }

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.home.model.vo.TreeGroupVO p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if ((!p7.isGroup()) && (p7.getPayload() != null)) {
            com.yunke.home.databinding.ItemPasterChooseBinding v0_12 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p6.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "layoutGroup");
            x.c.e(v0_12);
            com.yunke.home.databinding.ItemPasterChooseBinding v0_16 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p6.a()).layoutPaster;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "layoutPaster");
            x.c.r(v0_16);
            com.yunke.home.databinding.ItemPasterChooseBinding v0_18 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p6.a());
            androidx.constraintlayout.widget.ConstraintLayout v1_7 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) p7.getPayload());
            v0_18.tvPasterName.setText(p7.getName());
            if (v1_7.getThumbnailPath().length() <= 0) {
                v0_18.ivPasterThumbnail.setImageResource(com.yunke.home.R$drawable.icon_paster_placeholder);
            } else {
                ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v0_18.ivPasterThumbnail).load(v1_7.getThumbnailPath()).placeholder(com.yunke.home.R$drawable.icon_paster_placeholder)).error(com.yunke.home.R$drawable.icon_paster_placeholder)).into(v0_18.ivPasterThumbnail);
            }
            String v2_24;
            String v2_23 = v1_7.getRatioType();
            if (v2_23 == null) {
                v2_24 = "原始比例";
            } else {
                if (v2_23 == 1) {
                    v2_24 = "横屏4:3";
                } else {
                    if (v2_23 == 2) {
                        v2_24 = "横屏16:9";
                    } else {
                        v2_24 = "未知比例";
                    }
                }
            }
            androidx.appcompat.widget.AppCompatTextView v4_2 = v0_18.tvPasterInfo;
            androidx.constraintlayout.widget.ConstraintLayout v1_10 = (v1_7.getLayerCount() - 1);
            StringBuilder v3_10 = new StringBuilder();
            v3_10.append(v1_10);
            v3_10.append("个图层• ");
            v3_10.append(v2_24);
            v4_2.setText(v3_10.toString());
            androidx.constraintlayout.widget.ConstraintLayout v1_13 = v0_18.cbPasterSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "cbPasterSelect");
            x.c.r(v1_13);
            v0_18.cbPasterSelect.setChecked(p7.isSelected());
            androidx.constraintlayout.widget.ConstraintLayout v1_15 = v0_18.ivPreview;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_15, "ivPreview");
            x.c.e(v1_15);
            v0_18.ivPreview.setOnClickListener(new com.yunke.home.ui.liveStream.paster.choose.b(this, p6));
            v0_18.cbPasterSelect.setOnClickListener(new com.yunke.home.ui.liveStream.paster.choose.c(v0_18, p7, this, p6));
            v0_18.layoutPaster.setOnClickListener(new com.yunke.home.ui.liveStream.paster.choose.d(p7, v0_18, this, p6));
            return;
        } else {
            com.yunke.home.databinding.ItemPasterChooseBinding v0_4 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p6.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "layoutGroup");
            x.c.r(v0_4);
            com.yunke.home.databinding.ItemPasterChooseBinding v0_7 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p6.a()).layoutPaster;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "layoutPaster");
            x.c.e(v0_7);
            com.yunke.home.databinding.ItemPasterChooseBinding v0_9 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p6.a());
            v0_9.tvGroupName.setText(p7.getName());
            androidx.constraintlayout.widget.ConstraintLayout v1_2 = v0_9.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "ivMore");
            x.c.r(v1_2);
            androidx.constraintlayout.widget.ConstraintLayout v1_3 = v0_9.cbGroupSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "cbGroupSelect");
            x.c.e(v1_3);
            androidx.constraintlayout.widget.ConstraintLayout v1_4 = v0_9.tvGroupDesc;
            String v2_7 = p7.getCount();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("共");
            v3_1.append(v2_7);
            v3_1.append("个贴片");
            v1_4.setText(v3_1.toString());
            v0_9.layoutGroup.setOnClickListener(new com.yunke.home.ui.liveStream.paster.choose.a(p7, this, p6));
            v0_9.layoutGroup.setOnLongClickListener(0);
            return;
        }
    }
}
