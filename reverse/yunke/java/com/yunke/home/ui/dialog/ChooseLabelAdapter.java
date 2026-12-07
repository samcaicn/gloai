package com.yunke.home.ui.dialog;
public final class ChooseLabelAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {

    public ChooseLabelAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public static synthetic void u(com.yunke.home.model.vo.ChoosePlatformVO p0, com.yunke.home.ui.dialog.ChooseLabelAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.dialog.ChooseLabelAdapter.w(p0, p1, p2, p3);
        return;
    }

    public static final void w(com.yunke.home.model.vo.ChoosePlatformVO p0, com.yunke.home.ui.dialog.ChooseLabelAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        p0.setChoose((p0.isChoose() ^ 1));
        p1.notifyItemChanged(p2.getBindingAdapterPosition());
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.vo.ChoosePlatformVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p3, com.yunke.home.model.vo.ChoosePlatformVO p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) p3.a()).tvTypeComment.setText(p4.getName());
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) p3.a()).tvTypeComment.setSelected(p4.isChoose());
        ((com.yunke.home.databinding.ItemChoosePlatformBinding) p3.a()).tvTypeComment.setOnClickListener(new com.yunke.home.ui.dialog.i(p4, this, p3));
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
