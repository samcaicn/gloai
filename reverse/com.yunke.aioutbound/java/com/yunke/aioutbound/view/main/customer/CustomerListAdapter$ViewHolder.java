package com.yunke.aioutbound.view.main.customer;
public final class CustomerListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemCustomerBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public boolean d;
    public String e;

    public CustomerListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCustomerBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.e = "";
        return;
    }

    public final void bindData(Object p9, int p10)
    {
        int v2_2;
        ((com.yunke.module_api.bean.CustomerListBean) p9).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.b;
        lw0 v1_10 = v0_1.cbSelect;
        int v3_0 = 8;
        if (!this.d) {
            v2_2 = 8;
        } else {
            v1_10.setChecked(((com.yunke.module_api.bean.CustomerListBean) p9).isCheck());
            v2_2 = 0;
        }
        int v2_13;
        v1_10.setVisibility(v2_2);
        v0_1.tvName.setText(((com.yunke.module_api.bean.CustomerListBean) p9).getCustomerName());
        lw0 v1_9 = v0_1.tvPersonnel;
        int v2_11 = ((com.yunke.module_api.bean.CustomerListBean) p9).getCompany();
        if ((v2_11 == 0) || (v2_11.length() <= 0)) {
            v2_13 = 8;
        } else {
            int v2_14 = ((com.yunke.module_api.bean.CustomerListBean) p9).getPosition();
            if ((v2_14 == 0) || (v2_14.length() <= 0)) {
                v0_1.tvPersonnel.setText(((com.yunke.module_api.bean.CustomerListBean) p9).getCompany());
            } else {
                int v2_17 = v0_1.tvPersonnel;
                Object[] v5_6 = ((com.yunke.module_api.bean.CustomerListBean) p9).getCompany();
                String v6_1 = ((com.yunke.module_api.bean.CustomerListBean) p9).getPosition();
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append(v5_6);
                v7_1.append("/");
                v7_1.append(v6_1);
                v2_17.setText(v7_1.toString());
            }
            v2_13 = 0;
        }
        v1_9.setVisibility(v2_13);
        lw0 v1_11 = this.e;
        int v2_19 = this.a;
        String v6_0 = "";
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_11, v2_19.getContext().getString(com.yunke.lib_common.R$string.new_customers_added_in_seven_days))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_11, v2_19.getContext().getString(com.yunke.lib_common.R$string.reservation_customer))) {
                lw0 v1_13 = ((com.yunke.module_api.bean.CustomerListBean) p9).getLastToSeaTime();
                if ((v1_13 != null) && (v1_13.length() > 0)) {
                    v6_0 = v2_19.getContext().getString(com.yunke.lib_common.R$string.last_to_sea_time, new Object[] {String.valueOf(((com.yunke.module_api.bean.CustomerListBean) p9).getLastToSeaTime())}));
                }
            } else {
                lw0 v1_16 = ((com.yunke.module_api.bean.CustomerListBean) p9).getBookingTime();
                if ((v1_16 != null) && (v1_16.length() > 0)) {
                    v6_0 = v2_19.getContext().getString(com.yunke.lib_common.R$string.booking_time, new Object[] {String.valueOf(((com.yunke.module_api.bean.CustomerListBean) p9).getBookingTime())}));
                }
            }
        } else {
            lw0 v1_0 = ((com.yunke.module_api.bean.CustomerListBean) p9).getCreatedTime();
            if ((v1_0 != null) && (v1_0.length() > 0)) {
                v6_0 = v2_19.getContext().getString(com.yunke.lib_common.R$string.created_time, new Object[] {String.valueOf(((com.yunke.module_api.bean.CustomerListBean) p9).getCreatedTime())}));
            }
        }
        v6_0.getClass();
        lw0 v1_3 = v0_1.tvTime;
        if (v6_0.length() > 0) {
            v0_1.tvTime.setText(v6_0);
            v3_0 = 0;
        }
        v1_3.setVisibility(v3_0);
        lw0 v1_4 = v0_1.cbSelect;
        if (v1_4 != null) {
            v1_4.setOnClickListener(new lw0(this, p10, ((com.yunke.module_api.bean.CustomerListBean) p9), 0));
        }
        lw0 v1_5 = v0_1.ibCall;
        if (v1_5 != null) {
            v1_5.setOnClickListener(new lw0(this, p10, ((com.yunke.module_api.bean.CustomerListBean) p9), 1));
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = v0_1.rootView;
        if (v0_0 != null) {
            v0_0.setOnClickListener(new lw0(this, p10, ((com.yunke.module_api.bean.CustomerListBean) p9), 2));
        }
        return;
    }
}
