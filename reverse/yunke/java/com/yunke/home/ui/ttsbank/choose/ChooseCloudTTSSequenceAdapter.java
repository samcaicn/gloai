package com.yunke.home.ui.ttsbank.choose;
public final class ChooseCloudTTSSequenceAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public boolean a;

    public ChooseCloudTTSSequenceAdapter()
    {
        super(0, 1, 0);
        super.a = 1;
        return;
    }

    public static synthetic void m(int p0, com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter.r(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter.q(p0, p1, p2);
        return;
    }

    private final String o(long p8)
    {
        Long v2_0 = (p8 / ((long) 3600));
        Long v0_4 = ((p8 % ((long) 3600)) / ((long) 60));
        Object[] v8_10 = (p8 % ((long) 60));
        if (v2_0 <= 0) {
            if (v0_4 <= 0) {
                String v7_3 = String.format(java.util.Locale.ROOT, "%d秒", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v8_10)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "format(...)");
                return v7_3;
            } else {
                String v7_6 = String.format(java.util.Locale.ROOT, "%d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v0_4), Long.valueOf(v8_10)}), 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "format(...)");
                return v7_6;
            }
        } else {
            String v7_8 = String.format(java.util.Locale.ROOT, "%d小时%02d分钟%02d秒", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v2_0), Long.valueOf(v0_4), Long.valueOf(v8_10)}), 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "format(...)");
            return v7_8;
        }
    }

    public static final void q(int p0, com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter p1, android.view.View p2)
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

    public static final void r(int p0, com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter p1, android.view.View p2)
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

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.p(((com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$VH) p1), p2, ((com.yunke.home.model.response.TTSInfo) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.s(p1, p2, p3);
    }

    public void p(com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$VH p7, int p8, com.yunke.home.model.response.TTSInfo p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        if (p9 != null) {
            p7.a().tvName.setText(p9.getPackageName());
            long v0_2 = p7.a().tvDetails;
            android.widget.ImageView v9_2 = this.o(((long) p9.getPackageDuration()));
            int v1_2 = new StringBuilder();
            v1_2.append("可播放");
            v1_2.append(v9_2);
            v0_2.setText(v1_2.toString());
            long v0_3 = 8;
            if (!this.a) {
                p7.a().ivUp.setVisibility(8);
                p7.a().vLine.setVisibility(8);
                p7.a().ivDown.setVisibility(8);
            } else {
                int v2_1;
                android.widget.ImageView v9_11 = p7.a();
                int v1_3 = 0;
                if (p8 != null) {
                    v2_1 = 0;
                } else {
                    v2_1 = 8;
                }
                v9_11.ivUp.setVisibility(v2_1);
                if ((p8 != null) && (p8 != (this.getItemCount() - 1))) {
                    v0_3 = 0;
                }
                p7.a().vLine.setVisibility(v0_3);
                android.widget.ImageView v9_16 = p7.a().ivDown;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_16, "ivDown");
                if (p8 != (this.getItemCount() - 1)) {
                    v1_3 = 1;
                }
                x.c.s(v9_16, v1_3);
            }
            p7.a().ivUp.setOnClickListener(new com.yunke.home.ui.ttsbank.choose.a(p8, this));
            p7.a().ivDown.setOnClickListener(new com.yunke.home.ui.ttsbank.choose.b(p8, this));
            long v0_13 = p7.a().ivDel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "ivDel");
            x.c.n(v0_13, 0, new com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$onBindViewHolder$3(p7, this), 1, 0);
            return;
        } else {
            return;
        }
    }

    public com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$VH s(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$VH v0_2 = new com.yunke.home.ui.ttsbank.choose.ChooseCloudTTSSequenceAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public final void t(boolean p1)
    {
        this.a = p1;
        this.notifyDataSetChanged();
        return;
    }
}
