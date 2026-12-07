package com.yunke.aioutbound.view.setting.adapter;
public final class SettingCateTagAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemSettingCateTagBinding b;

    public SettingCateTagAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSettingCateTagBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((y34) p3).getClass();
        int v4_1 = this.b;
        v4_1.tvTag.setText(((y34) p3).b());
        int v2_5 = this.a;
        if (!((y34) p3).c()) {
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
