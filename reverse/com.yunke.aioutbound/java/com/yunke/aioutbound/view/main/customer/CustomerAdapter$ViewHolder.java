package com.yunke.aioutbound.view.main.customer;
public final class CustomerAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemCustomerBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public CustomerAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCustomerBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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
        com.yunke.module_api.bean.SettingWhatsAppBean v5_2;
        ((com.yunke.aioutbound.bean.CustomerTypeBean) p18).getClass();
        android.widget.ImageButton v3_1 = this.b;
        com.yunke.lib_common.listener.ViewClick v4_3 = v3_1.tvName;
        com.yunke.module_api.bean.SettingWhatsAppBean v5_23 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p18).getCustomer();
        Class v6_0 = 0;
        if (v5_23 == null) {
            v5_2 = 0;
        } else {
            v5_2 = v5_23.getCustomerName();
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v5_14;
        v4_3.setText(tm2.L(v5_2));
        com.yunke.lib_common.listener.ViewClick v4_1 = v3_1.tvPersonnel;
        com.yunke.module_api.bean.SettingWhatsAppBean v5_11 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p18).getCustomer();
        int v7_0 = 8;
        if (v5_11 == null) {
            v5_14 = 8;
        } else {
            com.yunke.module_api.bean.SettingWhatsAppBean v5_12 = v5_11.getCompany();
            if ((v5_12 == null) || (v5_12.length() <= 0)) {
            } else {
                com.yunke.module_api.bean.SettingWhatsAppBean v9_3;
                com.yunke.module_api.bean.SettingWhatsAppBean v5_15 = v3_1.tvPersonnel;
                com.yunke.module_api.bean.SettingWhatsAppBean v9_2 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p18).getCustomer();
                if (v9_2 == null) {
                    v9_3 = 0;
                } else {
                    v9_3 = v9_2.getCompany();
                }
                int v10_3;
                int v10_2 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p18).getCustomer();
                if (v10_2 == 0) {
                    v10_3 = "";
                } else {
                    v10_3 = v10_2.getPosition();
                    if (v10_3 == 0) {
                    }
                }
                int v11_3 = new StringBuilder();
                v11_3.append(v9_3);
                v11_3.append(" ");
                v11_3.append(v10_3);
                v5_15.setText(v11_3.toString());
                v5_14 = 0;
            }
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v5_19;
        v4_1.setVisibility(v5_14);
        com.yunke.lib_common.listener.ViewClick v4_2 = v3_1.tvTime;
        com.yunke.module_api.bean.SettingWhatsAppBean v5_16 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p18).getCustomer();
        if (v5_16 == null) {
            v5_19 = 8;
        } else {
            com.yunke.module_api.bean.SettingWhatsAppBean v5_17 = v5_16.getLastToSeaTime();
            if ((v5_17 == null) || (v5_17.length() <= 0)) {
            } else {
                com.yunke.module_api.bean.SettingWhatsAppBean v5_20 = v3_1.tvTime;
                com.yunke.module_api.bean.SettingWhatsAppBean v9_7 = this.a.getContext();
                int v11_4 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p18).getCustomer();
                if (v11_4 != 0) {
                    v6_0 = v11_4.getLastToSeaTime();
                }
                v5_20.setText(v9_7.getString(com.yunke.lib_common.R$string.last_to_sea_time, new Object[] {String.valueOf(v6_0)})));
                v5_19 = 0;
            }
        }
        v4_2.setVisibility(v5_19);
        com.yunke.lib_common.listener.ViewClick v4_4 = v3_1.ibWhatsApp;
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
        com.yunke.module_api.bean.SettingWhatsAppBean v5_3 = t75.w;
        v5_3.getClass();
        if (v5_3.isEnabled()) {
            v7_0 = 0;
        }
        v4_4.setVisibility(v7_0);
        com.yunke.lib_common.listener.ViewClick v4_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v4_0.setOnClickListener(v3_1.ibCall, new ms0(this, p19, ((com.yunke.aioutbound.bean.CustomerTypeBean) p18), 0));
        v4_0.setOnClickListener(v3_1.rootView, new ms0(this, p19, ((com.yunke.aioutbound.bean.CustomerTypeBean) p18), 1));
        v4_0.setOnClickListener(v3_1.ibAddWx, new ms0(this, p19, ((com.yunke.aioutbound.bean.CustomerTypeBean) p18), 2));
        v4_0.setOnClickListener(v3_1.ibWhatsApp, new ms0(this, p19, ((com.yunke.aioutbound.bean.CustomerTypeBean) p18), 3));
        return;
    }
}
