package com.yunke.aioutbound.view.record;
public final class AIRecordTagAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public AIRecordTagAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p4, int p5)
    {
        ((o) p4).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        v0_0.tvTag.setText(((o) p4).e());
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_0.scriptLayout;
        if (v0_1 != null) {
            v0_1.setOnClickListener(new n(this, p5, ((o) p4), 1));
        }
        return;
    }
}
