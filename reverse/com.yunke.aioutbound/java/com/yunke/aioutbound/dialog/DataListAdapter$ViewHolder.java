package com.yunke.aioutbound.dialog;
public final class DataListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemDataListBinding b;

    public DataListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemDataListBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        int v4_3;
        ((jz0) p3).getClass();
        com.yunke.aioutbound.databinding.ItemDataListBinding v0 = this.b;
        if (p4 != 0) {
            v4_3 = 0;
        } else {
            v4_3 = 8;
        }
        v0.lineView.setVisibility(v4_3);
        android.widget.TextView v1_0 = v0.tvContent;
        android.widget.TextView v2_1 = this.a;
        if (!((jz0) p3).d()) {
            v1_0.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.app_text_color));
        } else {
            v1_0.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        }
        v0.tvContent.setText(((jz0) p3).c());
        return;
    }
}
