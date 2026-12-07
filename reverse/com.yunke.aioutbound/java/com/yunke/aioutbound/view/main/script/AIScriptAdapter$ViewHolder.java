package com.yunke.aioutbound.view.main.script;
public final class AIScriptAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemAiScriptProBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public AIScriptAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemAiScriptProBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        int v2_4;
        ((u34) p7).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.b;
        v0_1.tvTitle.setText(((u34) p7).h());
        v0_1.tvIcon.setImageResource(((u34) p7).c());
        android.widget.TextView v3_0 = 8;
        if (!((u34) p7).k()) {
            v2_4 = 8;
        } else {
            v2_4 = 0;
        }
        v0_1.ibNext.setVisibility(v2_4);
        p v1_4 = v0_1.mSwitch;
        if (((u34) p7).g() != null) {
            android.widget.TextView v3_2;
            int v2_6 = v0_1.mSwitch;
            android.widget.TextView v3_1 = ((u34) p7).g();
            if (v3_1 == null) {
                v3_2 = 0;
            } else {
                v3_2 = v3_1.booleanValue();
            }
            v2_6.setChecked(v3_2);
            v3_0 = 0;
        }
        v1_4.setVisibility(v3_0);
        v0_1.tvValue.setText(((u34) p7).i());
        p v1_7 = ((u34) p7).h();
        int v2_8 = this.a;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, v2_8.getContext().getString(com.yunke.lib_common.R$string.prompt))) {
            android.widget.TextView v3_8 = v0_1.tvValue;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, v2_8.getContext().getString(com.yunke.lib_common.R$string.associated_knowledge_base))) {
                v3_8.setTextColor(v2_8.getContext().getColor(com.yunke.lib_common.R$color.color_ADBACC));
            } else {
                v3_8.setTextColor(v2_8.getContext().getColor(com.yunke.lib_common.R$color.color_ADBACC));
            }
        } else {
            android.widget.TextView v3_11 = v0_1.tvValue;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p7).i(), v2_8.getContext().getString(com.yunke.lib_common.R$string.full_screen))) {
                v3_11.setTextColor(v2_8.getContext().getColor(com.yunke.lib_common.R$color.color_ADBACC));
            } else {
                v3_11.setTextColor(v2_8.getContext().getColor(com.yunke.lib_common.R$color.app_theme_color));
                int v2_14 = v2_8.getContext();
                v2_14.getClass();
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v2_14, v0_1.tvValue, ep3.ic_script_full);
            }
        }
        p v1_0 = v0_1.mSwitch;
        if (v1_0 != null) {
            v1_0.setOnClickListener(new p(this, p8, ((u34) p7), 0));
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = v0_1.rootView;
        if (v0_0 != null) {
            v0_0.setOnClickListener(new p(this, p8, ((u34) p7), 1));
        }
        return;
    }
}
