package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaAuthAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final kotlin.jvm.functions.Function1 a;

    public SeaAuthAdapter(kotlin.jvm.functions.Function1 p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final int getItemViewType(int p1)
    {
        int v0_6 = ((m14) this.getMList().get(p1));
        if (!(v0_6 instanceof l14)) {
            if (!(v0_6 instanceof k14)) {
                wq1.q();
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        eb3 v0_1 = this.getLayoutInflater(p3);
        if (p4 != null) {
            com.yunke.aioutbound.databinding.ItemClueFlowBinding v3_2 = com.yunke.aioutbound.databinding.ItemClueFlowBinding.inflate(v0_1, p3, 0);
            v3_2.getClass();
            return new com.yunke.aioutbound.view.main.customer.sea.SeaAuthAdapter$CustomerViewHolder(v3_2, new eb3(this, 8));
        } else {
            com.yunke.aioutbound.databinding.ItemClueFlowBinding v3_1 = com.yunke.aioutbound.databinding.ItemSeaBinding.inflate(v0_1, p3, 0);
            v3_1.getClass();
            return new com.yunke.aioutbound.view.main.customer.sea.SeaAuthAdapter$HeaderViewHolder(v3_1, this.a);
        }
    }
}
