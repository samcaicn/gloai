package com.yunke.aioutbound.view.main.customer;
public final class SideAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemSideBinding b;

    public SideAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSideBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((com.yunke.aioutbound.bean.SideBean) p3).getClass();
        p4 = this.b;
        p4.tvText.setText(((com.yunke.aioutbound.bean.SideBean) p3).getText());
        android.widget.TextView v0_1 = p4.tvText;
        android.widget.TextView v2_1 = this.a;
        if (!((com.yunke.aioutbound.bean.SideBean) p3).isSelect()) {
            v0_1.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.color_777777));
            p4.tvText.setBackgroundResource(co3.shape_transparent_bg);
            return;
        } else {
            v0_1.setTextColor(fn0.a(v2_1.getContext(), un3.white));
            p4.tvText.setBackgroundResource(co3.shape_theme_oval);
            return;
        }
    }
}
