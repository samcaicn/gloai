package com.yunke.home.ui.liveStream.paster.chooseremote;
public final class ChooseRemotePasterAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.p d;

    public ChooseRemotePasterAdapter()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ChooseRemotePasterAdapter(j4.l p3, j4.l p4, j4.p p5)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        return;
    }

    public synthetic ChooseRemotePasterAdapter(j4.l p2, j4.l p3, j4.p p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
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

    public static final void A(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(com.yunke.home.databinding.ItemPasterChooseBinding p0, com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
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

    public static final void C(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.databinding.ItemPasterChooseBinding p1, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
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

    public static synthetic void u(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter.z(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.yunke.home.databinding.ItemPasterChooseBinding p0, com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter.B(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.databinding.ItemPasterChooseBinding p1, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter.C(p0, p1, p2, p3, p4);
        return;
    }

    public static final void z(com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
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

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.vo.TreeGroupVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        if ((!p8.isGroup()) && (p8.getPayload() != null)) {
            com.yunke.home.ui.liveStream.paster.chooseremote.d v2_14;
            androidx.constraintlayout.widget.ConstraintLayout v0_12 = ((com.yunke.home.model.vo.ChoosePasterLibraryVO) p8.getPayload()).getData();
            androidx.appcompat.widget.AppCompatTextView v3_4 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p7.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "layoutGroup");
            x.c.e(v3_4);
            com.yunke.home.ui.liveStream.paster.chooseremote.d v2_10 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p7.a()).layoutPaster;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "layoutPaster");
            x.c.r(v2_10);
            com.yunke.home.databinding.ItemPasterChooseBinding v1_6 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p7.a());
            v1_6.tvPasterName.setText(v0_12.getName());
            if ((v0_12.getWidth() <= 0) || (v0_12.getHeight() <= 0)) {
                v2_14 = "";
            } else {
                com.yunke.home.ui.liveStream.paster.chooseremote.d v2_15 = v0_12.getWidth();
                androidx.appcompat.widget.AppCompatTextView v3_6 = v0_12.getHeight();
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("• ");
                v4_2.append(v2_15);
                v4_2.append("x");
                v4_2.append(v3_6);
                v2_14 = v4_2.toString();
            }
            androidx.appcompat.widget.AppCompatTextView v3_9 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p7.a()).tvPasterInfo;
            androidx.constraintlayout.widget.ConstraintLayout v0_16 = v0_12.getContents().size();
            StringBuilder v4_4 = new StringBuilder();
            v4_4.append(v0_16);
            v4_4.append("个图层 ");
            v4_4.append(v2_14);
            v3_9.setText(v4_4.toString());
            androidx.constraintlayout.widget.ConstraintLayout v0_19 = v1_6.cbPasterSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "cbPasterSelect");
            x.c.r(v0_19);
            v1_6.cbPasterSelect.setChecked(p8.isSelected());
            androidx.constraintlayout.widget.ConstraintLayout v0_21 = v1_6.ivPreview;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_21, "ivPreview");
            x.c.e(v0_21);
            v1_6.ivPreview.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.b(this, p7));
            v1_6.cbPasterSelect.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.c(v1_6, p8, this, p7));
            v1_6.layoutPaster.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.d(p8, v1_6, this, p7));
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p7.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "layoutGroup");
            x.c.r(v0_4);
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p7.a()).layoutPaster;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "layoutPaster");
            x.c.e(v0_7);
            androidx.constraintlayout.widget.ConstraintLayout v0_9 = ((com.yunke.home.databinding.ItemPasterChooseBinding) p7.a());
            v0_9.tvGroupName.setText(p8.getName());
            com.yunke.home.databinding.ItemPasterChooseBinding v1_1 = v0_9.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "ivMore");
            x.c.r(v1_1);
            com.yunke.home.databinding.ItemPasterChooseBinding v1_2 = v0_9.cbGroupSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "cbGroupSelect");
            x.c.e(v1_2);
            com.yunke.home.databinding.ItemPasterChooseBinding v1_3 = v0_9.tvGroupDesc;
            com.yunke.home.ui.liveStream.paster.chooseremote.d v2_3 = p8.getCount();
            androidx.appcompat.widget.AppCompatTextView v3_1 = new StringBuilder();
            v3_1.append("共");
            v3_1.append(v2_3);
            v3_1.append("个贴片");
            v1_3.setText(v3_1.toString());
            v0_9.layoutGroup.setOnClickListener(new com.yunke.home.ui.liveStream.paster.chooseremote.a(p8, this, p7));
            v0_9.layoutGroup.setOnLongClickListener(0);
            return;
        }
    }
}
