package com.yunke.aioutbound.view.window;
public final class ConsumptionPpAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemConsumptionPopupBinding b;

    public ConsumptionPpAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemConsumptionPopupBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p5, int p6)
    {
        ((mk4) p5).getClass();
        int v0 = 0;
        android.widget.TextView v2_1 = this.b;
        if (v2_1 != null) {
            String v3_1 = v2_1.lineView;
            if (v3_1 != null) {
                int v6_1;
                if (p6 != 0) {
                    v6_1 = 0;
                } else {
                    v6_1 = 8;
                }
                v3_1.setVisibility(v6_1);
            }
        }
        v2_1.tvContent.setText(((mk4) p5).a());
        int v6_3 = v2_1.ivIcon;
        android.widget.TextView v2_0 = v2_1.tvContent;
        int v4_1 = this.a;
        if (!((mk4) p5).b()) {
            v2_0.setTextColor(fn0.a(v4_1.getContext(), com.yunke.lib_common.R$color.colorTitle));
            v0 = 8;
        } else {
            v2_0.setTextColor(fn0.a(v4_1.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        }
        v6_3.setVisibility(v0);
        return;
    }
}
