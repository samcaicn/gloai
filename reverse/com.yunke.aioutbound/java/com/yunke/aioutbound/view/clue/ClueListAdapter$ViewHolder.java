package com.yunke.aioutbound.view.clue;
public final class ClueListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemClueBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.aioutbound.view.clue.ClueListAdapter c;

    public ClueListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemClueBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.aioutbound.view.clue.ClueListAdapter p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        ((com.yunke.module_api.bean.JingCompanyBean) p6).getClass();
        wg0 v0_0 = this.a;
        v0_0.tvCompanyName.setText(((com.yunke.module_api.bean.JingCompanyBean) p6).getName());
        int v1_11 = v0_0.tvContactCount;
        n v2_11 = ((com.yunke.module_api.bean.JingCompanyBean) p6).getClueCount();
        android.widget.CheckBox v3_1 = new StringBuilder("联系方式：");
        v3_1.append(v2_11);
        v3_1.append("条");
        v1_11.setText(v3_1.toString());
        int v1_0 = v0_0.tvLegalPerson;
        n v2_2 = ((com.yunke.module_api.bean.JingCompanyBean) p6).getLegalPerson();
        android.widget.CheckBox v3_3 = new StringBuilder("法人: ");
        v3_3.append(v2_2);
        v3_3.append(" ｜");
        v1_0.setText(v3_3.toString());
        v0_0.tvIndustry.setText(((com.yunke.module_api.bean.JingCompanyBean) p6).getProfession());
        int v1_3 = this.c;
        android.widget.CheckBox v3_4 = v0_0.cbSelect;
        if (!v1_3.f) {
            v3_4.setVisibility(8);
            v0_0.rootView.setOnClickListener(new n(this, p7, ((com.yunke.module_api.bean.JingCompanyBean) p6), 12));
            v0_0.rootView.setOnLongClickListener(new wg0(2, this, ((com.yunke.module_api.bean.JingCompanyBean) p6)));
            return;
        } else {
            v3_4.setVisibility(0);
            v0_0.cbSelect.setChecked(v1_3.g.contains(((com.yunke.module_api.bean.JingCompanyBean) p6).getId()));
            v0_0.cbSelect.setOnClickListener(new m9(12, this, ((com.yunke.module_api.bean.JingCompanyBean) p6)));
            v0_0.rootView.setOnClickListener(new i(this, 22));
            return;
        }
    }
}
