package com.yunke.aioutbound.view.personnel;
public final class PersonnelAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public PersonnelAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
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

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p4, int p5)
    {
        p4.getClass();
        com.yunke.lib_common.listener.OnItemClickListener v1 = this.a;
        if (p5 != 1) {
            com.yunke.aioutbound.databinding.ItemPersonnelBinding v3_4 = com.yunke.aioutbound.databinding.ItemPersonnelBinding.inflate(this.getLayoutInflater(p4), p4, 0);
            v3_4.getClass();
            return new com.yunke.aioutbound.view.personnel.PersonnelAdapter$ViewHolder(p4, v3_4, v1);
        } else {
            com.yunke.aioutbound.databinding.ItemPersonnelBinding v3_2 = com.yunke.aioutbound.databinding.ItemPseronnelCateBinding.inflate(this.getLayoutInflater(p4), p4, 0);
            v3_2.getClass();
            return new com.yunke.aioutbound.view.personnel.PersonnelAdapter$CateViewHolder(p4, v3_2, v1);
        }
    }
}
