package com.yunke.aioutbound.view.record.list;
public final class RecordListAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final int b;

    public RecordListAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemRecordListBinding v0_2 = com.yunke.aioutbound.databinding.ItemRecordListBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
        v0_2.getClass();
        return new com.yunke.aioutbound.view.record.list.RecordListAdapter$ViewHolder(p3, v0_2, this.a, this.b);
    }
}
