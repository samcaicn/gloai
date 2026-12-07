package com.yunke.aioutbound.view.task;
public final class ProgressDataAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public ProgressDataAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemProgressDataBinding v3_1 = com.yunke.aioutbound.databinding.ItemProgressDataBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v3_1.getClass();
        return new com.yunke.aioutbound.view.task.ProgressDataAdapter$ViewHolder(v3_1, this.a);
    }
}
