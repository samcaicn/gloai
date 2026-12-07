package com.yunke.aioutbound.view.main.customer.create;
public final class g extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemCustomerGroupBinding a;
    public final synthetic com.yunke.aioutbound.view.main.customer.create.CustomerGroupAdapter b;

    public g(com.yunke.aioutbound.view.main.customer.create.CustomerGroupAdapter p1, com.yunke.aioutbound.databinding.ItemCustomerGroupBinding p2)
    {
        p2.getClass();
        this.b = p1;
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p4, int p5)
    {
        ((com.yunke.module_api.bean.CustomerGroupBean) p4).getClass();
        android.widget.RelativeLayout v5_1 = this.a;
        v5_1.tvGroptitle.setText(((com.yunke.module_api.bean.CustomerGroupBean) p4).getName());
        com.yunke.aioutbound.view.main.customer.create.CustomerGroupAdapter v3_1 = this.b;
        v5_1.rlZhengxu.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.CustomerGroupBean) p4).getId(), v3_1.a));
        v5_1.getRoot().setOnClickListener(new com.yunke.aioutbound.view.main.customer.create.c(1, v3_1, ((com.yunke.module_api.bean.CustomerGroupBean) p4)));
        return;
    }
}
