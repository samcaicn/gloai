package com.yunke.home.ui.liveStream.video.cloud;
public final class CloudVideoChooseAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;
    public final j4.p e;
    public final j4.l f;

    public CloudVideoChooseAdapter()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public CloudVideoChooseAdapter(j4.l p3, j4.l p4, j4.l p5, j4.p p6, j4.l p7)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        super.f = p7;
        return;
    }

    public synthetic CloudVideoChooseAdapter(j4.l p2, j4.l p3, j4.l p4, j4.p p5, j4.l p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic j4.l A(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0)
    {
        return p0.b;
    }

    public static final void C(com.yunke.home.model.vo.TreeGroupVO p1, com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        if ((!p1.getHasChild()) && (p1.getCount() <= 0)) {
            Integer v2_1 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v2_1, "该分组为空");
            return;
        } else {
            com.android.lib.base.utils.l v1_3 = p2.d;
            if (v1_3 != null) {
                v1_3.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
            }
            return;
        }
    }

    public static final void D(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.K(p1.getBindingAdapterPosition());
        return;
    }

    public static final void E(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.K(p1.getBindingAdapterPosition());
        return;
    }

    public static final void F(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void G(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final boolean H(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        int v0_2 = p0.f;
        if (v0_2 != 0) {
            v0_2.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return 1;
    }

    private final String I(int p4)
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

    public static synthetic void u(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter.D(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.model.vo.TreeGroupVO p0, com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter.C(p0, p1, p2, p3);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter.F(p0, p1, p2);
        return;
    }

    public static synthetic boolean x(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        return com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter.H(p0, p1, p2);
    }

    public static synthetic void y(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter.E(p0, p1, p2);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter.G(p0, p1, p2);
        return;
    }

    public void B(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.vo.TreeGroupVO p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        if ((!p9.isGroup()) && (p9.getPayload() != null)) {
            com.yunke.home.databinding.ItemVideoCloudChooseBinding v0_4 = ((com.yunke.home.databinding.ItemVideoCloudChooseBinding) p8.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "layoutGroup");
            x.c.e(v0_4);
            com.yunke.home.databinding.ItemVideoCloudChooseBinding v0_16 = ((com.yunke.home.databinding.ItemVideoCloudChooseBinding) p8.a()).layoutPayload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "layoutPayload");
            x.c.r(v0_16);
            com.yunke.home.databinding.ItemVideoCloudChooseBinding v0_18 = ((com.yunke.home.databinding.ItemVideoCloudChooseBinding) p8.a());
            androidx.constraintlayout.widget.ConstraintLayout v1_19 = ((com.yunke.home.model.response.VideoLibrary) p9.getPayload());
            v0_18.tvName.setText(p9.getName());
            int v2_12 = v0_18.ivVideoCover.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_12);
            String v3_11 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(v2_12, v1_19.getUrl()));
            if (!v3_11.exists()) {
                v0_18.ivVideoCover.setImageResource(com.yunke.home.R$drawable.icon_video_url);
            } else {
                int v2_18 = com.bumptech.glide.Glide.with(v0_18.ivVideoCover).load(v3_11);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_18, "load(...)");
                ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) a3.e.a(v2_18).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(v0_18.ivVideoCover);
            }
            v0_18.tvDuration.setText(this.I(((int) (v1_19.getDuration() / ((long) 1000)))));
            androidx.constraintlayout.widget.ConstraintLayout v1_24 = v0_18.cbSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24, "cbSelect");
            x.c.r(v1_24);
            v0_18.cbSelect.setChecked(p9.isSelected());
            v0_18.cbSelect.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.g(this, p8));
            v0_18.layoutPayload.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.h(this, p8));
            androidx.constraintlayout.widget.ConstraintLayout v1_1 = com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter$a.a[p9.getMaterialItem().getState().ordinal()];
            int v2_1 = 1;
            if (v1_1 == 1) {
                androidx.constraintlayout.widget.ConstraintLayout v1_2 = v0_18.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "downloadProgress");
                x.c.e(v1_2);
                androidx.constraintlayout.widget.ConstraintLayout v1_3 = v0_18.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "ivDownload");
                x.c.r(v1_3);
            } else {
                if (v1_1 == 2) {
                    androidx.constraintlayout.widget.ConstraintLayout v1_4 = v0_18.downloadProgress;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "downloadProgress");
                    x.c.e(v1_4);
                    androidx.constraintlayout.widget.ConstraintLayout v1_5 = v0_18.ivDownload;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "ivDownload");
                    x.c.e(v1_5);
                } else {
                    androidx.constraintlayout.widget.ConstraintLayout v1_6 = v0_18.downloadProgress;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "downloadProgress");
                    x.c.r(v1_6);
                    v0_18.downloadProgress.setProgress(p9.getDownloadProgress());
                    androidx.constraintlayout.widget.ConstraintLayout v1_8 = v0_18.ivDownload;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "ivDownload");
                    x.c.e(v1_8);
                }
            }
            v0_18.ivVideoCover.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.i(this, p8));
            v0_18.ivVideoPlay.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.j(this, p8));
            androidx.constraintlayout.widget.ConstraintLayout v1_11 = v0_18.btnDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "btnDownload");
            x.c.m(v1_11, 700, new com.yunke.home.ui.liveStream.video.cloud.CloudVideoChooseAdapter$bindItem$2$5(this, p8));
            v0_18.layoutPayload.setOnLongClickListener(new com.yunke.home.ui.liveStream.video.cloud.k(this, p8));
            androidx.appcompat.widget.AppCompatButton v7_1 = v0_18.btnDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "btnDownload");
            if (p9.getMaterialItem().getState() != com.yunke.home.view.MaterialState.INIT) {
                v2_1 = 0;
            }
            x.c.s(v7_1, v2_1);
            return;
        } else {
            com.yunke.home.databinding.ItemVideoCloudChooseBinding v0_7 = ((com.yunke.home.databinding.ItemVideoCloudChooseBinding) p8.a()).layoutGroup;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "layoutGroup");
            x.c.r(v0_7);
            com.yunke.home.databinding.ItemVideoCloudChooseBinding v0_10 = ((com.yunke.home.databinding.ItemVideoCloudChooseBinding) p8.a()).layoutPayload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "layoutPayload");
            x.c.e(v0_10);
            com.yunke.home.databinding.ItemVideoCloudChooseBinding v0_12 = ((com.yunke.home.databinding.ItemVideoCloudChooseBinding) p8.a());
            v0_12.tvGroupName.setText(p9.getName());
            androidx.constraintlayout.widget.ConstraintLayout v1_14 = v0_12.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "ivMore");
            x.c.r(v1_14);
            androidx.constraintlayout.widget.ConstraintLayout v1_15 = v0_12.cbGroupSelect;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_15, "cbGroupSelect");
            x.c.e(v1_15);
            androidx.constraintlayout.widget.ConstraintLayout v1_16 = v0_12.tvGroupDesc;
            int v2_5 = p9.getCount();
            String v3_7 = new StringBuilder();
            v3_7.append("共");
            v3_7.append(v2_5);
            v3_7.append("项");
            v1_16.setText(v3_7.toString());
            v0_12.layoutGroup.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.f(p9, this, p8));
            v0_12.layoutGroup.setOnLongClickListener(0);
            return;
        }
    }

    public com.yunke.home.databinding.ItemVideoCloudChooseBinding J(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemVideoCloudChooseBinding v0_1 = com.yunke.home.databinding.ItemVideoCloudChooseBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final void K(int p4)
    {
        Boolean v0_2 = ((com.yunke.home.model.vo.TreeGroupVO) this.getItem(p4));
        if ((v0_2 != null) && ((!v0_2.isGroup()) && (v0_2.getPayload() != null))) {
            v0_2.setSelected((v0_2.isSelected() ^ 1));
            j4.p v1_2 = this.e;
            if (v1_2 != null) {
                v1_2.invoke(Integer.valueOf(p4), Boolean.valueOf(v0_2.isSelected()));
            }
            this.notifyItemChanged(p4);
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.B(p1, ((com.yunke.home.model.vo.TreeGroupVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.J(p1, p2);
    }
}
