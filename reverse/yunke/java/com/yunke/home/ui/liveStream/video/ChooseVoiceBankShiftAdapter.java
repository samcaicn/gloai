package com.yunke.home.ui.liveStream.video;
public final class ChooseVoiceBankShiftAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public int a;
    public boolean b;

    public static synthetic void m(int p0, com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter.q(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter.p(p0, p1, p2);
        return;
    }

    public static final void p(int p0, com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter p1, android.view.View p2)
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

    public static final void q(int p0, com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter p1, android.view.View p2)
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

    public void o(com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter$VH p5, int p6, com.yunke.home.model.info.VoiceBankBean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        if (p7 != null) {
            p5.a().tvName.setText(p7.getName());
            int v0_4 = p7.getVideos().size();
            int v1_1 = new StringBuilder();
            v1_1.append("共");
            v1_1.append(v0_4);
            v1_1.append("个场景200贴片");
            int v0_6 = v1_1.toString();
            int v1_2 = this.a;
            int v3 = 1;
            if (v1_2 != 1) {
                if (v1_2 == 0) {
                    android.widget.ImageView v7_5 = p7.getVideos().size();
                    int v0_8 = new StringBuilder();
                    v0_8.append("共");
                    v0_8.append(v7_5);
                    v0_8.append("条语音可播放200分钟");
                    v0_6 = v0_8.toString();
                }
            } else {
                android.widget.ImageView v7_8 = p7.getVideos().size();
                int v0_11 = new StringBuilder();
                v0_11.append("共");
                v0_11.append(v7_8);
                v0_11.append("条视频可播放200分钟");
                v0_6 = v0_11.toString();
            }
            p5.a().tvDetails.setText(v0_6);
            int v0_13 = 8;
            if (!this.b) {
                p5.a().ivUp.setVisibility(8);
                p5.a().vLine.setVisibility(8);
                p5.a().ivDown.setVisibility(8);
            } else {
                int v2_1;
                android.widget.ImageView v7_19 = p5.a();
                if (p6 != 0) {
                    v2_1 = 0;
                } else {
                    v2_1 = 8;
                }
                v7_19.ivUp.setVisibility(v2_1);
                if ((p6 != 0) && (p6 != (this.getItemCount() - 1))) {
                    v0_13 = 0;
                }
                p5.a().vLine.setVisibility(v0_13);
                android.widget.ImageView v7_24 = p5.a().ivDown;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_24, "ivDown");
                if (p6 == (this.getItemCount() - 1)) {
                    v3 = 0;
                }
                x.c.s(v7_24, v3);
            }
            p5.a().ivUp.setOnClickListener(new s2.a(p6, this));
            p5.a().ivDown.setOnClickListener(new s2.b(p6, this));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.o(((com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter$VH) p1), p2, ((com.yunke.home.model.info.VoiceBankBean) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.r(p1, p2, p3);
    }

    public com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter$VH r(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter$VH v0_2 = new com.yunke.home.ui.liveStream.video.ChooseVoiceBankShiftAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }
}
