package com.yunke.aioutbound.view.task.select;
public final class SelectCustomerAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemSelectCustomerBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public boolean c;

    public SelectCustomerAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSelectCustomerBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        boolean v4_0;
        ((com.yunke.module_api.bean.CustomersBean) p6).getClass();
        android.widget.CheckBox v0_0 = this.a;
        v0_0.tvName.setText(((com.yunke.module_api.bean.CustomersBean) p6).getCustomerName());
        v0_0.tvNumber.setText(((com.yunke.module_api.bean.CustomersBean) p6).getCellPhone());
        int v2_0 = 0;
        if (p7 != 0) {
            v4_0 = 0;
        } else {
            v4_0 = 8;
        }
        v0_0.lineView.setVisibility(v4_0);
        s04 v1_1 = v0_0.cbSelect;
        if (!this.c) {
            v2_0 = 8;
        } else {
            v1_1.setChecked(((com.yunke.module_api.bean.CustomersBean) p6).isCheck());
        }
        v1_1.setVisibility(v2_0);
        android.widget.CheckBox v0_1 = v0_0.cbSelect;
        if (v0_1 != null) {
            v0_1.setOnClickListener(new s04(this, p7, ((com.yunke.module_api.bean.CustomersBean) p6), 1));
        }
        return;
    }
}
