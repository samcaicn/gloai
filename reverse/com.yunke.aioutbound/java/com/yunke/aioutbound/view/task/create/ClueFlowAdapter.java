package com.yunke.aioutbound.view.task.create;
public final class ClueFlowAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final boolean b;

    public ClueFlowAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, boolean p2)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public final int getItemViewType(int p1)
    {
        int v0_2 = ((com.yunke.module_api.bean.PersonnelBean) this.getItem(p1));
        if ((v0_2 == 0) || (v0_2.isDept() != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p5, int p6)
    {
        p5.getClass();
        com.yunke.lib_common.listener.OnItemClickListener v1 = this.a;
        boolean v2 = this.b;
        if (p6 != 1) {
            com.yunke.aioutbound.databinding.ItemClueFlowBinding v4_1 = com.yunke.aioutbound.databinding.ItemClueFlowBinding.inflate(this.getLayoutInflater(p5), p5, 0);
            v4_1.getClass();
            return new com.yunke.aioutbound.view.task.create.ClueFlowAdapter$ViewHolder(p5, v4_1, v2, v1);
        } else {
            com.yunke.aioutbound.databinding.ItemClueFlowBinding v4_3 = com.yunke.aioutbound.databinding.ItemClueFlowParentBinding.inflate(this.getLayoutInflater(p5), p5, 0);
            v4_3.getClass();
            return new com.yunke.aioutbound.view.task.create.ClueFlowAdapter$ParentViewHolder(p5, v4_3, v2, v1);
        }
    }
}
