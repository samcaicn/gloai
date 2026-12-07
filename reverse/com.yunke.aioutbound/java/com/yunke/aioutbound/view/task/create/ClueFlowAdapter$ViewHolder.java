package com.yunke.aioutbound.view.task.create;
public final class ClueFlowAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemClueFlowBinding a;
    public final boolean b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public ClueFlowAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemClueFlowBinding p2, boolean p3, com.yunke.lib_common.listener.OnItemClickListener p4)
    {
        p2.getClass();
        p4.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        int v2_0;
        ((com.yunke.module_api.bean.PersonnelBean) p7).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        v0_0.tvName.setText(((com.yunke.module_api.bean.PersonnelBean) p7).getName());
        n v1_9 = v0_0.cbSelect;
        int v3_1 = 8;
        if (!this.b) {
            v2_0 = 8;
        } else {
            android.widget.ImageView v5 = v0_0.cbSelect;
            if (!((com.yunke.module_api.bean.PersonnelBean) p7).isSelect()) {
                v5.setImageResource(co3.shape_check_n_s);
            } else {
                v5.setImageResource(ep3.ic_task_filter_check);
            }
            v2_0 = 0;
        }
        v1_9.setVisibility(v2_0);
        n v1_0 = v0_0.tvMajor;
        int v2_4 = ((com.yunke.module_api.bean.PersonnelBean) p7).getMajor();
        if ((v2_4 != 0) && (v2_4.length() > 0)) {
            v0_0.tvMajor.setText(((com.yunke.module_api.bean.PersonnelBean) p7).getMajor());
            v3_1 = 0;
        }
        v1_0.setVisibility(v3_1);
        int v2_7 = v0_0.tvHead;
        if (((com.yunke.module_api.bean.PersonnelBean) p7).getName().length() < 2) {
            v2_7.setText(((com.yunke.module_api.bean.PersonnelBean) p7).getName());
        } else {
            v2_7.setText(((com.yunke.module_api.bean.PersonnelBean) p7).getName().substring((((com.yunke.module_api.bean.PersonnelBean) p7).getName().length() - 2), ((com.yunke.module_api.bean.PersonnelBean) p7).getName().length()));
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_0.getRoot();
        if (v0_1 != null) {
            v0_1.setOnClickListener(new n(this, p8, ((com.yunke.module_api.bean.PersonnelBean) p7), 10));
        }
        return;
    }
}
