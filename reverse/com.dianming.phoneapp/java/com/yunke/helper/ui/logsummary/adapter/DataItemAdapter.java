package com.yunke.helper.ui.logsummary.adapter;
public final class DataItemAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable = 8;
    private String groupName;

    static DataItemAdapter()
    {
        return;
    }

    public DataItemAdapter()
    {
        super(2131559582, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p18, com.yunke.common.net.entity.AiAutoLogHistoryItem p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "item");
        p18.setText(2131366050, p19.getName());
        Double v3_1 = "";
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p19.getName(), "托管时间")) {
            android.widget.TextView v1_11 = p19.getValue();
            if (v1_11 != null) {
                v3_1 = v1_11;
            }
            p18.setText(2131366113, v3_1);
            return;
        } else {
            try {
                int v5_6;
                android.widget.TextView v1_12 = p19.getValue();
            } catch (Exception) {
                android.widget.TextView v1_10 = p19.getValue();
                if (v1_10 != null) {
                    v3_1 = v1_10;
                }
                p18.setText(2131366113, v3_1);
                return;
            }
            if (v1_12 == null) {
                v5_6 = 0;
            } else {
                android.widget.TextView v1_13 = kotlin.text.StringsKt.toDoubleOrNull(v1_12);
                if (v1_13 == null) {
                } else {
                    v5_6 = v1_13.doubleValue();
                }
            }
            android.widget.TextView v1_16 = p18.itemView.getContext();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.getGroupName(), "累计托管")) {
                int v5_11 = String.format("%.0f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((v5_6 / 4633641066610819072))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_11, "format(format, *args)");
                android.text.SpannableString v7_9 = new StringBuilder();
                v7_9.append(v5_11);
                v7_9.append("分钟");
                String v6_3 = v7_9.toString();
                android.text.SpannableString v7_11 = new android.text.SpannableString(v6_3);
                v7_11.setSpan(new android.text.style.AbsoluteSizeSpan(((int) android.util.TypedValue.applyDimension(2, 1101004800, v1_16.getResources().getDisplayMetrics()))), 0, v5_11.length(), 33);
                v7_11.setSpan(new android.text.style.AbsoluteSizeSpan(((int) android.util.TypedValue.applyDimension(2, 1094713344, v1_16.getResources().getDisplayMetrics()))), v5_11.length(), v6_3.length(), 33);
                ((android.widget.TextView) p18.getView(2131366113)).setText(v7_11);
                return;
            } else {
                int v5_4 = String.format("%.1f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((v5_6 / 4660134898793709568))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "format(format, *args)");
                android.text.SpannableString v7_2 = new StringBuilder();
                v7_2.append(v5_4);
                v7_2.append("小时");
                String v6_1 = v7_2.toString();
                android.text.SpannableString v7_4 = new android.text.SpannableString(v6_1);
                v7_4.setSpan(new android.text.style.AbsoluteSizeSpan(((int) android.util.TypedValue.applyDimension(2, 1101004800, v1_16.getResources().getDisplayMetrics()))), 0, v5_4.length(), 33);
                v7_4.setSpan(new android.text.style.AbsoluteSizeSpan(((int) android.util.TypedValue.applyDimension(2, 1094713344, v1_16.getResources().getDisplayMetrics()))), v5_4.length(), v6_1.length(), 33);
                ((android.widget.TextView) p18.getView(2131366113)).setText(v7_4);
                return;
            }
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AiAutoLogHistoryItem) p2));
        return;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final void setGroupName(String p1)
    {
        this.groupName = p1;
        return;
    }
}
