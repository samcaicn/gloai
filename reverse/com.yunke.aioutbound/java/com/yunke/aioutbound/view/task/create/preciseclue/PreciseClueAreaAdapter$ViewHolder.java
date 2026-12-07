package com.yunke.aioutbound.view.task.create.preciseclue;
public final class PreciseClueAreaAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public PreciseClueAreaAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding p2, cs2 p3)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p4, int p5)
    {
        ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p4).getClass();
        android.widget.ImageButton v0_0 = this.a;
        v0_0.tvArea.setText(((com.yunke.aioutbound.bean.PreciseClueAreaBean) p4).getDisplayName());
        v0_0.ivDelete.setOnClickListener(new n(this, p5, ((com.yunke.aioutbound.bean.PreciseClueAreaBean) p4), 26));
        return;
    }
}
