package com.yunke.aioutbound.view.record;
public final class AIRecordAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public AIRecordAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemAiRecord2Binding v0_1 = com.yunke.aioutbound.databinding.ItemAiRecord2Binding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.record.AIRecordAdapter$ViewHolder(p3, v0_1, this.a);
    }
}
