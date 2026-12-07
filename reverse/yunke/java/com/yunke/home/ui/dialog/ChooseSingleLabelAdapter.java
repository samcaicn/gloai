package com.yunke.home.ui.dialog;
public final class ChooseSingleLabelAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public ChooseSingleLabelAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onSelectedListener");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.dialog.ChooseSingleLabelAdapter p0, com.yunke.api.live.model.LivePlatform p1, android.view.View p2)
    {
        com.yunke.home.ui.dialog.ChooseSingleLabelAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.dialog.ChooseSingleLabelAdapter p0, com.yunke.api.live.model.LivePlatform p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.api.live.model.LivePlatform) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p3, com.yunke.api.live.model.LivePlatform p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) p3.a()).tvTypeComment.setText(com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(p4));
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) p3.a()).tvTypeComment.setOnClickListener(new com.yunke.home.ui.dialog.q(this, p4));
        return;
    }

    public com.yunke.home.databinding.ItemChoosePlatformBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChoosePlatformBinding v0_3 = com.yunke.home.databinding.ItemChoosePlatformBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
