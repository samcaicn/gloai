package com.yunke.aioutbound.view.record;
public final class AIRecordAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemAiRecord2Binding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public AIRecordAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemAiRecord2Binding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        ((o) p6).getClass();
        n v1_0 = this.a;
        int v2_0 = this.b;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(((o) p6).e(), v1_0.getContext().getString(com.yunke.lib_common.R$string.ai_call_script))) {
            v2_0.tvTitle.setText(((o) p6).e());
        } else {
            v2_0.tvTitle.setText(v1_0.getContext().getString(com.yunke.lib_common.R$string.ai_call_script_text));
        }
        v2_0.ivIcon.setImageResource(((o) p6).c());
        android.widget.TextView v3_4 = v2_0.tvRecord;
        if (!((o) p6).k()) {
            v3_4.setBackground(v1_0.getContext().getDrawable(co3.shape_theme_stroke_5));
            android.widget.TextView v3_7 = v2_0.tvRecord;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((o) p6).e(), v1_0.getContext().getString(com.yunke.lib_common.R$string.ai_call_script_text))) {
                v3_7.setText(v1_0.getContext().getString(com.yunke.lib_common.R$string.go_to_record));
            } else {
                v3_7.setText(v1_0.getContext().getString(com.yunke.lib_common.R$string.go_add_it));
            }
        } else {
            v3_4.setBackground(v1_0.getContext().getDrawable(co3.shape_theme_solid_5));
            android.widget.TextView v3_11 = v2_0.tvRecord;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((o) p6).e(), v1_0.getContext().getString(com.yunke.lib_common.R$string.ai_call_script_text))) {
                v3_11.setText(v1_0.getContext().getString(com.yunke.lib_common.R$string.recorded));
            } else {
                v3_11.setText(v1_0.getContext().getString(com.yunke.lib_common.R$string.already_added));
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_22 = v2_0.recordLayout;
        if (v0_22 != null) {
            v0_22.setOnClickListener(new n(this, p7, ((o) p6), 0));
        }
        return;
    }
}
