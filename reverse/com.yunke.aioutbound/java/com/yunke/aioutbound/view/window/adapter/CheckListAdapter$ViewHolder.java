package com.yunke.aioutbound.view.window.adapter;
public final class CheckListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemCheckListBinding b;

    public CheckListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCheckListBinding p2)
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
        v4_1.tvName.setText(((jz0) p3).c());
        android.widget.ImageView v0_1 = v4_1.ivIcon;
        int v2_1 = this.a;
        if (!((jz0) p3).d()) {
            v0_1.setImageResource(ep3.ic_check_list_n);
            v4_1.tvName.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.color_8694A7));
            return;
        } else {
            v0_1.setImageResource(ep3.ic_check_list_p);
            v4_1.tvName.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        }
    }
}
