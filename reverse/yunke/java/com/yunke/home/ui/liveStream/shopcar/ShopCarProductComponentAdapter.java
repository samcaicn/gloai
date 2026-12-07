package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarProductComponentAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public ShopCarProductComponentAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onModifyClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.api.studio.model.ShopCarProductComponentVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p9, com.yunke.api.studio.model.ShopCarProductComponentVO p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        com.yunke.home.ui.liveStream.shopcar.n v0_5 = ((com.yunke.home.databinding.ItemShopCarProductBinding) p9.a());
        String v4_2 = "";
        if (p10.getAudio() == null) {
            androidx.appcompat.widget.AppCompatImageView v1_4 = v0_5.tvName;
            String v5_0 = p10.getVideo();
            if (v5_0 != null) {
                String v5_1 = v5_0.getName();
                if (v5_1 != null) {
                    v4_2 = v5_1;
                }
            }
            String v4_4;
            v1_4.setText(v4_2);
            androidx.appcompat.widget.AppCompatImageView v1_7 = v0_5.tvDuration;
            String v4_3 = p10.getVideo();
            if (v4_3 == null) {
                v4_4 = 0;
            } else {
                v4_4 = v4_3.getDuration();
            }
            androidx.appcompat.widget.AppCompatImageView v1_10;
            v1_7.setText(a3.k.a((v4_4 / ((long) 1000))));
            androidx.appcompat.widget.AppCompatImageView v1_8 = v0_5.ivVideoPlay;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "ivVideoPlay");
            x.c.e(v1_8);
            androidx.appcompat.widget.AppCompatImageView v1_9 = p10.getVideo();
            if (v1_9 == null) {
                v1_10 = 0;
            } else {
                v1_10 = v1_9.getRealSourceUrl();
            }
            if ((v1_10 != null) && (v1_10.length() != 0)) {
                android.content.Context v3_5 = v0_5.getRoot().getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "getContext(...)");
                int v2_8 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(v3_5, v1_10));
                if (!v2_8.exists()) {
                    v0_5.ivVideoCover.setImageResource(com.yunke.home.R$drawable.icon_video_url);
                } else {
                    androidx.appcompat.widget.AppCompatImageView v1_16 = com.bumptech.glide.Glide.with(v0_5.ivVideoCover).load(v2_8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "load(...)");
                    ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) a3.e.a(v1_16).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(v0_5.ivVideoCover);
                }
            } else {
                v0_5.ivVideoCover.setImageResource(com.yunke.home.R$drawable.icon_video_url);
            }
        } else {
            androidx.appcompat.widget.AppCompatImageView v1_24 = v0_5.tvName;
            String v5_2 = p10.getAudio();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
            String v5_3 = v5_2.getName();
            if (v5_3 != null) {
                v4_2 = v5_3;
            }
            v1_24.setText(v4_2);
            androidx.appcompat.widget.AppCompatImageView v1_25 = v0_5.tvDuration;
            String v4_7 = p10.getAudio();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
            v1_25.setText(a3.k.a((v4_7.getDuration() / ((long) 1000))));
            androidx.appcompat.widget.AppCompatImageView v1_0 = v0_5.ivVideoPlay;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "ivVideoPlay");
            x.c.e(v1_0);
            v0_5.ivVideoCover.setImageResource(com.yunke.home.R$drawable.icon_audio_cover);
        }
        com.yunke.api.live.model.VideoInfo v10_1 = p10.getShowProductIndex();
        androidx.appcompat.widget.AppCompatImageView v1_2 = "x";
        if (v10_1 != null) {
            if (v10_1.length() == 0) {
                v10_1 = "x";
            }
            v1_2 = v10_1;
        }
        com.yunke.api.live.model.VideoInfo v10_2 = v0_5.tvShowRule;
        int v2_3 = new StringBuilder();
        v2_3.append("播放此素材时弹出第<font color=\'#0375FF\'>");
        v2_3.append(v1_2);
        v2_3.append("</font>个商品");
        v10_2.setText(android.text.Html.fromHtml(v2_3.toString(), 0));
        v0_5.slRule.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.n(this, p9));
        return;
    }

    public com.yunke.home.databinding.ItemShopCarProductBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemShopCarProductBinding v0_3 = com.yunke.home.databinding.ItemShopCarProductBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
