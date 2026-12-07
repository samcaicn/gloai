package com.yunke.aioutbound.view.pay;
public final class MonthlySubscriptionAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {

    public MonthlySubscriptionAdapter()
    {
        return;
    }

    public final int getItemViewType(int p1)
    {
        int v0_6 = ((lp2) this.getMList().get(p1));
        if (!(v0_6 instanceof jp2)) {
            if (!(v0_6 instanceof kp2)) {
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
        if (p4 != 1) {
            com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding v2_4 = com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding.inflate(this.getLayoutInflater(p3), p3, 0);
            v2_4.getClass();
            return new ip2(v2_4);
        } else {
            com.yunke.aioutbound.databinding.ItemMonthlySubscriptionBinding v2_2 = com.yunke.aioutbound.databinding.ItemMonthlyExpiredGroupHeaderBinding.inflate(this.getLayoutInflater(p3), p3, 0);
            v2_2.getClass();
            return new gp2(v2_2);
        }
    }
}
