package com.yunke.aioutbound.view.pay;
public final class PersonalRechargeAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public PersonalRechargeAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final int getItemViewType(int p1)
    {
        return p1;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemPersonalRechargeBinding v0_1 = com.yunke.aioutbound.databinding.ItemPersonalRechargeBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new na3(p3, v0_1, this.a);
    }
}
