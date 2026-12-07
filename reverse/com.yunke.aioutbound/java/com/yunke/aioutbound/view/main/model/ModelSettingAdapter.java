package com.yunke.aioutbound.view.main.model;
public final class ModelSettingAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;

    public ModelSettingAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        this.a = p1;
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        p3.getClass();
        com.yunke.aioutbound.databinding.ItemModelSettingBinding v0_1 = com.yunke.aioutbound.databinding.ItemModelSettingBinding.inflate(this.getLayoutInflater(p3), p3, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.main.model.ModelSettingAdapter$ViewHolder(p3, v0_1, this.a);
    }
}
