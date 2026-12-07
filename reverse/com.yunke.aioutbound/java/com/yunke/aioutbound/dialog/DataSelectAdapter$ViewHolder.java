package com.yunke.aioutbound.dialog;
public final class DataSelectAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemDataSelectBinding a;

    public DataSelectAdapter$ViewHolder(com.yunke.aioutbound.databinding.ItemDataSelectBinding p1)
    {
        p1.getClass();
        super(p1);
        super.a = p1;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        int v2_2;
        ((com.yunke.aioutbound.bean.DataSelectBean) p2).getClass();
        android.widget.ImageView v1_1 = this.a;
        v1_1.tvName.setText(((com.yunke.aioutbound.bean.DataSelectBean) p2).getName());
        if (!((com.yunke.aioutbound.bean.DataSelectBean) p2).isSelect()) {
            v2_2 = 8;
        } else {
            v2_2 = 0;
        }
        v1_1.ivSelect.setVisibility(v2_2);
        return;
    }
}
