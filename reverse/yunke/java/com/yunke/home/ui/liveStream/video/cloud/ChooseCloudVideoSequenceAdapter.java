package com.yunke.home.ui.liveStream.video.cloud;
public final class ChooseCloudVideoSequenceAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public boolean a;

    public ChooseCloudVideoSequenceAdapter()
    {
        super(0, 1, 0);
        super.a = 1;
        return;
    }

    public static synthetic void m(int p0, com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter.q(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter.p(p0, p1, p2);
        return;
    }

    public static final void p(int p0, com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 > 0) {
            int v2_1 = (p0 - 1);
            p1.move(p0, v2_1);
            p1.notifyItemChanged(p0);
            p1.notifyItemChanged(v2_1);
        }
        return;
    }

    public static final void q(int p0, com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 <= p1.getItemCount()) {
            int v2_2 = (p0 + 1);
            p1.move(p0, v2_2);
            p1.notifyItemChanged(p0);
            p1.notifyItemChanged(v2_2);
        }
        return;
    }

    public void o(com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter$VH p7, int p8, com.yunke.home.model.response.VideoLibrary p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        if (p9 != null) {
            p7.a().tvName.setText(p9.getName());
            long v0_3 = p7.a().tvDetails;
            int v1_4 = ((p9.getDuration() / ((long) 1000)) / ((long) 60));
            int v3_9 = new StringBuilder();
            v3_9.append("可播放");
            v3_9.append(v1_4);
            v3_9.append("分钟");
            v0_3.setText(v3_9.toString());
            long v0_14 = p7.a().getRoot().getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_14);
            long v0_17 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(v0_14, p9.getUrl()));
            if (!v0_17.exists()) {
                p7.a().ivNameImg.setImageResource(com.yunke.home.R$drawable.icon_video_url);
            } else {
                android.widget.ImageView v9_16 = com.bumptech.glide.Glide.with(p7.a().ivNameImg).load(v0_17);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_16, "load(...)");
                ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) a3.e.a(v9_16).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(p7.a().ivNameImg);
            }
            long v0_2 = 8;
            if (!this.a) {
                p7.a().ivUp.setVisibility(8);
                p7.a().vLine.setVisibility(8);
                p7.a().ivDown.setVisibility(8);
            } else {
                int v2_1;
                android.widget.ImageView v9_29 = p7.a();
                int v1_0 = 0;
                if (p8 != null) {
                    v2_1 = 0;
                } else {
                    v2_1 = 8;
                }
                v9_29.ivUp.setVisibility(v2_1);
                if ((p8 != null) && (p8 != (this.getItemCount() - 1))) {
                    v0_2 = 0;
                }
                p7.a().vLine.setVisibility(v0_2);
                android.widget.ImageView v9_3 = p7.a().ivDown;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "ivDown");
                if (p8 != (this.getItemCount() - 1)) {
                    v1_0 = 1;
                }
                x.c.s(v9_3, v1_0);
            }
            p7.a().ivUp.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.a(p8, this));
            p7.a().ivDown.setOnClickListener(new com.yunke.home.ui.liveStream.video.cloud.b(p8, this));
            long v0_11 = p7.a().ivDel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "ivDel");
            x.c.n(v0_11, 0, new com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter$onBindViewHolder$3(p7, this), 1, 0);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.o(((com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter$VH) p1), p2, ((com.yunke.home.model.response.VideoLibrary) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.r(p1, p2, p3);
    }

    public com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter$VH r(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter$VH v0_2 = new com.yunke.home.ui.liveStream.video.cloud.ChooseCloudVideoSequenceAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public final void s(boolean p1)
    {
        this.a = p1;
        this.notifyDataSetChanged();
        return;
    }
}
