package com.yunke.home.ui.videobank.add.remote;
public final class RemoteVideoAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;

    public RemoteVideoAdapter()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public RemoteVideoAdapter(j4.l p3, j4.l p4, j4.l p5)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        return;
    }

    public synthetic RemoteVideoAdapter(j4.l p2, j4.l p3, j4.l p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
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

    public static final void A(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.d;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.d;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    private final String C(int p4)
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

    public static synthetic void u(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter.B(p0, p1, p2);
        return;
    }

    public static final synthetic j4.l x(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p0)
    {
        return p0.c;
    }

    public static final void z(com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public com.yunke.home.databinding.ItemVideoRemoteBinding D(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemVideoRemoteBinding v0_1 = com.yunke.home.databinding.ItemVideoRemoteBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.y(p1, ((com.yunke.home.model.vo.ChooseVideoLibraryVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.D(p1, p2);
    }

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p11, com.yunke.home.model.vo.ChooseVideoLibraryVO p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "item");
        com.yunke.home.databinding.ItemVideoRemoteBinding v0_3 = ((com.yunke.home.databinding.ItemVideoRemoteBinding) p11.a());
        v0_3.tvName.setText(p12.getVideo().getName());
        String v1_5 = v0_3.ivVideoCover.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
        int v2_4 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(v1_5, p12.getVideo().getUrl()));
        if (!v2_4.exists()) {
            v0_3.ivVideoCover.setImageResource(com.yunke.home.R$drawable.icon_video_url);
        } else {
            String v1_11 = com.bumptech.glide.Glide.with(v0_3.ivVideoCover).load(v2_4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "load(...)");
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) a3.e.a(v1_11).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(v0_3.ivVideoCover);
        }
        v0_3.tvDuration.setText(this.C(((int) (p12.getVideo().getDuration() / ((long) 1000)))));
        String v1_22 = com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter$a.a[p12.getMaterialItem().getState().ordinal()];
        int v2_1 = 1;
        if (v1_22 == 1) {
            String v1_23 = v0_3.downloadProgress;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_23, "downloadProgress");
            x.c.e(v1_23);
            String v1_24 = v0_3.ivDownload;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24, "ivDownload");
            x.c.r(v1_24);
        } else {
            if (v1_22 == 2) {
                String v1_25 = v0_3.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "downloadProgress");
                x.c.e(v1_25);
                String v1_26 = v0_3.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_26, "ivDownload");
                x.c.e(v1_26);
            } else {
                String v1_27 = v0_3.downloadProgress;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_27, "downloadProgress");
                x.c.r(v1_27);
                v0_3.downloadProgress.setProgress(p12.getDownloadProgress());
                String v1_29 = v0_3.ivDownload;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_29, "ivDownload");
                x.c.e(v1_29);
            }
        }
        v0_3.getRoot().setOnClickListener(new com.yunke.home.ui.videobank.add.remote.a(this, p11));
        v0_3.ivVideoCover.setOnClickListener(new com.yunke.home.ui.videobank.add.remote.b(this, p11));
        v0_3.ivVideoPlay.setOnClickListener(new com.yunke.home.ui.videobank.add.remote.c(this, p11));
        androidx.appcompat.widget.AppCompatButton v4_0 = v0_3.btnDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "btnDownload");
        x.c.n(v4_0, 0, new com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter$bindItem$1$4(this, p11), 1, 0);
        androidx.appcompat.widget.AppCompatButton v10_1 = v0_3.btnDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "btnDownload");
        if (p12.getMaterialItem().getState() != com.yunke.home.view.MaterialState.INIT) {
            v2_1 = 0;
        }
        x.c.s(v10_1, v2_1);
        return;
    }
}
