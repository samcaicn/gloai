package com.yunke.aioutbound.view.task;
public final class ProgressDataAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemProgressDataBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public ProgressDataAdapter$ViewHolder(com.yunke.aioutbound.databinding.ItemProgressDataBinding p1, com.yunke.lib_common.listener.OnItemClickListener p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p9, int p10)
    {
        ((com.yunke.aioutbound.bean.ProgressDataBean) p9).getClass();
        int v3_1 = this.a;
        if (!((com.yunke.aioutbound.bean.ProgressDataBean) p9).isProgress()) {
            v3_1.tvText.setText(((com.yunke.aioutbound.bean.ProgressDataBean) p9).getTitle());
            v3_1.tvDetail.setText(((com.yunke.aioutbound.bean.ProgressDataBean) p9).getText());
            v3_1.tvDetail.setVisibility(0);
            v3_1.progressBar.setVisibility(8);
            v3_1.tvPercent.setVisibility(8);
        } else {
            android.text.SpannableString v2_5;
            v3_1.tvDetail.setVisibility(8);
            v3_1.progressBar.setVisibility(0);
            v3_1.tvPercent.setVisibility(0);
            v3_1.progressBar.setMax(((com.yunke.aioutbound.bean.ProgressDataBean) p9).getMax());
            v3_1.progressBar.setProgress(((com.yunke.aioutbound.bean.ProgressDataBean) p9).getProgress());
            android.widget.TextView v0_12 = v3_1.tvPercent;
            if (((com.yunke.aioutbound.bean.ProgressDataBean) p9).getMax() <= 0) {
                v2_5 = "0%";
            } else {
                android.text.SpannableString v2_10 = ((((float) ((com.yunke.aioutbound.bean.ProgressDataBean) p9).getProgress()) * 1120403456) / ((float) ((com.yunke.aioutbound.bean.ProgressDataBean) p9).getMax()));
                if ((v2_10 % 1065353216) != 0) {
                    v2_5 = String.format("%.1f", java.util.Arrays.copyOf(new Object[] {Float.valueOf(v2_10)}), 1)).concat("%");
                } else {
                    android.text.SpannableString v2_15 = ((int) v2_10);
                    int v5_9 = new StringBuilder();
                    v5_9.append(v2_15);
                    v5_9.append("%");
                    v2_5 = v5_9.toString();
                }
            }
            v0_12.setText(v2_5);
            android.widget.TextView v0_13 = ((com.yunke.aioutbound.bean.ProgressDataBean) p9).getTitle();
            android.text.SpannableString v2_16 = ((com.yunke.aioutbound.bean.ProgressDataBean) p9).getText();
            int v5_11 = new StringBuilder();
            v5_11.append(v0_13);
            v5_11.append("(");
            v5_11.append(v2_16);
            v5_11.append(")");
            android.widget.TextView v0_17 = v5_11.toString();
            android.text.SpannableString v2_18 = new android.text.SpannableString(v0_17);
            int v5_13 = kotlin.text.StringsKt.y(v0_17, 40, 0, 6);
            android.widget.TextView v0_18 = kotlin.text.StringsKt.y(v0_17, 47, 0, 6);
            if (v5_13 >= 0) {
                int v5_0 = (v5_13 + 1);
                if (v0_18 > v5_0) {
                    v2_18.setSpan(new android.text.style.ForegroundColorSpan(fn0.a(v3_1.tvText.getContext(), com.yunke.lib_common.R$color.app_theme_color)), v5_0, v0_18, 33);
                }
            }
            v3_1.tvText.setText(v2_18);
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v3_1.tvDetail, new ls0(this, p10, ((com.yunke.aioutbound.bean.ProgressDataBean) p9), 4));
        return;
    }
}
