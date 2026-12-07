package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaAuthAdapter$CustomerViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int c;
    public final com.yunke.aioutbound.databinding.ItemClueFlowBinding a;
    public final eb3 b;

    public SeaAuthAdapter$CustomerViewHolder(com.yunke.aioutbound.databinding.ItemClueFlowBinding p1, eb3 p2)
    {
        p1.getClass();
        super(p1);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        com.yunke.module_api.bean.CustomersBean v6_2;
        ((m14) p6).getClass();
        if (!(((m14) p6) instanceof k14)) {
            v6_2 = 0;
        } else {
            v6_2 = ((k14) ((m14) p6));
        }
        if (v6_2 != null) {
            com.yunke.module_api.bean.CustomersBean v6_3 = v6_2.a;
            if (v6_3 != null) {
                android.widget.TextView v1_2;
                androidx.constraintlayout.widget.ConstraintLayout v7_2 = this.a;
                v7_2.tvName.setText(v6_3.getCustomerName());
                if (!v6_3.isCheck()) {
                    v1_2 = co3.shape_check_n_s;
                } else {
                    v1_2 = ep3.ic_task_filter_check;
                }
                android.widget.TextView v1_5;
                v7_2.cbSelect.setImageResource(v1_2);
                String v0_2 = v7_2.tvMajor;
                android.widget.TextView v1_3 = v6_3.getCellPhone();
                if ((v1_3 == null) || (v1_3.length() <= 0)) {
                    v1_5 = 8;
                } else {
                    v7_2.tvMajor.setText(v6_3.getCellPhone());
                    v1_5 = 0;
                }
                v0_2.setVisibility(v1_5);
                String v0_3 = v6_3.getCustomerName();
                if (v0_3 != null) {
                    android.widget.TextView v1_7 = v7_2.tvHead;
                    if (v0_3.length() >= 2) {
                        v0_3 = v0_3.substring((v0_3.length() - 2), v0_3.length());
                    }
                    v1_7.setText(v0_3);
                }
                v7_2.getRoot().setOnClickListener(new dt1(8, v6_3, this));
            }
        }
        return;
    }
}
