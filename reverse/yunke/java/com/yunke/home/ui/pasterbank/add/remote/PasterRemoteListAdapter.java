package com.yunke.home.ui.pasterbank.add.remote;
public final class PasterRemoteListAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public PasterRemoteListAdapter(java.util.List p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        super(p2);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.pasterbank.add.remote.PasterRemoteListAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.remote.PasterRemoteListAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.pasterbank.add.remote.PasterRemoteListAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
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
        this.v(p1, ((com.yunke.home.model.response.PasterLibrary) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p3, com.yunke.home.model.response.PasterLibrary p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        ((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).tvName.setText(p4.getName());
        ((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).ivUp.setVisibility(8);
        ((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).vLine.setVisibility(8);
        ((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).ivDown.setVisibility(8);
        ((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).ivShowChange.setVisibility(8);
        if (!android.text.TextUtils.isEmpty(p4.getImageUrl())) {
            ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).ivImg).load(p4.getImageUrl()).centerCrop()).into(((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).ivImg);
            ((com.yunke.home.databinding.ItemAddPasterShiftBinding) p3.a()).clBase.setOnClickListener(new com.yunke.home.ui.pasterbank.add.remote.a(this, p3));
            return;
        } else {
            return;
        }
    }

    public com.yunke.home.databinding.ItemAddPasterShiftBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemAddPasterShiftBinding v0_1 = com.yunke.home.databinding.ItemAddPasterShiftBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
