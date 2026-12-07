package com.yunke.aioutbound.view.task.create;
public final class ClueFlowAdapter$ParentViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemClueFlowParentBinding a;
    public final boolean b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public ClueFlowAdapter$ParentViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemClueFlowParentBinding p2, boolean p3, com.yunke.lib_common.listener.OnItemClickListener p4)
    {
        p2.getClass();
        p4.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        return;
    }

    public final void bindData(Object p8, int p9)
    {
        ((com.yunke.module_api.bean.PersonnelBean) p8).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        n v1_0 = v0_0.recyclerView;
        com.yunke.aioutbound.view.task.create.ClueFlowAdapter v2_7 = ((com.yunke.module_api.bean.PersonnelBean) p8).getMList();
        int v3_3 = 8;
        if ((v2_7 == null) || ((((java.util.Collection) v2_7).isEmpty() ^ 1) != 1)) {
            v0_0.tvText.setText(((com.yunke.module_api.bean.PersonnelBean) p8).getName());
        } else {
            int v5_1;
            com.yunke.aioutbound.view.task.create.ClueFlowAdapter v2_3 = v0_0.tvText;
            boolean v4_2 = ((com.yunke.module_api.bean.PersonnelBean) p8).getName();
            int v5_0 = ((com.yunke.module_api.bean.PersonnelBean) p8).getMList();
            if (v5_0 == 0) {
                v5_1 = 0;
            } else {
                v5_1 = Integer.valueOf(v5_0.size());
            }
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v4_2);
            v6_1.append(" (");
            v6_1.append(v5_1);
            v6_1.append(")");
            v2_3.setText(v6_1.toString());
            if (((com.yunke.module_api.bean.PersonnelBean) p8).isUnfold()) {
                com.yunke.aioutbound.view.task.create.ClueFlowAdapter v2_6 = new com.yunke.aioutbound.view.task.create.ClueFlowAdapter(this.c, this.b);
                int v3_1 = ((com.yunke.module_api.bean.PersonnelBean) p8).getMList();
                v3_1.getClass();
                v2_6.setList(v3_1);
                v0_0.recyclerView.setAdapter(v2_6);
                v3_3 = 0;
            }
        }
        v1_0.setVisibility(v3_3);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_0.getRoot();
        if (v0_1 != null) {
            v0_1.setOnClickListener(new n(this, p9, ((com.yunke.module_api.bean.PersonnelBean) p8), 9));
        }
        return;
    }
}
