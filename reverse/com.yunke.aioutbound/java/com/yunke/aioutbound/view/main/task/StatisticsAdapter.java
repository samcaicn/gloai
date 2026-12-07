package com.yunke.aioutbound.view.main.task;
public final class StatisticsAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public StatisticsAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemStatisticsBinding v0_2 = com.yunke.aioutbound.databinding.ItemStatisticsBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
        v0_2.getClass();
        return new com.yunke.aioutbound.view.main.task.StatisticsAdapter$ViewHolder(p3, v0_2, this.a);
    }
}
