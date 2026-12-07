package com.yunke.home.ui.videobank.add.local;
public final class GroupListAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public int b;
    public j4.p c;

    public GroupListAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public GroupListAdapter(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        super(p2);
        return;
    }

    public synthetic GroupListAdapter(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = kotlin.collections.o.j();
        }
        this(p1);
        return;
    }

    public static synthetic void u(int p0, com.yunke.home.ui.videobank.add.local.GroupListAdapter p1, com.yunke.home.model.vo.GroupVO p2, android.view.View p3)
    {
        com.yunke.home.ui.videobank.add.local.GroupListAdapter.w(p0, p1, p2, p3);
        return;
    }

    public static final void w(int p0, com.yunke.home.ui.videobank.add.local.GroupListAdapter p1, com.yunke.home.model.vo.GroupVO p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$item");
        int v3_2 = p1.b;
        if (p0 != v3_2) {
            p1.b = p0;
            p1.notifyItemChanged(v3_2);
            p1.notifyItemChanged(p1.b);
            j4.p v1_1 = p1.c;
            if (v1_1 != null) {
                v1_1.invoke(p2, Integer.valueOf(p0));
            }
        }
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.v(p1, ((com.yunke.home.model.vo.GroupVO) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.home.model.vo.GroupVO p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        androidx.constraintlayout.widget.ConstraintLayout v4_3 = ((com.yunke.home.databinding.ItemGroupListBinding) p4.a());
        v4_3.tvTitle.setText(p5.getName());
        if (p6 != this.b) {
            v4_3.tvTitle.setSelected(0);
            com.yunke.home.ui.videobank.add.local.c v0_3 = v4_3.ivBg;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "ivBg");
            x.c.e(v0_3);
            v4_3.tvTitle.setTypeface(android.graphics.Typeface.DEFAULT);
        } else {
            v4_3.tvTitle.setSelected(1);
            com.yunke.home.ui.videobank.add.local.c v0_7 = v4_3.ivBg;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "ivBg");
            x.c.r(v0_7);
            v4_3.tvTitle.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        }
        v4_3.getRoot().setOnClickListener(new com.yunke.home.ui.videobank.add.local.c(p6, this, p5));
        return;
    }

    public com.yunke.home.databinding.ItemGroupListBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemGroupListBinding v0_3 = com.yunke.home.databinding.ItemGroupListBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void y(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c = p2;
        return;
    }

    public final void z(int p2)
    {
        if ((p2 != this.b) && ((p2 >= 0) && (p2 < this.getItemCount()))) {
            int v0_2 = this.b;
            this.b = p2;
            this.notifyItemChanged(v0_2);
            this.notifyItemChanged(this.b);
        }
        return;
    }
}
