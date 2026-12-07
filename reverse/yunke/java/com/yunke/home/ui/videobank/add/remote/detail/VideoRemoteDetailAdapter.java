package com.yunke.home.ui.videobank.add.remote.detail;
public final class VideoRemoteDetailAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public VideoRemoteDetailAdapter(java.util.List p2, j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onItemClick");
        super(p2);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.videobank.add.remote.detail.VideoRemoteDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.response.VideoLibrary) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.home.model.response.VideoLibrary p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        ((com.yunke.home.databinding.ItemVideoRemoteDetailBinding) p6.a()).tvName.setText(p7.getName());
        ((com.yunke.home.databinding.ItemVideoRemoteDetailBinding) p6.a()).tvDuration.setText(a3.k.b((p7.getDuration() / ((long) 1000))));
        ((com.yunke.home.databinding.ItemVideoRemoteDetailBinding) p6.a()).tvTime.setText(p7.getCreateTime());
        com.yunke.home.ui.videobank.add.remote.detail.a v0_11 = ((com.yunke.home.databinding.ItemVideoRemoteDetailBinding) p6.a()).ivNameImg.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11);
        com.yunke.home.ui.videobank.add.remote.detail.a v0_13 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(v0_11, p7.getUrl()));
        if (v0_13.exists()) {
            android.view.View v7_8 = com.bumptech.glide.Glide.with(((com.yunke.home.databinding.ItemVideoRemoteDetailBinding) p6.a()).ivNameImg).load(v0_13);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "load(...)");
            a3.e.a(v7_8).into(((com.yunke.home.databinding.ItemVideoRemoteDetailBinding) p6.a()).ivNameImg);
        }
        p6.itemView.setOnClickListener(new com.yunke.home.ui.videobank.add.remote.detail.a(this, p6));
        return;
    }

    public com.yunke.home.databinding.ItemVideoRemoteDetailBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemVideoRemoteDetailBinding v0_1 = com.yunke.home.databinding.ItemVideoRemoteDetailBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
