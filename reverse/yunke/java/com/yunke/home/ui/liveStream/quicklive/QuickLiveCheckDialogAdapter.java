package com.yunke.home.ui.liveStream.quicklive;
public final class QuickLiveCheckDialogAdapter extends com.chad.library.adapter4.BaseQuickAdapter {

    public QuickLiveCheckDialogAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public void m(com.yunke.home.ui.liveStream.quicklive.QuickLiveCheckDialogAdapter$VH p3, int p4, com.yunke.home.model.info.LiveStreamingCheckBtn p5)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        android.widget.ImageView v2_1 = p3.a();
        int v3_5 = v2_1.tvName;
        boolean v4_1 = 0;
        if (p5 == null) {
            v0_2 = 0;
        } else {
            v0_2 = p5.getName();
        }
        int v0_0;
        v3_5.setText(v0_2);
        int v3_1 = v2_1.tvMessage;
        if (p5 == null) {
            v0_0 = 0;
        } else {
            v0_0 = p5.getMessage();
        }
        v3_1.setText(v0_0);
        int v3_2 = v2_1.loadingImg;
        if (p5 != null) {
            v4_1 = Boolean.valueOf(p5.getCheck());
        }
        boolean v4_3;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
        int v0_1 = 4;
        int v1 = 0;
        if (v4_1.booleanValue()) {
            v4_3 = 4;
        } else {
            v4_3 = 0;
        }
        v3_2.setVisibility(v4_3);
        if (!p5.getCheck()) {
            v0_1 = 0;
        }
        v2_1.tvMessage.setVisibility(v0_1);
        if (!p5.getCheck()) {
            v1 = 8;
        }
        int v3_7;
        v2_1.ivResult.setVisibility(v1);
        if (!p5.getResult()) {
            v3_7 = com.yunke.home.R$drawable.ic_check_error;
        } else {
            v3_7 = com.yunke.home.R$drawable.ic_check_success;
        }
        v2_1.ivResult.setImageResource(v3_7);
        return;
    }

    public com.yunke.home.ui.liveStream.quicklive.QuickLiveCheckDialogAdapter$VH n(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.liveStream.quicklive.QuickLiveCheckDialogAdapter$VH v0_2 = new com.yunke.home.ui.liveStream.quicklive.QuickLiveCheckDialogAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.m(((com.yunke.home.ui.liveStream.quicklive.QuickLiveCheckDialogAdapter$VH) p1), p2, ((com.yunke.home.model.info.LiveStreamingCheckBtn) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.n(p1, p2, p3);
    }
}
