package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveGreenItemAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public LiveGreenItemAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "itemClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static final synthetic j4.l u(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter p0)
    {
        return p0.b;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.w(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        ((com.yunke.home.databinding.ItemLiveAddItemBinding) p7.a()).cmvRemote.a(p8.getIcon(), p8.getTitle());
        com.yunke.home.view.ChooseMaterialEnterView v0_3 = ((com.yunke.home.databinding.ItemLiveAddItemBinding) p7.a()).cmvRemote;
        long v1_0 = p8.getBadgeText();
        if (v1_0 == 0) {
            v1_0 = "";
        }
        v0_3.c(v1_0, p8.getShowBadge());
        ((com.yunke.home.databinding.ItemLiveAddItemBinding) p7.a()).cmvRemote.setEnabled(p8.getEnable());
        com.yunke.home.view.ChooseMaterialEnterView v0_8 = ((com.yunke.home.databinding.ItemLiveAddItemBinding) p7.a()).getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "getRoot(...)");
        x.c.n(v0_8, 0, new com.yunke.home.ui.liveStream.quicklive.green.LiveGreenItemAdapter$bindItem$1(this, p7), 1, 0);
        return;
    }

    public com.yunke.home.databinding.ItemLiveAddItemBinding w(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemLiveAddItemBinding v0_3 = com.yunke.home.databinding.ItemLiveAddItemBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
