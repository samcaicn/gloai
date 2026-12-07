package com.yunke.aioutbound.view.main.intention;
public final class IntentionAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemIntentionBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final com.yunke.aioutbound.view.main.intention.IntentionAdapter d;

    public IntentionAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemIntentionBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.aioutbound.view.main.intention.IntentionAdapter p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        return;
    }

    public final void bindData(Object p13, int p14)
    {
        android.widget.LinearLayout v0_6;
        ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getClass();
        if (this.d.b != 3) {
            v0_6 = 0;
        } else {
            v0_6 = 1;
        }
        ru1 v5_1;
        ru1 v1_0 = this.b;
        int v4_4 = v1_0.tvName;
        ru1 v5_0 = ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getCustomerName();
        int v6_9 = ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getCellphone();
        if (v5_0 == null) {
            v5_1 = 0;
        } else {
            v5_1 = kotlin.text.StringsKt.trim(v5_0).toString();
        }
        String v8_1 = "";
        if (v5_1 == null) {
            v5_1 = "";
        }
        int v6_13;
        if (v6_9 == 0) {
            v6_13 = 0;
        } else {
            v6_13 = kotlin.text.StringsKt.trim(v6_9).toString();
        }
        if (v6_13 != 0) {
            v8_1 = v6_13;
        }
        int v6_16;
        if (v8_1.length() != 0) {
            v6_16 = v8_1;
        } else {
            v6_16 = v5_1;
        }
        int v6_17 = tm2.L(v6_16);
        if ((v5_1.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v5_1, v8_1))) {
            long v9_14 = com.yunke.lib_common.util.PhoneUtil.INSTANCE;
            if ((v9_14.mainNumber(v5_1).length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v9_14.mainNumber(v5_1), v9_14.mainNumber(v8_1)))) {
                long v9_17 = 0;
                while (v9_17 < v5_1.length()) {
                    int v10_7 = v5_1.charAt(v9_17);
                    if ((v10_7 != 42) && (v10_7 != 65290)) {
                        v9_17++;
                    }
                }
                long v9_18 = 0;
                int v10_6 = 0;
                while (v9_18 < v5_1.length()) {
                    if (Character.isDigit(v5_1.charAt(v9_18))) {
                        v10_6++;
                    }
                    v9_18++;
                }
                if (v10_6 < 5) {
                    v6_17 = ec4.c(v5_1, " ", v6_17);
                    v4_4.setText(v6_17);
                    int v4_20 = ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getCustomerCompany();
                    if ((v4_20 == 0) || (v4_20.length() <= 0)) {
                        v1_0.tvPersonnel.setVisibility(8);
                    } else {
                        v1_0.tvPersonnel.setVisibility(0);
                        v1_0.tvPersonnel.setText(((com.yunke.module_api.bean.PotentialCustomerBean) p13).getCustomerCompany());
                    }
                    int v4_5 = ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getHangupType();
                    int v6_2 = hq1.a.a();
                    String v8_0 = this.a;
                    if ((v4_5 == 0) || (v4_5.intValue() != v6_2)) {
                        int v6_6 = hq1.b.a();
                        if ((v4_5 == 0) || (v4_5.intValue() != v6_6)) {
                            v1_0.tvHangUp.setVisibility(8);
                        } else {
                            v1_0.tvHangUp.setText(v8_0.getContext().getString(com.yunke.lib_common.R$string.customer_hung_up));
                            v1_0.tvHangUp.setVisibility(0);
                        }
                    } else {
                        v1_0.tvHangUp.setText(v8_0.getContext().getString(com.yunke.lib_common.R$string.hang_up_voluntarily));
                        v1_0.tvHangUp.setVisibility(0);
                    }
                    int v4_14;
                    int v6_10 = com.yunke.lib_common.util.DateUtil.INSTANCE;
                    int v10_0 = new String[0];
                    v1_0.tvTime.setText(v6_10.timeStampToDate(Long.valueOf(((com.yunke.module_api.bean.PotentialCustomerBean) p13).getCallTime()), v10_0));
                    int v4_13 = ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getTipType();
                    long v9_6 = v1_0.tvIntention;
                    if (v4_13 == 0) {
                        v4_14 = 8;
                    } else {
                        android.content.Context v11_0 = v8_0.getContext();
                        v11_0.getClass();
                        v9_6.setText(com.yunke.lib_common.util.CallTagI18n.INSTANCE.localizeByTipType(v11_0, v4_13.intValue()));
                        v4_14 = 0;
                    }
                    int v4_19;
                    v9_6.setVisibility(v4_14);
                    int v4_17 = ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getCallStatus();
                    long v9_8 = com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus();
                    if ((v4_17 == 0) || (v4_17.intValue() != v9_8)) {
                        v4_19 = 0;
                    } else {
                        v4_19 = 1;
                    }
                    long v9_9 = v1_0.tvCallSeconds;
                    if (v4_19 != 0) {
                        v9_9.setVisibility(8);
                    } else {
                        v9_9.setVisibility(0);
                        v1_0.tvCallSeconds.setText(v6_10.timeToString(((long) ((com.yunke.module_api.bean.PotentialCustomerBean) p13).getCallDuration())));
                    }
                    android.widget.LinearLayout v0_0;
                    if (v0_6 == null) {
                        v0_0 = ep3.ic_item_call_out;
                    } else {
                        v0_0 = ep3.ic_item_call_in;
                    }
                    ru1 v5_5;
                    v1_0.ivCallType.setImageResource(v0_0);
                    android.widget.LinearLayout v0_2 = v1_0.ivCallType;
                    if (v4_19 == 0) {
                        v5_5 = 0;
                    } else {
                        v5_5 = android.content.res.ColorStateList.valueOf(fn0.a(v8_0.getContext(), com.yunke.lib_common.R$color.color_FF3042));
                    }
                    v0_2.setImageTintList(v5_5);
                    v1_0.ibCall.setOnClickListener(new ru1(this, p14, ((com.yunke.module_api.bean.PotentialCustomerBean) p13), 0));
                    if (v4_19 != 0) {
                        v1_0.getRoot().setOnClickListener(0);
                        v1_0.getRoot().setClickable(0);
                        return;
                    } else {
                        v1_0.getRoot().setOnClickListener(new ru1(this, p14, ((com.yunke.module_api.bean.PotentialCustomerBean) p13), 1));
                        return;
                    }
                }
            }
            if (v8_1.length() != 0) {
                v5_1 = v8_1;
            }
            v6_17 = tm2.L(v5_1);
        }
    }
}
