package com.yunke.aioutbound.view.clue;
public final class ClueDetailContactAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int c;
    public final com.yunke.aioutbound.databinding.ItemClueDetailContactBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public ClueDetailContactAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemClueDetailContactBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        ((com.yunke.module_api.bean.JingClueBean) p2).getClass();
        android.widget.ImageView v1_1 = this.a;
        v1_1.tvContactName.setText(((com.yunke.module_api.bean.JingClueBean) p2).getName());
        v1_1.tvPhone.setText(tm2.L(((com.yunke.module_api.bean.JingClueBean) p2).getCellPhone()));
        v1_1.tvPosition.setText(((com.yunke.module_api.bean.JingClueBean) p2).getPosition());
        v1_1.tvTime.setText(((com.yunke.module_api.bean.JingClueBean) p2).getCreateTime());
        v1_1.ivPhoneButton.setOnClickListener(new i(((com.yunke.module_api.bean.JingClueBean) p2), 18));
        return;
    }
}
