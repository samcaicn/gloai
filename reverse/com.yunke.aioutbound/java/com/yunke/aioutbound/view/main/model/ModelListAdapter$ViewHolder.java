package com.yunke.aioutbound.view.main.model;
public final class ModelListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemModelBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public ModelListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemModelBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        ls0 v2_0;
        ((ym2) p6).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.b;
        com.yunke.lib_common.listener.ViewClick v1_2 = v0_0.tvTitle;
        ls0 v2_6 = ((ym2) p6).a();
        int v3_0 = 0;
        if (v2_6 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v2_6.h();
        }
        v1_2.setText(v2_0);
        com.yunke.lib_common.listener.ViewClick v1_0 = v0_0.tvValue;
        ls0 v2_1 = ((ym2) p6).a();
        if (v2_1 != null) {
            v3_0 = v2_1.i();
        }
        int v4_1;
        v1_0.setText(v3_0);
        ls0 v2_3 = this.a.getContext();
        v2_3.getClass();
        int v3_1 = v0_0.tvTitle;
        int v4_0 = ((ym2) p6).a();
        if (v4_0 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = v4_0.c();
        }
        com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v2_3, v3_1, v4_1);
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v0_0.rootView, new ls0(this, p7, ((ym2) p6), 3));
        return;
    }
}
