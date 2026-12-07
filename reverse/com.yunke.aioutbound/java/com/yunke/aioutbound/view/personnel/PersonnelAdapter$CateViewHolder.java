package com.yunke.aioutbound.view.personnel;
public final class PersonnelAdapter$CateViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemPseronnelCateBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public PersonnelAdapter$CateViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemPseronnelCateBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p4, int p5)
    {
        ((com.yunke.module_api.bean.PersonnelBean) p4).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        v0_0.tvName.setText(((com.yunke.module_api.bean.PersonnelBean) p4).getName());
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = v0_0.getRoot();
        if (v0_1 != null) {
            v0_1.setOnClickListener(new n(this, p5, ((com.yunke.module_api.bean.PersonnelBean) p4), 24));
        }
        return;
    }
}
