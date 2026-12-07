package com.yunke.home.ui.liveStream.checker;
public final class LiveCheckerAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {

    public LiveCheckerAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.u(p1, ((com.yunke.home.model.vo.LiveCheckVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.v(p1, p2);
    }

    public void u(com.android.lib.base.adapter.recycler.BindingViewHolder p3, com.yunke.home.model.vo.LiveCheckVO p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).tvTitle.setText(p4.getStateMessage());
        androidx.appcompat.widget.AppCompatImageView v2_3 = ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).tvTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "tvTitle");
        x.c.r(v2_3);
        if (!p4.isLoading()) {
            if (!p4.isSuccess()) {
                if (p4.isError()) {
                    androidx.appcompat.widget.AppCompatImageView v2_10 = ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).laiProgress;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "laiProgress");
                    x.c.e(v2_10);
                    androidx.appcompat.widget.AppCompatImageView v2_13 = ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).ivState;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13, "ivState");
                    x.c.r(v2_13);
                    ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).ivState.setImageResource(com.yunke.home.R$drawable.ic_live_check_error);
                }
                return;
            } else {
                androidx.appcompat.widget.AppCompatImageView v2_20 = ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).laiProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_20, "laiProgress");
                x.c.e(v2_20);
                androidx.appcompat.widget.AppCompatImageView v2_23 = ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).ivState;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_23, "ivState");
                x.c.r(v2_23);
                ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).ivState.setImageResource(com.yunke.home.R$drawable.ic_live_check_success);
                return;
            }
        } else {
            androidx.appcompat.widget.AppCompatImageView v2_31 = ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).laiProgress;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_31, "laiProgress");
            x.c.r(v2_31);
            androidx.appcompat.widget.AppCompatImageView v2_34 = ((com.yunke.home.databinding.ItemLiveCheckBinding) p3.a()).ivState;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_34, "ivState");
            x.c.e(v2_34);
            return;
        }
    }

    public com.yunke.home.databinding.ItemLiveCheckBinding v(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemLiveCheckBinding v0_3 = com.yunke.home.databinding.ItemLiveCheckBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
