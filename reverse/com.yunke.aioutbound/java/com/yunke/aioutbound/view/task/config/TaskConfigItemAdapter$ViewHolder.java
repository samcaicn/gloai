package com.yunke.aioutbound.view.task.config;
public final class TaskConfigItemAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemTaskConfigSubBinding b;

    public TaskConfigItemAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTaskConfigSubBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((ji4) p3).getClass();
        android.widget.TextView v4_0 = this.b;
        v4_0.tvName.setText(((ji4) p3).a());
        v4_0.tvValue.setText(((ji4) p3).b());
        int v3_2 = ((ji4) p3).b();
        int v2_1 = this.a;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2, v2_1.getContext().getString(com.yunke.lib_common.R$string.open))) {
            android.widget.TextView v4_1 = v4_0.tvValue;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2, v2_1.getContext().getString(com.yunke.lib_common.R$string.close))) {
                v4_1.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.app_text_color));
                return;
            } else {
                v4_1.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                return;
            }
        } else {
            v4_0.tvValue.setTextColor(fn0.a(v2_1.getContext(), com.yunke.lib_common.R$color.color_22CE65));
            return;
        }
    }
}
