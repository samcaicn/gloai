package com.yunke.home.ui.liveStream.paster.sequence;
public final class ChoosePasterSequenceAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public boolean a;

    public ChoosePasterSequenceAdapter()
    {
        super(0, 1, 0);
        super.a = 1;
        return;
    }

    public static synthetic void m(int p0, com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter.q(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter.p(p0, p1, p2);
        return;
    }

    public static final void p(int p0, com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter p1, android.view.View p2)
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

    public static final void q(int p0, com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter p1, android.view.View p2)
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

    public void o(com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter$VH p5, int p6, com.yunke.home.model.vo.ChoosePasterGroupVO p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        if (p7 != null) {
            p5.a().tvName.setText(p7.getName());
            int v0_2 = p5.a().tvDetails;
            int v1_1 = p7.getPasterSceneList().size();
            android.widget.ImageView v7_2 = p7.getPasterSceneList().size();
            int v2_1 = new StringBuilder();
            v2_1.append("共");
            v2_1.append(v1_1);
            v2_1.append("个场景");
            v2_1.append(v7_2);
            v2_1.append("张贴片");
            v0_2.setText(v2_1.toString());
            int v0_3 = 8;
            if (!this.a) {
                p5.a().ivUp.setVisibility(8);
                p5.a().vLine.setVisibility(8);
                p5.a().ivDown.setVisibility(8);
            } else {
                int v2_2;
                android.widget.ImageView v7_12 = p5.a();
                int v1_3 = 0;
                if (p6 != 0) {
                    v2_2 = 0;
                } else {
                    v2_2 = 8;
                }
                v7_12.ivUp.setVisibility(v2_2);
                if ((p6 != 0) && (p6 != (this.getItemCount() - 1))) {
                    v0_3 = 0;
                }
                p5.a().vLine.setVisibility(v0_3);
                android.widget.ImageView v7_17 = p5.a().ivDown;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_17, "ivDown");
                if (p6 != (this.getItemCount() - 1)) {
                    v1_3 = 1;
                }
                x.c.s(v7_17, v1_3);
            }
            p5.a().ivUp.setOnClickListener(new com.yunke.home.ui.liveStream.paster.sequence.a(p6, this));
            p5.a().ivDown.setOnClickListener(new com.yunke.home.ui.liveStream.paster.sequence.b(p6, this));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.o(((com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter$VH) p1), p2, ((com.yunke.home.model.vo.ChoosePasterGroupVO) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.r(p1, p2, p3);
    }

    public com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter$VH r(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter$VH v0_2 = new com.yunke.home.ui.liveStream.paster.sequence.ChoosePasterSequenceAdapter$VH;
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
