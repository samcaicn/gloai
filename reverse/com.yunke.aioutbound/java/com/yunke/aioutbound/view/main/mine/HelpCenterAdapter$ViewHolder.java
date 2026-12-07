package com.yunke.aioutbound.view.main.mine;
public final class HelpCenterAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemHelpCenterBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public HelpCenterAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemHelpCenterBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p9, int p10)
    {
        int v4_5;
        ((u34) p9).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.b;
        int v2_0 = 8;
        if (p10 != 0) {
            v4_5 = 0;
        } else {
            v4_5 = 8;
        }
        v0_0.topLine.setVisibility(v4_5);
        v0_0.tvTitle.setText(((u34) p9).h());
        n v1_1 = ((u34) p9).e();
        int v4_1 = this.a;
        if ((v1_1 == null) || (v1_1.length() <= 0)) {
            android.widget.TextView v5_0 = v4_1.getContext();
            v5_0.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v5_0, v0_0.tvTitle, 0);
        } else {
            android.widget.TextView v5_1 = v4_1.getContext();
            v5_1.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v5_1, v0_0.tvTitle, ep3.ic_item_remark);
        }
        v0_0.tvTitle.setVisibility(0);
        v0_0.tvValue.setTextColor(v4_1.getContext().getColor(com.yunke.lib_common.R$color.color_ADBACC));
        n v1_8 = v0_0.ibNext;
        if (((u34) p9).k()) {
            android.widget.TextView v5_7 = v0_0.tvValue;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p9).h(), v4_1.getContext().getString(com.yunke.lib_common.R$string.company_balance))) {
                v5_7.setTextColor(v4_1.getContext().getColor(com.yunke.lib_common.R$color.color_ADBACC));
                v0_0.ibNext.setImageResource(ep3.ic_item_next);
            } else {
                v5_7.setTextColor(v4_1.getContext().getColor(com.yunke.lib_common.R$color.app_theme_color));
                v0_0.ibNext.setImageResource(ep3.ic_statistics_update);
            }
            v2_0 = 0;
        }
        v1_8.setVisibility(v2_0);
        v0_0.tvValue.setText(((u34) p9).i());
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_0.getRoot();
        if (v0_1 != null) {
            v0_1.setOnClickListener(new n(this, p10, ((u34) p9), 14));
        }
        return;
    }
}
