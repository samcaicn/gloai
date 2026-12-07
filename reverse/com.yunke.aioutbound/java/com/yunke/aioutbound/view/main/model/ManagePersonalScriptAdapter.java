package com.yunke.aioutbound.view.main.model;
public final class ManagePersonalScriptAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public ManagePersonalScriptAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        this.a = p1;
        return;
    }

    public final bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder) p1), p2);
        return;
    }

    public final void onBindViewHolder(com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder p2, int p3)
    {
        p2.getClass();
        ((com.yunke.aioutbound.view.main.model.ManagePersonalScriptAdapter$ViewHolder) p2).getClass();
        super.onBindViewHolder(p2, p3);
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding v0_1 = com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.main.model.ManagePersonalScriptAdapter$ViewHolder(p3, v0_1, this.a);
    }
}
