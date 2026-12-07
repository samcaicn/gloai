package com.yunke.aioutbound.view.window.adapter;
public final class TimeSortAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTimeSortTitleBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public TimeSortAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTimeSortTitleBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        ((hc4) p3).getClass();
        p4 = this.a;
        p4.tvTitle.setText(((hc4) p3).b());
        com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter v0_2 = new com.yunke.aioutbound.view.window.adapter.TaskFilterAdapter();
        v0_2.setList(((hc4) p3).a());
        v0_2.setOnItemClickListener(this.b);
        p4.recyclerView.setAdapter(v0_2);
        return;
    }
}
