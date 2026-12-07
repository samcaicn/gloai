package com.yunke.home.ui.liveStream.quicklive;
public final class ChooseMaterialDurationDialog$a extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public com.yunke.home.ui.liveStream.quicklive.s0 c;
    public final synthetic com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog d;

    public ChooseMaterialDurationDialog$a(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onItemClick");
        this.d = p2;
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$a p0, com.yunke.home.ui.liveStream.quicklive.s0 p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$a.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog$a p0, com.yunke.home.ui.liveStream.quicklive.s0 p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.v(p1, ((com.yunke.home.ui.liveStream.quicklive.s0) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.home.ui.liveStream.quicklive.s0 p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        androidx.constraintlayout.widget.ConstraintLayout v4_2 = ((com.yunke.home.databinding.ItemMaterialDurationBinding) p4.a());
        com.yunke.home.ui.liveStream.quicklive.m v6_9 = kotlin.jvm.internal.Intrinsics.areEqual(this.c, p5);
        if (!(p5 instanceof com.yunke.home.ui.liveStream.quicklive.s0$b)) {
            if ((p5 instanceof com.yunke.home.ui.liveStream.quicklive.s0$a)) {
                v4_2.tvMaterialName.setText(v4_2.getRoot().getContext().getString(com.yunke.home.R$string.home_time_setting_by_audio));
                v4_2.tvMaterialDuration.setText(a3.k.a(((long) ((com.yunke.home.ui.liveStream.quicklive.s0$a) p5).b())));
            }
        } else {
            v4_2.tvMaterialName.setText(((com.yunke.home.ui.liveStream.quicklive.s0$b) p5).c());
            v4_2.tvMaterialDuration.setText(a3.k.a(((long) ((com.yunke.home.ui.liveStream.quicklive.s0$b) p5).b())));
        }
        if (v6_9 == null) {
            v4_2.getRoot().setSelected(0);
            com.yunke.home.ui.liveStream.quicklive.m v6_3 = v4_2.ivCheck;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "ivCheck");
            x.c.e(v6_3);
        } else {
            v4_2.getRoot().setSelected(1);
            com.yunke.home.ui.liveStream.quicklive.m v6_5 = v4_2.ivCheck;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "ivCheck");
            x.c.r(v6_5);
        }
        v4_2.getRoot().setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.m(this, p5));
        return;
    }

    public com.yunke.home.databinding.ItemMaterialDurationBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemMaterialDurationBinding v0_3 = com.yunke.home.databinding.ItemMaterialDurationBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void y(com.yunke.home.ui.liveStream.quicklive.s0 p1)
    {
        this.c = p1;
        this.notifyDataSetChanged();
        return;
    }
}
