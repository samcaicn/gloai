package com.yunke.home.ui.videobank.add.local;
public final class AddVideoAdapter extends com.chad.library.adapter4.BaseQuickAdapter {

    public AddVideoAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public static synthetic void m(int p0, com.yunke.home.ui.videobank.add.local.AddVideoAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.local.AddVideoAdapter.q(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.videobank.add.local.AddVideoAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.local.AddVideoAdapter.r(p0, p1, p2);
        return;
    }

    private final void o(int p6, int p7)
    {
        timber.log.Timber$a v0 = timber.log.Timber.a;
        String v1_9 = this.getItems().get(p6);
        Object[] v2_2 = new StringBuilder();
        v2_2.append("before:");
        v2_2.append(v1_9);
        String v4_0 = new Object[0];
        v0.a(v2_2.toString(), v4_0);
        String v1_2 = this.getItems().get(p7);
        String v4_2 = new StringBuilder();
        v4_2.append("before:");
        v4_2.append(v1_2);
        StringBuilder v3_0 = new Object[0];
        v0.a(v4_2.toString(), v3_0);
        String v1_8 = ((com.yunke.home.model.db.table.VideoMaterialEntity) this.getItems().get(p6)).getOrder();
        ((com.yunke.home.model.db.table.VideoMaterialEntity) this.getItems().get(p6)).setOrder(((com.yunke.home.model.db.table.VideoMaterialEntity) this.getItems().get(p7)).getOrder());
        ((com.yunke.home.model.db.table.VideoMaterialEntity) this.getItems().get(p7)).setOrder(v1_8);
        String v1_11 = this.getItems().get(p6);
        StringBuilder v3_8 = new StringBuilder();
        v3_8.append("after:");
        v3_8.append(v1_11);
        StringBuilder v3_9 = new Object[0];
        v0.a(v3_8.toString(), v3_9);
        String v1_14 = this.getItems().get(p7);
        StringBuilder v3_12 = new StringBuilder();
        v3_12.append("after:");
        v3_12.append(v1_14);
        Object[] v2_3 = new Object[0];
        v0.a(v3_12.toString(), v2_3);
        this.move(p6, p7);
        return;
    }

    public static final void q(int p0, com.yunke.home.ui.videobank.add.local.AddVideoAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 > 0) {
            int v2_1 = (p0 - 1);
            void v1_1 = p1.o(p0, v2_1);
            v1_1.notifyItemChanged(p0);
            v1_1.notifyItemChanged(v2_1);
        }
        return;
    }

    public static final void r(int p0, com.yunke.home.ui.videobank.add.local.AddVideoAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 <= p1.getItemCount()) {
            int v2_2 = (p0 + 1);
            void v1_1 = p1.o(p0, v2_2);
            v1_1.notifyItemChanged(p0);
            v1_1.notifyItemChanged(v2_2);
        }
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.p(((com.yunke.home.ui.videobank.add.local.AddVideoAdapter$VH) p1), p2, ((com.yunke.home.model.db.table.VideoMaterialEntity) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.s(p1, p2, p3);
    }

    public void p(com.yunke.home.ui.videobank.add.local.AddVideoAdapter$VH p6, int p7, com.yunke.home.model.db.table.VideoMaterialEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        if (p8 != null) {
            long v3_0;
            p6.a().tvName.setText(p8.getFileAliasing());
            com.yunke.home.ui.videobank.add.local.a v0_1 = p6.a();
            long v1_0 = 8;
            int v2 = 0;
            if (p7 != 0) {
                v3_0 = 0;
            } else {
                v3_0 = 8;
            }
            int v4_2;
            v0_1.ivUp.setVisibility(v3_0);
            if ((p7 != 0) && (p7 != (this.getItemCount() - 1))) {
                v4_2 = 0;
            } else {
                v4_2 = 8;
            }
            p6.a().vLine.setVisibility(v4_2);
            if ((p7 != 0) && (p7 != (this.getItemCount() - 1))) {
                v1_0 = 0;
            }
            p6.a().vLine02.setVisibility(v1_0);
            com.yunke.home.ui.videobank.add.local.a v0_10 = p6.a().ivDown;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "ivDown");
            if (p7 != (this.getItemCount() - 1)) {
                v2 = 1;
            }
            long v1_12;
            x.c.s(v0_10, v2);
            com.yunke.home.ui.videobank.add.local.a v0_15 = com.bumptech.glide.Glide.with(p6.a().ivNameImg).load(p8.getFilePath());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "load(...)");
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) a3.e.a(v0_15).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(p6.a().ivNameImg);
            com.yunke.home.ui.videobank.add.local.a v0_22 = p6.a().tvPostUp;
            long v1_11 = p8.getCreateTime();
            if (v1_11 == 0) {
                v1_12 = 0;
            } else {
                v1_12 = a3.k.e(v1_11);
            }
            v0_22.setText(v1_12);
            p6.a().tvTime.setText(a3.k.b((p8.getVideoDuration() / 1000)));
            p6.a().ivUp.setOnClickListener(new com.yunke.home.ui.videobank.add.local.a(p7, this));
            p6.a().ivDown.setOnClickListener(new com.yunke.home.ui.videobank.add.local.b(p7, this));
            return;
        } else {
            return;
        }
    }

    public com.yunke.home.ui.videobank.add.local.AddVideoAdapter$VH s(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.videobank.add.local.AddVideoAdapter$VH v0_2 = new com.yunke.home.ui.videobank.add.local.AddVideoAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }
}
