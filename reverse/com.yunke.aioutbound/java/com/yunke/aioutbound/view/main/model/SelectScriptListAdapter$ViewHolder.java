package com.yunke.aioutbound.view.main.model;
public final class SelectScriptListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemSelectScriptListBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public SelectScriptListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSelectScriptListBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p7, int p8)
    {
        int v5_1;
        ((com.yunke.module_api.bean.ScriptListApiBean) p7).getClass();
        android.widget.TextView v0_0 = this.b;
        v0_0.tvTitle.setText(((com.yunke.module_api.bean.ScriptListApiBean) p7).getName());
        f24 v2_9 = this.a;
        int v3_0 = v2_9.getContext();
        v3_0.getClass();
        if (!((com.yunke.module_api.bean.ScriptListApiBean) p7).isSelect()) {
            v5_1 = ep3.ic_select_n;
        } else {
            v5_1 = ep3.ic_select_p;
        }
        com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v3_0, v0_0.tvSetting, v5_1);
        com.yunke.lib_common.listener.ViewClick v1_0 = ((com.yunke.module_api.bean.ScriptListApiBean) p7).getSourceType();
        if ((v1_0 == null) || (v1_0.intValue() != 1)) {
            if ((v1_0 == null) || (v1_0.intValue() != 2)) {
                v0_0.tvType.setText(v2_9.getContext().getString(com.yunke.lib_common.R$string.personal));
                v0_0.tvType.setBackground(v2_9.getContext().getDrawable(co3.shape_script_icon_department));
            } else {
                v0_0.tvType.setText(v2_9.getContext().getString(com.yunke.lib_common.R$string.department));
                v0_0.tvType.setBackground(v2_9.getContext().getDrawable(co3.shape_script_icon_department));
            }
        } else {
            v0_0.tvType.setText(v2_9.getContext().getString(com.yunke.lib_common.R$string.company_str));
            v0_0.tvType.setBackground(v2_9.getContext().getDrawable(co3.shape_script_icon_enterprise));
        }
        com.yunke.lib_common.listener.ViewClick v1_10 = ((com.yunke.module_api.bean.ScriptListApiBean) p7).isLocked();
        f24 v2_8 = com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType();
        if ((v1_10 == null) || (v1_10.intValue() != v2_8)) {
            v0_0.tvLocked.setVisibility(8);
            v0_0.tvCheck.setVisibility(0);
        } else {
            v0_0.tvLocked.setVisibility(0);
            v0_0.tvCheck.setVisibility(8);
        }
        com.yunke.lib_common.listener.ViewClick v1_16 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v1_16.setOnTouchListener(v0_0.tvSetting, new f24(this, p8, ((com.yunke.module_api.bean.ScriptListApiBean) p7), 0));
        v1_16.setOnTouchListener(v0_0.tvCheck, new f24(this, p8, ((com.yunke.module_api.bean.ScriptListApiBean) p7), 1));
        return;
    }
}
