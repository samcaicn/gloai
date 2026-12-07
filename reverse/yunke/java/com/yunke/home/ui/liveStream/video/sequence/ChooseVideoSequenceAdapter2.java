package com.yunke.home.ui.liveStream.video.sequence;
public final class ChooseVideoSequenceAdapter2 extends com.chad.library.adapter4.BaseQuickAdapter {
    public boolean a;

    public ChooseVideoSequenceAdapter2()
    {
        super(0, 1, 0);
        super.a = 1;
        return;
    }

    public static synthetic void m(int p0, com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2.q(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2.p(p0, p1, p2);
        return;
    }

    public static final void p(int p0, com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 p1, android.view.View p2)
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

    public static final void q(int p0, com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2 p1, android.view.View p2)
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

    public void o(com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2$VH p6, int p7, com.yunke.home.model.vo.ChooseVideoLibraryVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        if (p8 != null) {
            p6.a().tvName.setText(p8.getVideo().getName());
            int v0_2 = p6.a().tvDetails;
            int v1_2 = ((p8.getVideo().getDuration() / ((long) 1000)) / ((long) 60));
            android.widget.ImageView v8_5 = new StringBuilder();
            v8_5.append("共1个视频可播放");
            v8_5.append(v1_2);
            v8_5.append("分钟");
            v0_2.setText(v8_5.toString());
            int v0_3 = 8;
            if (!this.a) {
                p6.a().ivUp.setVisibility(8);
                p6.a().vLine.setVisibility(8);
                p6.a().ivDown.setVisibility(8);
            } else {
                int v2_0;
                android.widget.ImageView v8_14 = p6.a();
                int v1_4 = 0;
                if (p7 != 0) {
                    v2_0 = 0;
                } else {
                    v2_0 = 8;
                }
                v8_14.ivUp.setVisibility(v2_0);
                if ((p7 != 0) && (p7 != (this.getItemCount() - 1))) {
                    v0_3 = 0;
                }
                p6.a().vLine.setVisibility(v0_3);
                android.widget.ImageView v8_19 = p6.a().ivDown;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_19, "ivDown");
                if (p7 != (this.getItemCount() - 1)) {
                    v1_4 = 1;
                }
                x.c.s(v8_19, v1_4);
            }
            p6.a().ivUp.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.c(p7, this));
            p6.a().ivDown.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.d(p7, this));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.o(((com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2$VH) p1), p2, ((com.yunke.home.model.vo.ChooseVideoLibraryVO) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.r(p1, p2, p3);
    }

    public com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2$VH r(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2$VH v0_2 = new com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceAdapter2$VH;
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
