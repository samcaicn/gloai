package com.yunke.aioutbound.view.setting.adapter;
public final class SettingListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemSettingListBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public SettingListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSettingListBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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
        ((c44) p2).getClass();
        com.yunke.aioutbound.view.setting.adapter.SettingAdapter v3_1 = new com.yunke.aioutbound.view.setting.adapter.SettingAdapter(this.b);
        v3_1.setList(((c44) p2).a());
        this.a.recyclerView.setAdapter(v3_1);
        return;
    }
}
