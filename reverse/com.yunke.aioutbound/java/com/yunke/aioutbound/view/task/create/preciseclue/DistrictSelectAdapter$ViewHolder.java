package com.yunke.aioutbound.view.task.create.preciseclue;
public final class DistrictSelectAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int c;
    public final com.yunke.aioutbound.databinding.ItemDistrictSelectBinding a;
    public final synthetic com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter b;

    public DistrictSelectAdapter$ViewHolder(com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter p1, com.yunke.aioutbound.databinding.ItemDistrictSelectBinding p2)
    {
        p2.getClass();
        this.b = p1;
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p5, int p6)
    {
        ((a61) p5).getClass();
        com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter v1 = this.b;
        androidx.constraintlayout.widget.ConstraintLayout v4_3 = this.a;
        if (!(((a61) p5) instanceof y51)) {
            if (!(((a61) p5) instanceof z51)) {
                wq1.q();
                return;
            } else {
                boolean v2_2 = ((z51) ((a61) p5)).a;
                v4_3.tvName.setText(v2_2.c);
                v4_3.cbDistrict.setChecked(v1.b.contains(v2_2.a));
                v4_3.cbDistrict.setVisibility(0);
                v4_3.getRoot().setOnClickListener(new m9(25, v1, ((a61) p5)));
                return;
            }
        } else {
            v4_3.tvName.setText(v4_3.getRoot().getContext().getString(com.yunke.lib_common.R$string.all));
            v4_3.cbDistrict.setChecked(com.yunke.aioutbound.view.task.create.preciseclue.DistrictSelectAdapter.f(v1));
            v4_3.cbDistrict.setVisibility(0);
            v4_3.getRoot().setOnClickListener(new t01(v1, 2));
            return;
        }
    }
}
