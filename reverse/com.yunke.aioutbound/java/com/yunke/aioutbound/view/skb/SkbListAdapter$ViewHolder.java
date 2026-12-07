package com.yunke.aioutbound.view.skb;
public final class SkbListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemSkbCompanyBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.aioutbound.view.skb.SkbListAdapter c;

    public SkbListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSkbCompanyBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.aioutbound.view.skb.SkbListAdapter p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        ((com.yunke.module_api.bean.SkbCompanyBean) p7).getClass();
        wg0 v0_0 = this.a;
        v0_0.tvCompanyName.setText(((com.yunke.module_api.bean.SkbCompanyBean) p7).getName());
        int v1_9 = v0_0.tvContactCount;
        s04 v2_14 = ((com.yunke.module_api.bean.SkbCompanyBean) p7).getClueCount();
        int v3_1 = new StringBuilder("联系方式：");
        v3_1.append(v2_14);
        v3_1.append("条");
        v1_9.setText(v3_1.toString());
        int v1_0 = v0_0.tvLegalPerson;
        s04 v2_2 = ((com.yunke.module_api.bean.SkbCompanyBean) p7).getLegalPerson();
        int v3_3 = new StringBuilder("法人: ");
        v3_3.append(v2_2);
        v3_3.append(" ｜");
        v1_0.setText(v3_3.toString());
        v0_0.tvIndustry.setText(((com.yunke.module_api.bean.SkbCompanyBean) p7).getProfession());
        int v1_3 = v0_0.tvRegCapital;
        int v3_6 = ((com.yunke.module_api.bean.SkbCompanyBean) p7).getRegisteredCapital();
        String v4_3 = new StringBuilder("注册资本: ");
        v4_3.append(v3_6);
        v4_3.append(" ｜");
        v1_3.setText(v4_3.toString());
        v0_0.tvRegAddress.setText(((com.yunke.module_api.bean.SkbCompanyBean) p7).getRegAddress());
        int v1_5 = v0_0.tvCreateTime;
        s04 v2_7 = ((com.yunke.module_api.bean.SkbCompanyBean) p7).getCreateTime();
        int v3_8 = new StringBuilder("领取时间: ");
        v3_8.append(v2_7);
        v1_5.setText(v3_8.toString());
        int v1_6 = this.c;
        int v3_9 = v0_0.cbSelect;
        if (!v1_6.f) {
            v3_9.setVisibility(8);
            v0_0.rootView.setOnClickListener(new s04(this, p8, ((com.yunke.module_api.bean.SkbCompanyBean) p7), 5));
            v0_0.rootView.setOnLongClickListener(new wg0(6, this, ((com.yunke.module_api.bean.SkbCompanyBean) p7)));
            return;
        } else {
            v3_9.setVisibility(0);
            v0_0.cbSelect.setChecked(v1_6.g.contains(((com.yunke.module_api.bean.SkbCompanyBean) p7).getId()));
            v0_0.cbSelect.setOnClickListener(new dt1(14, this, ((com.yunke.module_api.bean.SkbCompanyBean) p7)));
            v0_0.rootView.setOnClickListener(new t01(this, 21));
            return;
        }
    }
}
