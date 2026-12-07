package com.yunke.home.ui.task.detail;
public final class MaterialAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public MaterialAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onPlayClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.task.detail.MaterialAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.task.detail.MaterialAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.task.detail.MaterialAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.task.detail.MaterialAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.task.detail.MaterialAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        com.yunke.home.ui.task.detail.c v1_3 = ((com.yunke.home.ui.task.detail.c) p0.getItem(p1.getBindingAdapterPosition()));
        if (v1_3 != null) {
            p0.b.invoke(v1_3);
            return;
        } else {
            return;
        }
    }

    public static final void y(com.yunke.home.ui.task.detail.MaterialAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        com.yunke.home.ui.task.detail.c v1_3 = ((com.yunke.home.ui.task.detail.c) p0.getItem(p1.getBindingAdapterPosition()));
        if (v1_3 != null) {
            p0.b.invoke(v1_3);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.ui.task.detail.c) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p5, com.yunke.home.ui.task.detail.c p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        com.yunke.home.ui.task.detail.b v0_5 = ((com.yunke.home.databinding.ItemMaterialBinding) p5.a());
        v0_5.tvMaterialName.setText(p6.a());
        v0_5.tvMaterialUrl.setText(kotlin.text.StringsKt__StringsKt.m0(p6.c(), "/storage/emulated/0/Android/data/com.xucm.testlive/"));
        v0_5.tvMaterialType.setText(p6.b());
        v0_5.ivCover.setOnClickListener(new com.yunke.home.ui.task.detail.a(this, p5));
        v0_5.ivCoverPlay.setOnClickListener(new com.yunke.home.ui.task.detail.b(this, p5));
        return;
    }

    public com.yunke.home.databinding.ItemMaterialBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemMaterialBinding v0_1 = com.yunke.home.databinding.ItemMaterialBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
