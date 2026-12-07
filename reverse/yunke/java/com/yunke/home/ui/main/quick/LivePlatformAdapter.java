package com.yunke.home.ui.main.quick;
public final class LivePlatformAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public LivePlatformAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onChangeVersionClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onItemClickListener");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.main.quick.LivePlatformAdapter p0, com.yunke.home.ui.main.quick.LivePlatformVO p1, android.view.View p2)
    {
        com.yunke.home.ui.main.quick.LivePlatformAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.main.quick.LivePlatformAdapter p0, com.yunke.home.ui.main.quick.LivePlatformVO p1, android.view.View p2)
    {
        com.yunke.home.ui.main.quick.LivePlatformAdapter.y(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.main.quick.LivePlatformAdapter p0, com.yunke.home.ui.main.quick.LivePlatformVO p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.c.invoke(p1);
        return;
    }

    public static final void y(com.yunke.home.ui.main.quick.LivePlatformAdapter p0, com.yunke.home.ui.main.quick.LivePlatformVO p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.ui.main.quick.LivePlatformVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.home.ui.main.quick.LivePlatformVO p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        ((com.yunke.home.databinding.ItemLivePlatformBinding) p4.a()).tvTitle.setText(p5.getTitle());
        ((com.yunke.home.databinding.ItemLivePlatformBinding) p4.a()).getRoot().setBackgroundResource(p5.getImgResId());
        ((com.yunke.home.databinding.ItemLivePlatformBinding) p4.a()).getRoot().setOnClickListener(new com.yunke.home.ui.main.quick.a(this, p5));
        com.yunke.home.ui.main.quick.b v0_10 = ((com.yunke.home.databinding.ItemLivePlatformBinding) p4.a()).tvSubTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "tvSubTitle");
        boolean v1_4 = p5.getCurrentVersionName();
        int v2 = 0;
        if ((v1_4) && (v1_4.length() > 0)) {
            v2 = 1;
        }
        x.c.s(v0_10, v2);
        ((com.yunke.home.databinding.ItemLivePlatformBinding) p4.a()).tvSubTitle.setText(p5.getCurrentVersionName());
        com.yunke.home.ui.main.quick.b v0_17 = ((com.yunke.home.databinding.ItemLivePlatformBinding) p4.a()).tvChangeVersion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "tvChangeVersion");
        x.c.s(v0_17, p5.isAllowChangeVersion());
        ((com.yunke.home.databinding.ItemLivePlatformBinding) p4.a()).tvChangeVersion.setOnClickListener(new com.yunke.home.ui.main.quick.b(this, p5));
        return;
    }

    public com.yunke.home.databinding.ItemLivePlatformBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemLivePlatformBinding v0_3 = com.yunke.home.databinding.ItemLivePlatformBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
