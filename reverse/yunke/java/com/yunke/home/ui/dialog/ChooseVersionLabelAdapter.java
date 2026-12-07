package com.yunke.home.ui.dialog;
public final class ChooseVersionLabelAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public int b;
    public final j4.l c;

    public ChooseVersionLabelAdapter(int p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onSelectedListener");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.dialog.ChooseVersionLabelAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.model.vo.PlatformVersionVo p2, android.view.View p3)
    {
        com.yunke.home.ui.dialog.ChooseVersionLabelAdapter.w(p0, p1, p2, p3);
        return;
    }

    public static final void w(com.yunke.home.ui.dialog.ChooseVersionLabelAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.model.vo.PlatformVersionVo p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$item");
        boolean v3_1 = ((com.yunke.home.model.vo.PlatformVersionVo) p0.getItem(p1.getBindingAdapterPosition()));
        if ((v3_1) && (!v3_1.isSelected())) {
            p0.b = p1.getBindingAdapterPosition();
            p0.notifyDataSetChanged();
            p0.c.invoke(p2);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.v(p1, ((com.yunke.home.model.vo.PlatformVersionVo) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p3, com.yunke.home.model.vo.PlatformVersionVo p4, int p5)
    {
        android.widget.TextView v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) p3.a()).tvTypeComment.setText(p4.getName());
        com.yunke.home.ui.dialog.c0 v0_1 = p3.a();
        if (p5 != this.b) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) v0_1).tvTypeComment.setSelected(v5_1);
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) p3.a()).tvTypeComment.setOnClickListener(new com.yunke.home.ui.dialog.c0(this, p3, p4));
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
