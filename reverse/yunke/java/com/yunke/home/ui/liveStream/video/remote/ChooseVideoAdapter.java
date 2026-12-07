package com.yunke.home.ui.liveStream.video.remote;
public final class ChooseVideoAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final boolean d;

    public ChooseVideoAdapter()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ChooseVideoAdapter(j4.l p3, j4.l p4, boolean p5)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        return;
    }

    public synthetic ChooseVideoAdapter(j4.l p2, j4.l p3, boolean p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static final void A(com.yunke.home.databinding.ItemChooseVideoBinding p1, com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        if (p1.ivChoose.isEnabled()) {
            j4.l v1_1 = p2.b;
            if (v1_1 != null) {
                v1_1.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
            }
            return;
        } else {
            Integer v2_3 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v2_3, "请先下载素材");
            return;
        }
    }

    public static final void B(com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void C(com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    private final String D(int p4)
    {
        String v3_0 = (p4 / 3600);
        String v4_1 = (p4 % 3600);
        Integer v0_1 = (v4_1 / 60);
        String v4_6 = (v4_1 % 60);
        if (v3_0 > null) {
            String v3_3 = String.format(java.util.Locale.ROOT, "%02d小时%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_0), Integer.valueOf(v0_1), Integer.valueOf(v4_6)}), 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "format(...)");
            return v3_3;
        } else {
            String v3_5 = String.format(java.util.Locale.ROOT, "%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_1), Integer.valueOf(v4_6)}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "format(...)");
            return v3_5;
        }
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter.C(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.databinding.ItemChooseVideoBinding p0, com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter.A(p0, p1, p2, p3);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter.B(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.databinding.ItemChooseVideoBinding p0, com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter.z(p0, p1, p2, p3);
        return;
    }

    public static final void z(com.yunke.home.databinding.ItemChooseVideoBinding p1, com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        if (p1.ivChoose.isEnabled()) {
            j4.l v1_1 = p2.b;
            if (v1_1 != null) {
                v1_1.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
            }
            return;
        } else {
            Integer v2_3 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v2_3, "请先下载素材");
            return;
        }
    }

    public void E(com.android.lib.base.adapter.recycler.BindingViewHolder p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        super.onViewRecycled(p2);
        com.bumptech.glide.Glide.with(p2.itemView.getContext()).clear(((com.yunke.home.databinding.ItemChooseVideoBinding) p2.a()).ivVideoCover);
        return;
    }

    public com.yunke.home.databinding.ItemChooseVideoBinding F(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChooseVideoBinding v0_1 = com.yunke.home.databinding.ItemChooseVideoBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.y(p1, ((com.yunke.home.model.vo.ChooseVideoLibraryVO) p2));
        return;
    }

    public bridge synthetic void onViewRecycled(androidx.recyclerview.widget.RecyclerView$ViewHolder p1)
    {
        this.E(((com.android.lib.base.adapter.recycler.BindingViewHolder) p1));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.F(p1, p2);
    }

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.vo.ChooseVideoLibraryVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        com.yunke.home.ui.liveStream.video.remote.e v0_5 = ((com.yunke.home.databinding.ItemChooseVideoBinding) p7.a());
        v0_5.tvName.setText(p8.getVideo().getName());
        androidx.appcompat.widget.AppCompatTextView v1_1 = v0_5.ivVideoCover.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        int v2_3 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(v1_1, p8.getVideo().getUrl()));
        if (!v2_3.exists()) {
            v0_5.ivVideoCover.setImageResource(com.yunke.home.R$drawable.icon_video_url);
        } else {
            androidx.appcompat.widget.AppCompatTextView v1_7 = com.bumptech.glide.Glide.with(v0_5.ivVideoCover).load(v2_3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "load(...)");
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) a3.e.a(v1_7).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(v0_5.ivVideoCover);
        }
        v0_5.ivChoose.setSelected(p8.isChoose());
        v0_5.ivChoose.setEnabled(p8.getChooseable());
        if ((!this.d) && (!com.yunke.api.live.LiveConfig.a.y())) {
            if (!p8.getDownloaded()) {
                v0_5.tvName.setCompoundDrawablesWithIntrinsicBounds(com.yunke.home.R$drawable.icon_un_download, 0, 0, 0);
            } else {
                v0_5.tvName.setCompoundDrawablesWithIntrinsicBounds(com.yunke.home.R$drawable.icon_downloaded, 0, 0, 0);
            }
        }
        v0_5.ivChoose.setOnClickListener(new com.yunke.home.ui.liveStream.video.remote.b(v0_5, this, p7));
        v0_5.tvDuration.setText(this.D(((int) (p8.getVideo().getDuration() / ((long) 1000)))));
        v0_5.getRoot().setOnClickListener(new com.yunke.home.ui.liveStream.video.remote.c(v0_5, this, p7));
        v0_5.ivVideoCover.setOnClickListener(new com.yunke.home.ui.liveStream.video.remote.d(this, p7));
        v0_5.ivVideoPlay.setOnClickListener(new com.yunke.home.ui.liveStream.video.remote.e(this, p7));
        return;
    }
}
