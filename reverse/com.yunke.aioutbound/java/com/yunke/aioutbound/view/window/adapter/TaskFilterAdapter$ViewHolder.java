package com.yunke.aioutbound.view.window.adapter;
public final class TaskFilterAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemTaskFilterBinding b;

    public TaskFilterAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTaskFilterBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((com.yunke.aioutbound.bean.TagFilterBean) p3).getClass();
        int v4_1 = this.b;
        v4_1.tvTag.setText(((com.yunke.aioutbound.bean.TagFilterBean) p3).getText());
        android.widget.ImageView v0_1 = v4_1.ivCheck;
        int v2_1 = this.a;
        if (!((com.yunke.aioutbound.bean.TagFilterBean) p3).isSelect()) {
            v0_1.setVisibility(8);
            v4_1.tvTag.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.app_text_color));
            return;
        } else {
            v0_1.setVisibility(0);
            v4_1.tvTag.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        }
    }
}
