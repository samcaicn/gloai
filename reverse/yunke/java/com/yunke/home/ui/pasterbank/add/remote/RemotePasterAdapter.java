package com.yunke.home.ui.pasterbank.add.remote;
public final class RemotePasterAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public RemotePasterAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public RemotePasterAdapter(j4.l p3)
    {
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public synthetic RemotePasterAdapter(j4.l p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.pasterbank.add.remote.RemotePasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.remote.RemotePasterAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.pasterbank.add.remote.RemotePasterAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.response.PasterMaterial) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p5, com.yunke.home.model.response.PasterMaterial p6)
    {
        String v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        com.yunke.home.ui.pasterbank.add.remote.b v0_5 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a());
        v0_5.tvName.setText(p6.getName());
        String v1_0 = p6.getWidth();
        int v2_0 = 0;
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.intValue();
        }
        androidx.constraintlayout.widget.ConstraintLayout v6_1 = p6.getHeight();
        if (v6_1 != null) {
            v2_0 = v6_1.intValue();
        }
        String v1_2;
        androidx.constraintlayout.widget.ConstraintLayout v6_4 = ((com.yunke.home.databinding.ItemPasterBinding) p5.a()).tvPasterInfo;
        if ((v1_1 <= null) || (v2_0 <= 0)) {
            v1_2 = "";
        } else {
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v1_1);
            v3_1.append("x");
            v3_1.append(v2_0);
            v1_2 = v3_1.toString();
        }
        v6_4.setText(v1_2);
        v0_5.getRoot().setOnClickListener(new com.yunke.home.ui.pasterbank.add.remote.b(this, p5));
        return;
    }

    public com.yunke.home.databinding.ItemPasterBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemPasterBinding v0_1 = com.yunke.home.databinding.ItemPasterBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
