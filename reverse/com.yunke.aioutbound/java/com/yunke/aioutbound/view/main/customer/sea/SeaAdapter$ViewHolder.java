package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemSeaBinding a;

    public SeaAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSeaBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p1, int p2)
    {
        ((com.yunke.module_api.bean.SeaAuthBean) p1).getClass();
        this.a.tvText.setText(((com.yunke.module_api.bean.SeaAuthBean) p1).getSeaName());
        return;
    }
}
