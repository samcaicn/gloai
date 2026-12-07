package com.yunke.aioutbound.view.personnel;
public final class PersonnelAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemPersonnelBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public PersonnelAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemPersonnelBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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
        int v2_1;
        ((com.yunke.module_api.bean.PersonnelBean) p6).getClass();
        android.widget.CheckBox v0_0 = this.a;
        v0_0.tvName.setText(((com.yunke.module_api.bean.PersonnelBean) p6).getName());
        n v1_8 = v0_0.tvMajor;
        int v2_6 = ((com.yunke.module_api.bean.PersonnelBean) p6).getMajor();
        if ((v2_6 == 0) || (v2_6.length() <= 0)) {
            v2_1 = 8;
        } else {
            v0_0.tvMajor.setText(((com.yunke.module_api.bean.PersonnelBean) p6).getMajor());
            v2_1 = 0;
        }
        v1_8.setVisibility(v2_1);
        int v2_3 = v0_0.tvHead;
        if (((com.yunke.module_api.bean.PersonnelBean) p6).getName().length() < 2) {
            v2_3.setText(((com.yunke.module_api.bean.PersonnelBean) p6).getName());
        } else {
            v2_3.setText(((com.yunke.module_api.bean.PersonnelBean) p6).getName().substring((((com.yunke.module_api.bean.PersonnelBean) p6).getName().length() - 2), ((com.yunke.module_api.bean.PersonnelBean) p6).getName().length()));
        }
        android.widget.CheckBox v0_1 = v0_0.cbSelect;
        if (v0_1 != null) {
            v0_1.setOnClickListener(new n(this, p7, ((com.yunke.module_api.bean.PersonnelBean) p6), 25));
        }
        return;
    }
}
