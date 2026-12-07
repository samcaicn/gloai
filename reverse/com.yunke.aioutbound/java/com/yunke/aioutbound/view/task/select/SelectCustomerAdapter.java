package com.yunke.aioutbound.view.task.select;
public final class SelectCustomerAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public boolean b;

    public SelectCustomerAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder) p1), p2);
        return;
    }

    public final void onBindViewHolder(com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p3, int p4)
    {
        p3.getClass();
        ((com.yunke.aioutbound.view.task.select.SelectCustomerAdapter$ViewHolder) p3).c = this.b;
        super.onBindViewHolder(p3, p4);
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemSelectCustomerBinding v0_1 = com.yunke.aioutbound.databinding.ItemSelectCustomerBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.task.select.SelectCustomerAdapter$ViewHolder(p3, v0_1, this.a);
    }
}
