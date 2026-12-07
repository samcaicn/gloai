package com.yunke.aioutbound.view.main.task;
public final class StatisticsAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemStatisticsBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public StatisticsAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemStatisticsBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p5, int p6)
    {
        ((com.yunke.module_api.bean.StatisticsDataBean) p5).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        v0_1.tvTitle.setText(((com.yunke.module_api.bean.StatisticsDataBean) p5).getTitle());
        v0_1.tvCount.setText(((com.yunke.module_api.bean.StatisticsDataBean) p5).getNumber());
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v0_1.getRoot(), new ls0(this, p6, ((com.yunke.module_api.bean.StatisticsDataBean) p5), 6));
        return;
    }
}
