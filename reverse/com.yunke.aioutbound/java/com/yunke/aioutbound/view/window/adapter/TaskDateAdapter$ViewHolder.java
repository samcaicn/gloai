package com.yunke.aioutbound.view.window.adapter;
public final class TaskDateAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemTaskDateBinding b;

    public TaskDateAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTaskDateBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((jz0) p3).getClass();
        int v4_1 = this.b;
        v4_1.tvTag.setText(((jz0) p3).c());
        int v2_5 = this.a;
        if (!((jz0) p3).d()) {
            v4_1.getRoot().setBackgroundResource(co3.shape_item_tag_bg);
            v4_1.tvTag.setTextColor(fn0.a(v2_5.getContext(), com.yunke.lib_common.R$color.app_text_color));
            return;
        } else {
            v4_1.getRoot().setBackgroundResource(co3.shape_item_tag_bg_p);
            v4_1.tvTag.setTextColor(fn0.a(v2_5.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        }
    }
}
