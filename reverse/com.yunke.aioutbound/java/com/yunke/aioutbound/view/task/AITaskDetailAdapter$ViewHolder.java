package com.yunke.aioutbound.view.task;
public final class AITaskDetailAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemTaskDetailBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public boolean c;

    public AITaskDetailAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTaskDetailBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p14, int p15)
    {
        com.yunke.module_api.bean.SettingWhatsAppBean v2_47;
        ((com.yunke.module_api.bean.TaskDetailBean) p14).getClass();
        this.a.tvPhoneNumber.setVisibility(0);
        this.a.tvPhoneNumber.setText(tm2.L(((com.yunke.module_api.bean.TaskDetailBean) p14).getCellphone()));
        androidx.constraintlayout.widget.ConstraintLayout v0_12 = this.a.tvName;
        com.yunke.module_api.bean.SettingWhatsAppBean v2_18 = ((com.yunke.module_api.bean.TaskDetailBean) p14).getCustomerName();
        int v3_0 = 8;
        if ((v2_18 == null) || (v2_18.length() <= 0)) {
            this.a.tvPhoneNumber.setVisibility(8);
            v2_47 = tm2.L(((com.yunke.module_api.bean.TaskDetailBean) p14).getCellphone());
        } else {
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.TaskDetailBean) p14).getCustomerName(), ((com.yunke.module_api.bean.TaskDetailBean) p14).getCellphone())) {
                this.a.tvPhoneNumber.setVisibility(8);
            }
            v2_47 = tm2.L(((com.yunke.module_api.bean.TaskDetailBean) p14).getCustomerName());
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v2_64;
        v0_12.setText(v2_47);
        androidx.constraintlayout.widget.ConstraintLayout v0_43 = this.a.ibCopyPhone;
        tm2.B0();
        if (!tm2.n) {
            v2_64 = 0;
        } else {
            v2_64 = 8;
        }
        int v6_3;
        v0_43.setVisibility(v2_64);
        androidx.constraintlayout.widget.ConstraintLayout v0_44 = ((com.yunke.module_api.bean.TaskDetailBean) p14).getCallTime();
        if (v0_44 == null) {
            v6_3 = 0;
        } else {
            v6_3 = v0_44.longValue();
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_19;
        com.yunke.module_api.bean.SettingWhatsAppBean v2_65 = this.a;
        if (v6_3 <= 0) {
            v2_65.tagLayout.setVisibility(8);
            v0_19 = a65.a(com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(((com.yunke.module_api.bean.TaskDetailBean) p14).getCreateTime()), new String[] {"yyyy.MM.dd HH:mm:ss"})), this.a.getRoot().getContext().getString(com.yunke.lib_common.R$string.imported));
        } else {
            com.yunke.module_api.bean.SettingWhatsAppBean v2_2;
            androidx.constraintlayout.widget.ConstraintLayout v0_51 = v2_65.tvIntention;
            if (((com.yunke.module_api.bean.TaskDetailBean) p14).getTipType() == null) {
                v2_2 = 8;
            } else {
                int v7_0;
                com.yunke.module_api.bean.SettingWhatsAppBean v2_72 = this.a;
                com.yunke.module_api.bean.SettingWhatsAppBean v5_15 = v2_72.tvIntention;
                com.yunke.module_api.bean.SettingWhatsAppBean v2_74 = v2_72.getRoot().getContext();
                v2_74.getClass();
                int v7_3 = ((com.yunke.module_api.bean.TaskDetailBean) p14).getTipType();
                if (v7_3 == 0) {
                    v7_0 = 0;
                } else {
                    v7_0 = v7_3.intValue();
                }
                v5_15.setText(com.yunke.lib_common.util.CallTagI18n.INSTANCE.localizeByTipType(v2_74, v7_0));
                v2_2 = 0;
            }
            com.yunke.module_api.bean.SettingWhatsAppBean v2_5;
            com.yunke.module_api.bean.SettingWhatsAppBean v5_1;
            v0_51.setVisibility(v2_2);
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a.tvWechat;
            com.yunke.module_api.bean.SettingWhatsAppBean v5_0 = this.a;
            if (((com.yunke.module_api.bean.TaskDetailBean) p14).isAddWechat() != 0) {
                v2_5 = v5_0.getRoot().getContext();
                v5_1 = com.yunke.lib_common.R$string.wechat_added;
            } else {
                v2_5 = v5_0.getRoot().getContext();
                v5_1 = com.yunke.lib_common.R$string.wechat_not_added;
            }
            v0_1.setText(v2_5.getString(v5_1));
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.a;
            v0_2.tvAiAnalysis.setText(v0_2.getRoot().getContext().getString(com.yunke.lib_common.R$string.ai_analysis));
            this.a.tvAiAnalysis.setVisibility(8);
            com.yunke.module_api.bean.SettingWhatsAppBean v2_10 = this.a;
            if (((com.yunke.module_api.bean.TaskDetailBean) p14).getAiAnalysis() != 0) {
                v2_10.ivAiAnalysis.setImageResource(ep3.ic_analysis_finished);
            } else {
                v2_10.ivAiAnalysis.setImageResource(ep3.ic_analysis_unfinished);
            }
            com.yunke.module_api.bean.SettingWhatsAppBean v2_15;
            com.yunke.module_api.bean.SettingWhatsAppBean v5_4;
            androidx.constraintlayout.widget.ConstraintLayout v0_14 = this.a.tvSendSmS;
            com.yunke.module_api.bean.SettingWhatsAppBean v5_3 = this.a;
            if (((com.yunke.module_api.bean.TaskDetailBean) p14).isSendMessage() != 0) {
                v2_15 = v5_3.getRoot().getContext();
                v5_4 = com.yunke.lib_common.R$string.sms_sent;
            } else {
                v2_15 = v5_3.getRoot().getContext();
                v5_4 = com.yunke.lib_common.R$string.sms_not_sent;
            }
            v0_14.setText(v2_15.getString(v5_4));
            this.a.tagLayout.setVisibility(0);
            v0_19 = a65.a(com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(((com.yunke.module_api.bean.TaskDetailBean) p14).getCallTime(), new String[] {"yyyy.MM.dd HH:mm:ss"})), this.a.getRoot().getContext().getString(com.yunke.lib_common.R$string.outbound));
        }
        int v4_2 = this.a;
        if (((com.yunke.module_api.bean.TaskDetailBean) p14).getPhoneCallCount() <= 0) {
            v4_2.tvTime.setText(v0_19);
        } else {
            com.yunke.module_api.bean.SettingWhatsAppBean v2_26 = v4_2.tvTime;
            int v4_3 = ((com.yunke.module_api.bean.TaskDetailBean) p14).getPhoneCallCount();
            com.yunke.module_api.bean.SettingWhatsAppBean v5_6 = new StringBuilder();
            v5_6.append(v0_19);
            v5_6.append(" (");
            v5_6.append(v4_3);
            v5_6.append(")");
            v2_26.setText(v5_6.toString());
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v2_29;
        if (((com.yunke.module_api.bean.TaskDetailBean) p14).isRiskNumber() != 1) {
            v2_29 = 8;
        } else {
            v2_29 = 0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v2_31;
        this.a.tvRiskNumber.setVisibility(v2_29);
        if (((com.yunke.module_api.bean.TaskDetailBean) p14).isAiAnswer() != 1) {
            v2_31 = 8;
        } else {
            v2_31 = 0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v2_34;
        this.a.tvAiAnswer.setVisibility(v2_31);
        if (((com.yunke.module_api.bean.TaskDetailBean) p14).isBlackList() != 1) {
            v2_34 = 8;
        } else {
            v2_34 = 0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v2_36;
        this.a.tvBlackList.setVisibility(v2_34);
        androidx.constraintlayout.widget.ConstraintLayout v0_31 = this.a.cbSelect;
        if (!this.c) {
            v2_36 = 8;
        } else {
            v0_31.setChecked(((com.yunke.module_api.bean.TaskDetailBean) p14).isCheck());
            v2_36 = 0;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v2_40;
        v0_31.setVisibility(v2_36);
        if (((com.yunke.module_api.bean.TaskDetailBean) p14).getCallStatus() != com.yunke.module_api.bean.TaskCallStatusEnum.GIVE_UP_CALLING.getStatus()) {
            v2_40 = 0;
        } else {
            v2_40 = 8;
        }
        this.a.ibCall.setVisibility(v2_40);
        androidx.constraintlayout.widget.ConstraintLayout v0_35 = this.a.ibWhatsApp;
        if (t75.w == null) {
            com.yunke.module_api.bean.SettingWhatsAppBean v2_45;
            com.yunke.module_api.bean.SettingWhatsAppBean v2_43 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("setting_config_whatsapp");
            if ((v2_43 == null) || (v2_43.length() <= 0)) {
                v2_45 = new com.yunke.module_api.bean.SettingWhatsAppBean(0, 0, 0, 0, 15, 0);
            } else {
                v2_45 = ((com.yunke.module_api.bean.SettingWhatsAppBean) com.yunke.lib_common.util.GSonUtil.fromJson(v2_43, com.yunke.module_api.bean.SettingWhatsAppBean));
                if (v2_45 == null) {
                    v2_45 = new com.yunke.module_api.bean.SettingWhatsAppBean(0, 0, 0, 0, 15, 0);
                }
            }
            t75.w = v2_45;
        }
        com.yunke.module_api.bean.SettingWhatsAppBean v2_48 = t75.w;
        v2_48.getClass();
        if (v2_48.isEnabled()) {
            v3_0 = 0;
        }
        v0_35.setVisibility(v3_0);
        androidx.constraintlayout.widget.ConstraintLayout v0_36 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v0_36.setOnClickListener(this.a.ibCall, new f0(this, p15, ((com.yunke.module_api.bean.TaskDetailBean) p14), 0));
        com.yunke.module_api.bean.SettingWhatsAppBean v2_53 = this.a.ibAddWx;
        if (v2_53 != null) {
            v2_53.setOnClickListener(new g0(this, p15, ((com.yunke.module_api.bean.TaskDetailBean) p14), 0));
        }
        v0_36.setOnClickListener(this.a.ibWhatsApp, new f0(this, p15, ((com.yunke.module_api.bean.TaskDetailBean) p14), 1));
        v0_36.setOnClickListener(this.a.ibCopyPhone, new f0(this, p15, ((com.yunke.module_api.bean.TaskDetailBean) p14), 2));
        androidx.constraintlayout.widget.ConstraintLayout v0_39 = this.a.cbSelect;
        if (v0_39 != null) {
            v0_39.setOnClickListener(new g0(this, p15, ((com.yunke.module_api.bean.TaskDetailBean) p14), 1));
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_41 = this.a.rootView;
        if (v0_41 != null) {
            v0_41.setOnClickListener(new g0(this, p15, ((com.yunke.module_api.bean.TaskDetailBean) p14), 2));
        }
        return;
    }
}
