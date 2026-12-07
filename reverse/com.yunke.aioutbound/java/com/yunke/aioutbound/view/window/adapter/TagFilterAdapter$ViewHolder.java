package com.yunke.aioutbound.view.window.adapter;
public final class TagFilterAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTagFilterBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public TagFilterAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTagFilterBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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
        ((com.yunke.aioutbound.bean.TagFilterBean) p4).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        v0_1.tvName.setText(((com.yunke.aioutbound.bean.TagFilterBean) p4).getText());
        int v2_2 = v0_1.cbSelect;
        if (!((com.yunke.aioutbound.bean.TagFilterBean) p4).isSelect()) {
            v2_2.setImageResource(co3.shape_check_n_s);
        } else {
            v2_2.setImageResource(ep3.ic_task_filter_check);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = v0_1.getRoot();
        if (v0_0 != null) {
            v0_0.setOnClickListener(new s04(this, p5, ((com.yunke.aioutbound.bean.TagFilterBean) p4), 6));
        }
        return;
    }
}
