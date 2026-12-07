package com.yunke.home.ui.ttsbank.remote;
public final class TTSPackageAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public TTSPackageAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.ttsbank.remote.TTSPackageAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.ttsbank.remote.TTSPackageAdapter.x(p0, p1, p2);
        return;
    }

    private final String w(long p8)
    {
        long v2 = (p8 / ((long) 3600));
        Long v0_3 = ((p8 % ((long) 3600)) / ((long) 60));
        String v8_9 = (p8 % ((long) 60));
        if (v2 <= 0) {
            if (v0_3 <= 0) {
                String v7_5 = String.format("0:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v8_9)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "format(...)");
                return v7_5;
            } else {
                String v7_9 = String.format("%d:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v0_3), Long.valueOf(v8_9)}), 2));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "format(...)");
                return v7_9;
            }
        } else {
            String v7_14 = String.format("%d:%02d:%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v2), Long.valueOf(v0_3), Long.valueOf(v8_9)}), 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_14, "format(...)");
            return v7_14;
        }
    }

    public static final void x(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.ttsbank.remote.TTSPackageAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_1 = p0.getBindingAdapterPosition();
        if (v0_1 >= null) {
            p1.b.invoke(Integer.valueOf(v0_1));
        }
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.v(p1, ((com.yunke.home.model.response.TTSInfo) p2), p3);
        return;
    }

    public void s(com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        ((com.yunke.home.databinding.ItemTtsPackageBinding) p3.a()).getRoot().setOnClickListener(new com.yunke.home.ui.ttsbank.remote.m(p3, this));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.y(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.home.model.response.TTSInfo p5, int p6)
    {
        String v3_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        androidx.appcompat.widget.AppCompatTextView v4_3 = ((com.yunke.home.databinding.ItemTtsPackageBinding) p4.a());
        v4_3.tvGroupName.setText(p5.getPackageName());
        androidx.appcompat.widget.AppCompatTextView v4_1 = v4_3.tvGroupDesc;
        if (p5.getPackageDuration() <= 0) {
            String v3_1 = p5.getTaskCount();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("共");
            v5_2.append(v3_1);
            v5_2.append("个音频，时长: 暂无");
            v3_3 = v5_2.toString();
        } else {
            String v6_3 = p5.getTaskCount();
            String v3_4 = this.w(((long) p5.getPackageDuration()));
            StringBuilder v5_5 = new StringBuilder();
            v5_5.append("共");
            v5_5.append(v6_3);
            v5_5.append("个音频，总时长: ");
            v5_5.append(v3_4);
            v3_3 = v5_5.toString();
        }
        v4_1.setText(v3_3);
        return;
    }

    public com.yunke.home.databinding.ItemTtsPackageBinding y(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemTtsPackageBinding v0_3 = com.yunke.home.databinding.ItemTtsPackageBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
