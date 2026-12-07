package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerDetailAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public tt0 a;
    public tt0 b;
    public tt0 c;
    public tt0 d;
    public wt0 e;
    public tt0 f;
    public tt0 g;
    public tt0 h;
    public st0 i;
    public st0 j;
    public st0 k;
    public st0 l;
    public st0 m;
    public tt0 n;
    public tt0 o;

    public CustomerDetailAdapter()
    {
        return;
    }

    public static final int f(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter p0, int p1)
    {
        p0.getClass();
        return ((int) (((float) p1) * android.content.res.Resources.getSystem().getDisplayMetrics().density));
    }

    public final int getItemViewType(int p1)
    {
        int v0_10 = ((zu0) this.getMList().get(p1));
        if (!(v0_10 instanceof yu0)) {
            if (!(v0_10 instanceof xu0)) {
                if (!(v0_10 instanceof ou0)) {
                    if (!(v0_10 instanceof tu0)) {
                        if (!(v0_10 instanceof su0)) {
                            return 0;
                        } else {
                            return 5;
                        }
                    } else {
                        return 4;
                    }
                } else {
                    return 3;
                }
            } else {
                return 2;
            }
        } else {
            return 1;
        }
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p4, int p5)
    {
        p4.getClass();
        android.view.LayoutInflater v0 = this.getLayoutInflater(p4);
        if (p5 == 1) {
            com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v4_6 = com.yunke.aioutbound.databinding.ItemCustomerTimelineBinding.inflate(v0, p4, 0);
            v4_6.getClass();
            return new mu0(this, v4_6);
        } else {
            if (p5 == 2) {
                com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v4_1 = com.yunke.aioutbound.databinding.ItemCustomerDetailSectionBinding.inflate(v0, p4, 0);
                v4_1.getClass();
                return new ju0(this, v4_1);
            } else {
                if (p5 == 3) {
                    com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v4_2 = com.yunke.aioutbound.databinding.ItemCustomerDetailActionBinding.inflate(v0, p4, 0);
                    v4_2.getClass();
                    return new eu0(this, v4_2);
                } else {
                    if (p5 == 4) {
                        com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v4_3 = com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding.inflate(v0, p4, 0);
                        v4_3.getClass();
                        return new gu0(this, v4_3);
                    } else {
                        if (p5 == 5) {
                            com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v4_4 = com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding.inflate(v0, p4, 0);
                            v4_4.getClass();
                            return new fu0(this, v4_4);
                        } else {
                            com.yunke.aioutbound.databinding.ItemCustomerDetailFriendBinding v4_5 = com.yunke.aioutbound.databinding.ItemCustomerDetailRowBinding.inflate(v0, p4, 0);
                            v4_5.getClass();
                            return new iu0(this, v4_5);
                        }
                    }
                }
            }
        }
    }
}
