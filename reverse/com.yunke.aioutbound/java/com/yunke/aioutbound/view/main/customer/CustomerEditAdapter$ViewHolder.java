package com.yunke.aioutbound.view.main.customer;
public final class CustomerEditAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemCustomerBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public CustomerEditAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCustomerBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p18, int p19)
    {
        com.yunke.module_api.bean.SettingWhatsAppBean v5_4;
        ((com.yunke.module_api.bean.CustomerListBean) p18).getClass();
        android.widget.ImageButton v3_1 = this.b;
        int v6_0 = 8;
        if (!((com.yunke.module_api.bean.CustomerListBean) p18).isEdit()) {
            v5_4 = 8;
        } else {
            v5_4 = 0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v5_13;
        v3_1.cbSelect.setVisibility(v5_4);
        v3_1.tvName.setText(((com.yunke.module_api.bean.CustomerListBean) p18).getCustomerName());
        com.yunke.lib_common.listener.ViewClick v4_2 = v3_1.tvPersonnel;
        com.yunke.module_api.bean.SettingWhatsAppBean v5_11 = ((com.yunke.module_api.bean.CustomerListBean) p18).getCompany();
        if ((v5_11 == null) || (v5_11.length() <= 0)) {
            v5_13 = 8;
        } else {
            com.yunke.module_api.bean.SettingWhatsAppBean v5_14 = v3_1.tvPersonnel;
            int v8_0 = ((com.yunke.module_api.bean.CustomerListBean) p18).getCompany();
            com.yunke.module_api.bean.SettingWhatsAppBean v9_2 = ((com.yunke.module_api.bean.CustomerListBean) p18).getPosition();
            int v10_2 = new StringBuilder();
            v10_2.append(v8_0);
            v10_2.append(" ");
            v10_2.append(v9_2);
            v5_14.setText(v10_2.toString());
            v5_13 = 0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v5_17;
        v4_2.setVisibility(v5_13);
        com.yunke.lib_common.listener.ViewClick v4_3 = v3_1.tvTime;
        com.yunke.module_api.bean.SettingWhatsAppBean v5_15 = ((com.yunke.module_api.bean.CustomerListBean) p18).getLastToSeaTime();
        if ((v5_15 == null) || (v5_15.length() <= 0)) {
            v5_17 = 8;
        } else {
            v3_1.tvTime.setText(this.a.getContext().getString(com.yunke.lib_common.R$string.last_to_sea_time, new Object[] {String.valueOf(((com.yunke.module_api.bean.CustomerListBean) p18).getLastToSeaTime())})));
            v5_17 = 0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v5_20;
        v4_3.setVisibility(v5_17);
        if (((com.yunke.module_api.bean.CustomerListBean) p18).isCheck() != 1) {
            v5_20 = 0;
        } else {
            v5_20 = 1;
        }
        v3_1.cbSelect.setChecked(v5_20);
        com.yunke.lib_common.listener.ViewClick v4_6 = v3_1.ibWhatsApp;
        if (t75.w == null) {
            com.yunke.module_api.bean.SettingWhatsAppBean v5_0;
            com.yunke.module_api.bean.SettingWhatsAppBean v5_24 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("setting_config_whatsapp");
            if ((v5_24 == null) || (v5_24.length() <= 0)) {
                v5_0 = new com.yunke.module_api.bean.SettingWhatsAppBean(0, 0, 0, 0, 15, 0);
            } else {
                v5_0 = ((com.yunke.module_api.bean.SettingWhatsAppBean) com.yunke.lib_common.util.GSonUtil.fromJson(v5_24, com.yunke.module_api.bean.SettingWhatsAppBean));
                if (v5_0 == null) {
                    v5_0 = new com.yunke.module_api.bean.SettingWhatsAppBean(0, 0, 0, 0, 15, 0);
                }
            }
            t75.w = v5_0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v5_1 = t75.w;
        v5_1.getClass();
        if (v5_1.isEnabled()) {
            v6_0 = 0;
        }
        v4_6.setVisibility(v6_0);
        com.yunke.lib_common.listener.ViewClick v4_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v4_0.setOnClickListener(v3_1.ibCall, new xv0(this, p19, ((com.yunke.module_api.bean.CustomerListBean) p18), 0));
        v4_0.setOnClickListener(v3_1.rootView, new xv0(this, p19, ((com.yunke.module_api.bean.CustomerListBean) p18), 1));
        v4_0.setOnClickListener(v3_1.cbSelect, new xv0(this, p19, ((com.yunke.module_api.bean.CustomerListBean) p18), 2));
        v4_0.setOnClickListener(v3_1.ibAddWx, new xv0(this, p19, ((com.yunke.module_api.bean.CustomerListBean) p18), 3));
        v4_0.setOnClickListener(v3_1.ibWhatsApp, new xv0(this, p19, ((com.yunke.module_api.bean.CustomerListBean) p18), 4));
        return;
    }
}
