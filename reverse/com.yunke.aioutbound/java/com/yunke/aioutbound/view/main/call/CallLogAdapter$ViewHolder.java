package com.yunke.aioutbound.view.main.call;
public final class CallLogAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemCallLogBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public CallLogAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemCallLogBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p19, int p20)
    {
        androidx.constraintlayout.widget.ConstraintLayout v4_2;
        ((com.yunke.module_api.bean.CallLogBean) p19).getClass();
        android.widget.TextView v3_36 = tm2.L(((com.yunke.module_api.bean.CallLogBean) p19).getNumber());
        androidx.constraintlayout.widget.ConstraintLayout v4_0 = ((com.yunke.module_api.bean.CallLogBean) p19).getName();
        if ((v4_0 == null) || (v4_0.length() <= 0)) {
            v4_2 = v3_36;
        } else {
            v4_2 = tm2.L(((com.yunke.module_api.bean.CallLogBean) p19).getName());
        }
        com.yunke.aioutbound.databinding.ItemCallLogBinding v7 = this.b;
        if (((com.yunke.module_api.bean.CallLogBean) p19).getCount() <= 1) {
            v7.tvName.setText(v4_2);
        } else {
            p40 v5_8 = v7.tvName;
            int v8_6 = ((com.yunke.module_api.bean.CallLogBean) p19).getCount();
            android.content.Context v9_13 = new StringBuilder();
            v9_13.append(v4_2);
            v9_13.append(" (");
            v9_13.append(v8_6);
            v9_13.append(")");
            v5_8.setText(v9_13.toString());
        }
        android.widget.TextView v3_28;
        androidx.constraintlayout.widget.ConstraintLayout v4_12 = v7.tvTime;
        p40 v5_9 = ((com.yunke.module_api.bean.CallLogBean) p19).getGeocodedLocation();
        if ((v5_9 == null) || (v5_9.length() <= 0)) {
            v3_28 = ec4.c(((com.yunke.module_api.bean.CallLogBean) p19).getDateString(), " ", v3_36);
        } else {
            v3_28 = qq0.i(((com.yunke.module_api.bean.CallLogBean) p19).getGeocodedLocation(), " ", ((com.yunke.module_api.bean.CallLogBean) p19).getDateString(), " ", v3_36);
        }
        v4_12.setText(v3_28);
        android.widget.TextView v3_29 = ((com.yunke.module_api.bean.CallLogBean) p19).getCompany();
        androidx.constraintlayout.widget.ConstraintLayout v4_4 = 8;
        if ((v3_29 == null) || (v3_29.length() <= 0)) {
            v7.tvPersonnel.setVisibility(8);
        } else {
            android.widget.TextView v3_33 = v7.tvPersonnel;
            int v8_8 = ((com.yunke.module_api.bean.CallLogBean) p19).getCompany();
            android.content.Context v9_15 = ((com.yunke.module_api.bean.CallLogBean) p19).getTitle();
            if (v9_15 == null) {
                v9_15 = "";
            }
            int v10_18 = new StringBuilder();
            v10_18.append(v8_8);
            v10_18.append(v9_15);
            v3_33.setText(v10_18.toString());
            v7.tvPersonnel.setVisibility(0);
        }
        int v8_10 = v7.tvIntention;
        android.content.Context v9_16 = this.a;
        if (((com.yunke.module_api.bean.CallLogBean) p19).getIntention().length() <= 0) {
            v8_10.setVisibility(8);
        } else {
            v8_10.setVisibility(0);
            android.widget.TextView v3_38 = v7.tvIntention;
            int v10_19 = v9_16.getContext();
            v10_19.getClass();
            v3_38.setText(com.yunke.lib_common.util.CallTagI18n.INSTANCE.localize(v10_19, ((com.yunke.module_api.bean.CallLogBean) p19).getIntention()));
        }
        if (!((com.yunke.module_api.bean.CallLogBean) p19).isAICall()) {
            int v8_1 = v9_16.getContext();
            v8_1.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v8_1, v7.tvName, 0);
        } else {
            int v8_2 = v9_16.getContext();
            v8_2.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v8_2, v7.tvName, ep3.ic_ai_tag);
        }
        v7.tvName.setTextColor(fn0.a(v9_16.getContext(), com.yunke.lib_common.R$color.app_title_color));
        v7.ivCallType.setVisibility(0);
        android.widget.TextView v3_5 = ((com.yunke.module_api.bean.CallLogBean) p19).getType();
        if (v3_5 == 1) {
            v7.ivCallType.setImageResource(ep3.ic_item_call_in);
        } else {
            if (v3_5 == 2) {
                v7.ivCallType.setImageResource(ep3.ic_item_call_out);
            } else {
                if (v3_5 == 3) {
                    v7.ivCallType.setVisibility(4);
                    v7.tvName.setTextColor(fn0.a(v9_16.getContext(), com.yunke.lib_common.R$color.color_FF3042));
                }
            }
        }
        if (!((com.yunke.module_api.bean.CallLogBean) p19).isSipCall()) {
            if (android.text.TextUtils.isEmpty(((com.yunke.module_api.bean.CallLogBean) p19).getSimka())) {
                v7.tvSim.setVisibility(8);
            } else {
                android.widget.TextView v3_15;
                android.widget.TextView v3_14 = ((com.yunke.module_api.bean.CallLogBean) p19).getSimka();
                if (v3_14 == null) {
                    v3_15 = 0;
                } else {
                    v3_15 = kotlin.text.StringsKt.toIntOrNull(v3_14);
                }
                if (((v3_15 != null) && (v3_15.intValue() == 0)) || ((v3_15 != null) && (v3_15.intValue() == 1))) {
                    int v10_11 = v7.tvSim;
                    android.widget.TextView v3_20 = v9_16.getContext().getString(com.yunke.lib_common.R$string.sim_label, new Object[] {Integer.valueOf((v3_15.intValue() + 1))}));
                    v3_20.getClass();
                    v10_11.setText(kotlin.text.StringsKt.trim(v3_20).toString());
                }
                v7.tvSim.setVisibility(0);
            }
        } else {
            v7.tvSim.setText("SIP");
            v7.tvSim.setVisibility(0);
        }
        android.widget.TextView v3_26 = v7.ibWhatsApp;
        if (t75.w == null) {
            android.content.Context v9_5;
            android.content.Context v9_4 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("setting_config_whatsapp");
            if ((v9_4 == null) || (v9_4.length() <= 0)) {
                v9_5 = new com.yunke.module_api.bean.SettingWhatsAppBean(0, 0, 0, 0, 15, 0);
            } else {
                v9_5 = ((com.yunke.module_api.bean.SettingWhatsAppBean) com.yunke.lib_common.util.GSonUtil.fromJson(v9_4, com.yunke.module_api.bean.SettingWhatsAppBean));
                if (v9_5 == null) {
                    v9_5 = new com.yunke.module_api.bean.SettingWhatsAppBean(0, 0, 0, 0, 15, 0);
                }
            }
            t75.w = v9_5;
        }
        android.content.Context v9_7 = t75.w;
        v9_7.getClass();
        if (v9_7.isEnabled()) {
            v4_4 = 0;
        }
        v3_26.setVisibility(v4_4);
        android.widget.TextView v3_27 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v3_27.setOnClickListener(v7.ibCall, new p40(this, p20, ((com.yunke.module_api.bean.CallLogBean) p19), 0));
        androidx.constraintlayout.widget.ConstraintLayout v4_6 = v7.ibAddWx;
        if (v4_6 != null) {
            v4_6.setOnClickListener(new n(this, p20, ((com.yunke.module_api.bean.CallLogBean) p19), 5));
        }
        v3_27.setOnClickListener(v7.ibWhatsApp, new p40(this, p20, ((com.yunke.module_api.bean.CallLogBean) p19), 1));
        v3_27.setOnClickListener(v7.getRoot(), new p40(this, p20, ((com.yunke.module_api.bean.CallLogBean) p19), 2));
        return;
    }
}
