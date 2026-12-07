package com.yunke.aioutbound.view.task.create.preciseclue;
public final class AreaSelectAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int c;
    public final com.yunke.aioutbound.databinding.ItemAreaSelectBinding a;
    public final synthetic com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter b;

    public AreaSelectAdapter$ViewHolder(com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter p1, com.yunke.aioutbound.databinding.ItemAreaSelectBinding p2)
    {
        p2.getClass();
        this.b = p1;
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p8, int p9)
    {
        n v1_0;
        ((String) p8).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        v0_0.tvName.setText(((String) p8));
        com.yunke.aioutbound.view.task.create.preciseclue.AreaSelectAdapter v7_1 = this.b;
        int v2_0 = 0;
        if (p9 != v7_1.b) {
            v1_0 = 0;
        } else {
            v1_0 = 1;
        }
        if ((!v7_1.a) || (v1_0 == null)) {
            android.widget.TextView v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        android.widget.TextView v4_2;
        v0_0.viewIndicator.setVisibility(v4_1);
        android.widget.ImageView v3_1 = v0_0.getRoot();
        if (v1_0 == null) {
            v4_2 = 17170445;
        } else {
            v4_2 = un3.white;
        }
        int v6;
        v3_1.setBackgroundResource(v4_2);
        android.widget.ImageView v3_3 = v0_0.getRoot().getContext();
        if (v1_0 == null) {
            v6 = com.yunke.lib_common.R$color.app_text_color;
        } else {
            v6 = com.yunke.lib_common.R$color.app_theme_color;
        }
        v0_0.tvName.setTextColor(fn0.a(v3_3, v6));
        if (v1_0 == null) {
            v2_0 = 8;
        }
        v0_0.ivCheck.setVisibility(v2_0);
        v0_0.getRoot().setOnClickListener(new n(v7_1, p9, ((String) p8), 2));
        return;
    }
}
