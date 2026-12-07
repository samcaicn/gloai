package com.yunke.aioutbound.view.main.customer;
public final class CustomerAdapter extends com.yunke.module_base.view.adapter.CeilingAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public CustomerAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final int getItemViewType(int p1)
    {
        if (ns0.$EnumSwitchMapping$0[((com.yunke.aioutbound.bean.CustomerTypeBean) this.getList().get(p1)).getType().ordinal()] != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public final String getTitle(int p1)
    {
        return ((com.yunke.aioutbound.bean.CustomerTypeBean) this.getList().get(p1)).getTitle();
    }

    public final boolean isItemHeader(int p2)
    {
        if (p2 >= this.getList().size()) {
            return 0;
        } else {
            return ((com.yunke.aioutbound.bean.CustomerTypeBean) this.getList().get(p2)).isTitle();
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.lib_common.listener.OnItemClickListener v2_1 = this.a;
        if (p4 != 1) {
            com.yunke.aioutbound.databinding.ItemCustomerBinding v0_1 = com.yunke.aioutbound.databinding.ItemCustomerBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
            v0_1.getClass();
            return new com.yunke.aioutbound.view.main.customer.CustomerAdapter$ViewHolder(p3, v0_1, v2_1);
        } else {
            com.yunke.aioutbound.databinding.ItemCustomerBinding v0_4 = com.yunke.aioutbound.databinding.ItemCustomerTopBinding.inflate(android.view.LayoutInflater.from(p3.getContext()), p3, 0);
            v0_4.getClass();
            return new com.yunke.aioutbound.view.main.customer.CustomerAdapter$TopViewHolder(p3, v0_4, v2_1);
        }
    }
}
