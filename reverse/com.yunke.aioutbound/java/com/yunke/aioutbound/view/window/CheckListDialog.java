package com.yunke.aioutbound.view.window;
public final class CheckListDialog extends com.yunke.module_base.view.dialog.BaseDialog {
    public static final synthetic int d;
    public final kotlin.jvm.functions.Function0 a;
    public com.yunke.aioutbound.view.window.adapter.CheckListAdapter b;
    public final java.util.ArrayList c;

    public CheckListDialog(android.content.Context p1, kotlin.jvm.functions.Function0 p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p2;
        super.c = new java.util.ArrayList();
        return;
    }

    public final void initData()
    {
        this.b = new com.yunke.aioutbound.view.window.adapter.CheckListAdapter();
        android.widget.ImageView v0_37 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
        i v1_29 = tm2.x(v0_37.getType(), "");
        java.util.ArrayList v3_0 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        int v4_1 = v3_0.getString("doubao_voice_type", "");
        if (v4_1.length() <= 0) {
            v4_1 = 0;
        }
        if (v4_1 == 0) {
            v4_1 = v3_0.getString("glm_text_voice_type", "zh_female_xiaohe_jupiter_bigtts");
        }
        java.util.ArrayList v3_10;
        int v5_2 = 1;
        if ((h75.F().getTipType().isEmpty()) && ((h75.F().getGroupId().isEmpty()) && (h75.F().getAiScript().isEmpty()))) {
            v3_10 = 0;
        } else {
            v3_10 = 1;
        }
        if ((g75.x().getTipType().isEmpty()) && ((g75.x().getGroupId().isEmpty()) && (g75.x().getAiScript().isEmpty()))) {
            int v7_15 = 0;
        } else {
            v7_15 = 1;
        }
        if ((v3_10 == null) && (v7_15 == 0)) {
            java.util.ArrayList v3_11 = 0;
        } else {
            v3_11 = 1;
        }
        ec4.p("是否设置了添加微信或者企业微信  ", "", v3_11);
        int v2_3 = this.b;
        java.util.ArrayList v3_12 = this.c;
        if (v2_3 != 0) {
            if ((com.yunke.lib_common.util.AppUtil.getPhoneType() != com.yunke.lib_common.bean.PhoneBrandEnum.XIAOMI) && (com.yunke.lib_common.util.AppUtil.getPhoneType() != com.yunke.lib_common.bean.PhoneBrandEnum.MOTOROLA)) {
                String v9_3 = this.getContext();
                v9_3.getClass();
                v3_12.add(new jz0("PhoneBridge", 0, com.yunke.lib_common.util.AppUtil.INSTANCE.isAppInstalled(v9_3, "com.yunke.phonebridge")));
            }
            int v8_1 = this.getContext().getString(com.yunke.lib_common.R$string.sim_card_status);
            v8_1.getClass();
            String v9_1 = this.getContext();
            v9_1.getClass();
            v3_12.add(new jz0(v8_1, 0, com.yunke.lib_common.util.AppUtil.isSimInserted(v9_1)));
            if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(v0_37.getType()), com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
                i v1_1;
                int v7_4 = this.getContext().getString(com.yunke.lib_common.R$string.prompt);
                v7_4.getClass();
                if (v1_29.length() <= 0) {
                    v1_1 = 0;
                } else {
                    v1_1 = 1;
                }
                int v4_3;
                v3_12.add(new jz0(v7_4, 0, v1_1));
                i v1_3 = this.getContext().getString(com.yunke.lib_common.R$string.cloned_timbre);
                v1_3.getClass();
                if (v4_1.length() <= 0) {
                    v4_3 = 0;
                } else {
                    v4_3 = 1;
                }
                v3_12.add(new jz0(v1_3, 0, v4_3));
            }
            v2_3.setList(v3_12);
        }
        android.widget.ImageView v0_10 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
        if (v0_10 != null) {
            android.widget.ImageView v0_11 = v0_10.recyclerView;
            if (v0_11 != null) {
                v0_11.setAdapter(this.b);
            }
        }
        android.widget.ImageView v0_13 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_12));
        i v1_6 = v3_12.size();
        int v2_0 = 0;
        while (v2_0 < v1_6) {
            int v4_5 = v3_12.get(v2_0);
            v2_0++;
            if (!((jz0) v4_5).d()) {
                v5_2 = 0;
            }
            v0_13.add(kotlin.Unit.INSTANCE);
        }
        if (v5_2 == 0) {
            android.widget.ImageView v0_15 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v0_15 != null) {
                android.widget.ImageView v0_16 = v0_15.ivBack;
                if (v0_16 != null) {
                    v0_16.setVisibility(0);
                }
            }
            android.widget.ImageView v0_18 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v0_18 != null) {
                android.widget.ImageView v0_19 = v0_18.ivIcon;
                if (v0_19 != null) {
                    v0_19.setImageResource(ep3.ic_check_icon_n);
                }
            }
            android.widget.ImageView v0_21 = this.getContext().getString(com.yunke.lib_common.R$string.resource_acquisition_failed);
            v0_21.getClass();
            i v1_10 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v1_10 != null) {
                i v1_11 = v1_10.tvTitle;
                if (v1_11 != null) {
                    v1_11.setText(v0_21);
                }
            }
            android.widget.ImageView v0_23 = this.getContext().getString(com.yunke.lib_common.R$string.it_is_recommended_to_recheck);
            v0_23.getClass();
            i v1_14 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v1_14 != null) {
                i v1_15 = v1_14.tvRemark;
                if (v1_15 != null) {
                    v1_15.setText(v0_23);
                }
            }
            android.widget.ImageView v0_25 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v0_25 != null) {
                android.widget.ImageView v0_26 = v0_25.ivBack;
                if (v0_26 != null) {
                    v0_26.setOnClickListener(new i(this, 13));
                }
            }
            return;
        } else {
            android.widget.ImageView v0_28 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v0_28 != null) {
                android.widget.ImageView v0_29 = v0_28.ivBack;
                if (v0_29 != null) {
                    v0_29.setVisibility(8);
                }
            }
            android.widget.ImageView v0_31 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v0_31 != null) {
                android.widget.ImageView v0_32 = v0_31.ivIcon;
                if (v0_32 != null) {
                    v0_32.setImageResource(ep3.ic_check_icon_p);
                }
            }
            android.widget.ImageView v0_34 = this.getContext().getString(com.yunke.lib_common.R$string.ai_outbound_call_mobile_phone_check);
            v0_34.getClass();
            i v1_22 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v1_22 != null) {
                i v1_23 = v1_22.tvTitle;
                if (v1_23 != null) {
                    v1_23.setText(v0_34);
                }
            }
            android.widget.ImageView v0_36 = this.getContext().getString(com.yunke.lib_common.R$string.conditions_are_ready_and_we_are_about_to_jump);
            v0_36.getClass();
            i v1_26 = ((com.yunke.aioutbound.databinding.DialogCheckListBinding) this.getMViewBinding());
            if (v1_26 != null) {
                i v1_27 = v1_26.tvRemark;
                if (v1_27 != null) {
                    v1_27.setText(v0_36);
                }
            }
            this.a.invoke();
            return;
        }
    }
}
