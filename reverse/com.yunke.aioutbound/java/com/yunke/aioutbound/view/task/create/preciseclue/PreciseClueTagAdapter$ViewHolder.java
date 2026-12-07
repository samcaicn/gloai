package com.yunke.aioutbound.view.task.create.preciseclue;
public final class PreciseClueTagAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemPreciseClueTagBinding b;

    public PreciseClueTagAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemPreciseClueTagBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((com.yunke.aioutbound.bean.PreciseClueTagBean) p3).getClass();
        int v4_1 = this.b;
        v4_1.tvTag.setText(((com.yunke.aioutbound.bean.PreciseClueTagBean) p3).getName());
        int v2_5 = this.a;
        if (!((com.yunke.aioutbound.bean.PreciseClueTagBean) p3).isSelected()) {
            v4_1.getRoot().setBackgroundResource(co3.shape_clue_tag_bg_n);
            v4_1.tvTag.setTextColor(fn0.a(v2_5.getContext(), com.yunke.lib_common.R$color.app_text_color));
            return;
        } else {
            v4_1.getRoot().setBackgroundResource(co3.shape_clue_tag_bg_p);
            v4_1.tvTag.setTextColor(fn0.a(v2_5.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        }
    }
}
