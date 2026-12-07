package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaAuthAdapter$HeaderViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int c;
    public final com.yunke.aioutbound.databinding.ItemSeaBinding a;
    public final kotlin.jvm.functions.Function1 b;

    public SeaAuthAdapter$HeaderViewHolder(com.yunke.aioutbound.databinding.ItemSeaBinding p1, kotlin.jvm.functions.Function1 p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p1;
        super.b = p2;
        return;
    }

    public final void bindData(Object p3, int p4)
    {
        int v3_2;
        ((m14) p3).getClass();
        if (!(((m14) p3) instanceof l14)) {
            v3_2 = 0;
        } else {
            v3_2 = ((l14) ((m14) p3));
        }
        if (v3_2 != 0) {
            androidx.constraintlayout.widget.ConstraintLayout v4_2 = this.a;
            v4_2.recyclerView.setVisibility(8);
            dt1 v0_0 = v4_2.tvText;
            int v1_1 = v3_2.a.getSeaName();
            if (v1_1 == 0) {
                v1_1 = "";
            }
            v0_0.setText(v1_1);
            v4_2.getRoot().setOnClickListener(new dt1(9, v3_2, this));
            return;
        } else {
            return;
        }
    }
}
