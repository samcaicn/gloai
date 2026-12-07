package com.yunke.home.ui.ttsbank.choose;
public final class TTSPackageChooseAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.p b;

    public TTSPackageChooseAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public TTSPackageChooseAdapter(j4.p p3)
    {
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public synthetic TTSPackageChooseAdapter(j4.p p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic void u(com.yunke.home.model.response.TTSInfo p0, com.yunke.home.ui.ttsbank.choose.TTSPackageChooseAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.ttsbank.choose.TTSPackageChooseAdapter.w(p0, p1, p2, p3);
        return;
    }

    public static final void w(com.yunke.home.model.response.TTSInfo p0, com.yunke.home.ui.ttsbank.choose.TTSPackageChooseAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        p0.setSelected((p0.isSelected() ^ 1));
        p1.notifyItemChanged(p2.getBindingAdapterPosition());
        j4.p v1_1 = p1.b;
        if (v1_1 != null) {
            v1_1.invoke(Integer.valueOf(p2.getBindingAdapterPosition()), Boolean.valueOf(p0.isSelected()));
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.response.TTSInfo) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.y(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.response.TTSInfo p8)
    {
        String v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = ((com.yunke.home.databinding.ItemTtsPackageChooseBinding) p7.a());
        v0_4.tvGroupName.setText(p8.getPackageName());
        com.yunke.home.ui.ttsbank.choose.i v1_0 = v0_4.tvGroupDesc;
        if (p8.getPackageDuration() <= 0) {
            String v2_1 = p8.getTaskCount();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("共");
            v4_1.append(v2_1);
            v4_1.append("个音频");
            v2_3 = v4_1.toString();
        } else {
            String v2_4 = p8.getTaskCount();
            StringBuilder v4_4 = this.x(((long) p8.getPackageDuration()));
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("共");
            v5_1.append(v2_4);
            v5_1.append("个音频，总时长: ");
            v5_1.append(v4_4);
            v2_3 = v5_1.toString();
        }
        v1_0.setText(v2_3);
        v0_4.cbGroupSelect.setChecked(p8.isSelected());
        com.yunke.home.ui.ttsbank.choose.i v1_2 = v0_4.cbGroupSelect;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "cbGroupSelect");
        x.c.r(v1_2);
        v0_4.getRoot().setOnClickListener(new com.yunke.home.ui.ttsbank.choose.i(p8, this, p7));
        return;
    }

    public final String x(long p8)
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

    public com.yunke.home.databinding.ItemTtsPackageChooseBinding y(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemTtsPackageChooseBinding v0_1 = com.yunke.home.databinding.ItemTtsPackageChooseBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
