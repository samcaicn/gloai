package com.yunke.aioutbound.view.task.create;
public final class ClueSwitchAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemClueSwitchBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public ClueSwitchAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemClueSwitchBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p13, int p14)
    {
        ei0 v2_0;
        ((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getClass();
        android.widget.TextView v0_0 = this.b;
        v0_0.tvTitle.setText(((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getTitle());
        int v3_0 = 8;
        if (!((com.yunke.aioutbound.bean.ClueSwitchBean) p13).isNoAllocateAllowed()) {
            v2_0 = 8;
        } else {
            v2_0 = 0;
        }
        int v8_1;
        v0_0.tvNoAllocate.setVisibility(v2_0);
        com.yunke.lib_common.listener.ViewClick v1_1 = this.a.getContext();
        ei0 v2_1 = ep3.ic_select_p;
        int v5_0 = ep3.ic_select_n;
        com.yunke.lib_common.text.TextViewUtil v6 = com.yunke.lib_common.text.TextViewUtil.INSTANCE;
        v1_1.getClass();
        if (((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getSeasType() != com.yunke.aioutbound.bean.SeasTypeEnum.NO_ALLOCATE.getType()) {
            v8_1 = v5_0;
        } else {
            v8_1 = v2_1;
        }
        int v8_3;
        v6.setTextLeftImage(v1_1, v0_0.tvNoAllocate, v8_1);
        com.yunke.aioutbound.bean.SeasTypeEnum v9_2 = com.yunke.aioutbound.bean.SeasTypeEnum.EMPLOYEES;
        if (((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getSeasType() != v9_2.getType()) {
            v8_3 = v5_0;
        } else {
            v8_3 = v2_1;
        }
        v6.setTextLeftImage(v1_1, v0_0.tvEmployees, v8_3);
        com.yunke.aioutbound.bean.SeasTypeEnum v10_1 = com.yunke.aioutbound.bean.SeasTypeEnum.HIGH_SEAS;
        if (((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getSeasType() != v10_1.getType()) {
            v2_1 = v5_0;
        }
        com.yunke.lib_common.listener.ViewClick v1_5;
        v6.setTextLeftImage(v1_1, v0_0.tvHighSeas, v2_1);
        if ((((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getSeasType() != v9_2.getType()) && (((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getSeasType() != v10_1.getType())) {
            v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        if (v1_5 != null) {
            v3_0 = 0;
        }
        v0_0.tvName.setVisibility(v3_0);
        v0_0.tvName.setText(((com.yunke.aioutbound.bean.ClueSwitchBean) p13).getText());
        com.yunke.lib_common.listener.ViewClick v1_8 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v1_8.setOnTouchListener(v0_0.tvNoAllocate, new ei0(this, p14, ((com.yunke.aioutbound.bean.ClueSwitchBean) p13), 0));
        v1_8.setOnTouchListener(v0_0.tvEmployees, new ei0(this, p14, ((com.yunke.aioutbound.bean.ClueSwitchBean) p13), 1));
        v1_8.setOnTouchListener(v0_0.tvHighSeas, new ei0(this, p14, ((com.yunke.aioutbound.bean.ClueSwitchBean) p13), 2));
        v1_8.setOnTouchListener(v0_0.tvName, new ei0(this, p14, ((com.yunke.aioutbound.bean.ClueSwitchBean) p13), 3));
        return;
    }
}
