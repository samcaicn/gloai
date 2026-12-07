package com.yunke.aioutbound.view.main.model;
public final class ManagePersonalScriptAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;

    public ManagePersonalScriptAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemManagePersonalScriptBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        ((com.yunke.module_api.bean.ScriptListApiBean) p6).getClass();
        android.widget.CheckBox v0_0 = this.a;
        v0_0.tvTitle.setText(((com.yunke.module_api.bean.ScriptListApiBean) p6).getName());
        v0_0.cbSelect.setChecked(((com.yunke.module_api.bean.ScriptListApiBean) p6).isCheck());
        n v1_0 = v0_0.tvUse;
        android.widget.CheckBox v3 = v0_0.cbSelect;
        int v4 = 0;
        if (!((com.yunke.module_api.bean.ScriptListApiBean) p6).isSelect()) {
            v3.setVisibility(0);
            v4 = 8;
        } else {
            v3.setVisibility(4);
        }
        v1_0.setVisibility(v4);
        v0_0.cbSelect.setOnClickListener(new n(this, p7, ((com.yunke.module_api.bean.ScriptListApiBean) p6), 20));
        return;
    }
}
