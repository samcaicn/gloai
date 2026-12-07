package com.yunke.home.ui.liveStream.audio.cloud;
public final class ChooseCloudAudioSequenceAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public boolean a;

    public ChooseCloudAudioSequenceAdapter()
    {
        super(0, 1, 0);
        super.a = 1;
        return;
    }

    public static synthetic void m(int p0, com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter.q(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter.p(p0, p1, p2);
        return;
    }

    public static final void p(int p0, com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter p1, android.view.View p2)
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

    public static final void q(int p0, com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter p1, android.view.View p2)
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

    public void o(com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter$VH p7, int p8, com.yunke.home.model.response.AudioLibrary p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        if (p9 != null) {
            p7.a().tvName.setText(p9.getName());
            long v0_2 = p7.a().tvDetails;
            int v1_2 = ((p9.getDuration() / ((long) 1000)) / ((long) 60));
            android.widget.ImageView v9_4 = new StringBuilder();
            v9_4.append("可播放");
            v9_4.append(v1_2);
            v9_4.append("分钟");
            v0_2.setText(v9_4.toString());
            long v0_3 = 8;
            if (!this.a) {
                p7.a().ivUp.setVisibility(8);
                p7.a().vLine.setVisibility(8);
                p7.a().ivDown.setVisibility(8);
            } else {
                int v2_0;
                android.widget.ImageView v9_13 = p7.a();
                int v1_4 = 0;
                if (p8 != null) {
                    v2_0 = 0;
                } else {
                    v2_0 = 8;
                }
                v9_13.ivUp.setVisibility(v2_0);
                if ((p8 != null) && (p8 != (this.getItemCount() - 1))) {
                    v0_3 = 0;
                }
                p7.a().vLine.setVisibility(v0_3);
                android.widget.ImageView v9_18 = p7.a().ivDown;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_18, "ivDown");
                if (p8 != (this.getItemCount() - 1)) {
                    v1_4 = 1;
                }
                x.c.s(v9_18, v1_4);
            }
            p7.a().ivUp.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.a(p8, this));
            p7.a().ivDown.setOnClickListener(new com.yunke.home.ui.liveStream.audio.cloud.b(p8, this));
            long v0_13 = p7.a().ivDel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "ivDel");
            x.c.n(v0_13, 0, new com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter$onBindViewHolder$3(p7, this), 1, 0);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.o(((com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter$VH) p1), p2, ((com.yunke.home.model.response.AudioLibrary) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.r(p1, p2, p3);
    }

    public com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter$VH r(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter$VH v0_2 = new com.yunke.home.ui.liveStream.audio.cloud.ChooseCloudAudioSequenceAdapter$VH;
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
