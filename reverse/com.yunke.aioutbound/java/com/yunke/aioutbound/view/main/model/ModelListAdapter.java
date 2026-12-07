package com.yunke.aioutbound.view.main.model;
public final class ModelListAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public ModelListAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final int getItemViewType(int p1)
    {
        return ((ym2) this.getMList().get(p1)).b();
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p4, int p5)
    {
        p4.getClass();
        com.yunke.lib_common.listener.OnItemClickListener v0 = this.a;
        if (p5 != null) {
            com.yunke.aioutbound.databinding.ItemModelListBinding v1_1 = com.yunke.aioutbound.databinding.ItemModelListBinding.inflate(this.getLayoutInflater(p4), p4, 0);
            v1_1.getClass();
            return new com.yunke.aioutbound.view.main.model.ModelListAdapter$ListViewHolder(p4, v1_1, v0, this);
        } else {
            com.yunke.aioutbound.databinding.ItemModelBinding v3_2 = com.yunke.aioutbound.databinding.ItemModelBinding.inflate(this.getLayoutInflater(p4), p4, 0);
            v3_2.getClass();
            return new com.yunke.aioutbound.view.main.model.ModelListAdapter$ViewHolder(p4, v3_2, v0);
        }
    }
}
