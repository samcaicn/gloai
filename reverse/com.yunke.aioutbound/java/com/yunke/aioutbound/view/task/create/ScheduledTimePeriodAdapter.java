package com.yunke.aioutbound.view.task.create;
public final class ScheduledTimePeriodAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public ScheduledTimePeriodAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final void addData(Object p2)
    {
        ((vl4) p2).getClass();
        this.getMList().add(((vl4) p2));
        this.notifyDataSetChanged();
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding v3_1 = com.yunke.aioutbound.databinding.ItemScheduledTimePeriodBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v3_1.getClass();
        return new com.yunke.aioutbound.view.task.create.ScheduledTimePeriodAdapter$ViewHolder(v3_1, this.a);
    }
}
