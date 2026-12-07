package com.yunke.aioutbound.view.main.customer;
public final class CustomerAdapter$TopViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemCustomerTopBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public CustomerAdapter$TopViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCustomerTopBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p5, int p6)
    {
        int v2_0;
        ((com.yunke.aioutbound.bean.CustomerTypeBean) p5).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        com.yunke.lib_common.listener.ViewClick v1_4 = v0_0.tvContent;
        int v2_5 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p5).getCustomerTop();
        ls0 v3_0 = 0;
        if (v2_5 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = v2_5.getContent();
        }
        com.yunke.lib_common.listener.ViewClick v1_1;
        v1_4.setText(v2_0);
        com.yunke.lib_common.listener.ViewClick v1_0 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p5).getCustomerTop();
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = Integer.valueOf(v1_0.getIcon());
        }
        if (v1_1 != null) {
            com.yunke.lib_common.listener.ViewClick v1_3 = v0_0.ivIcon;
            int v2_1 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p5).getCustomerTop();
            if (v2_1 != 0) {
                v3_0 = Integer.valueOf(v2_1.getIcon());
            }
            v3_0.getClass();
            v1_3.setImageResource(v3_0.intValue());
        }
        ls0 v3_1;
        if (p6 != 0) {
            v3_1 = 0;
        } else {
            v3_1 = 8;
        }
        v0_0.topLine.setVisibility(v3_1);
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v0_0.rootView, new ls0(this, p6, ((com.yunke.aioutbound.bean.CustomerTypeBean) p5), 0));
        return;
    }
}
