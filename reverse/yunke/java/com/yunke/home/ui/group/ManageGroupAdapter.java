package com.yunke.home.ui.group;
public final class ManageGroupAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ManageGroupAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onMenuClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.group.ManageGroupAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.group.ManageGroupAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.group.ManageGroupAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.group.ManageGroupAdapter.y(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.group.ManageGroupAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getAbsoluteAdapterPosition()));
        return;
    }

    public static final void y(com.yunke.home.ui.group.ManageGroupAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.c.invoke(Integer.valueOf(p1.getAbsoluteAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.vo.GroupVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.model.vo.GroupVO p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        ((com.yunke.home.databinding.ItemManageGroupBinding) p2.a()).tvName.setText(p3.getName());
        ((com.yunke.home.databinding.ItemManageGroupBinding) p2.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.group.a(this, p2));
        p2.itemView.setOnClickListener(new com.yunke.home.ui.group.b(this, p2));
        return;
    }

    public com.yunke.home.databinding.ItemManageGroupBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemManageGroupBinding v0_1 = com.yunke.home.databinding.ItemManageGroupBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
