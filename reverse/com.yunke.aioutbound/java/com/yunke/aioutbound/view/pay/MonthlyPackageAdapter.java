package com.yunke.aioutbound.view.pay;
public final class MonthlyPackageAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final int b;

    public MonthlyPackageAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, int p2)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public synthetic MonthlyPackageAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.lib_common.R$string.minutes_per_month;
        }
        this(p1, p2);
        return;
    }

    public final int getItemViewType(int p1)
    {
        return p1;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding v0_1 = com.yunke.aioutbound.databinding.ItemRechargeMonthlyPackageBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new fp2(p3, v0_1, this.a, this.b);
    }
}
