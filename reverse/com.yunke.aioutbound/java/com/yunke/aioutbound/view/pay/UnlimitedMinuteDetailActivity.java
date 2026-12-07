package com.yunke.aioutbound.view.pay;
public final class UnlimitedMinuteDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity {

    public UnlimitedMinuteDetailActivity()
    {
        return;
    }

    public void initData()
    {
        android.widget.LinearLayout v0_15;
        android.widget.LinearLayout v0_12 = this.getIntent().getSerializableExtra("extra_company_balance");
        if (!(v0_12 instanceof com.yunke.module_api.bean.CompanyBalanceBean)) {
            v0_15 = 0;
        } else {
            v0_15 = ((com.yunke.module_api.bean.CompanyBalanceBean) v0_12);
        }
        int v1_0 = this.getContext();
        int v9_4 = ((com.yunke.aioutbound.databinding.ActivityMinuteDetailBinding) this.viewBinding());
        v1_0.getClass();
        if (v9_4 != 0) {
            int v2 = 0;
            if (v0_15 != null) {
                int v5_1;
                String v4_1 = v1_0.getString(com.yunke.lib_common.R$string.minutes);
                v4_1.getClass();
                int v6_0 = 1;
                if (v0_15.getDeductStrategy() != 0) {
                    v5_1 = 0;
                } else {
                    v5_1 = 1;
                }
                android.widget.TextView v8_0;
                if (v5_1 == 0) {
                    v8_0 = com.yunke.lib_common.R$color.minute_gray_700;
                } else {
                    v8_0 = com.yunke.lib_common.R$color.minute_gray_400;
                }
                v9_4.tvPersonalTip.setTextColor(fn0.a(v1_0, v8_0));
                if (v0_15.getDeductStrategy() != 1) {
                    v6_0 = 0;
                }
                android.widget.TextView v8_2;
                if (v6_0 == 0) {
                    v8_2 = com.yunke.lib_common.R$color.minute_gray_700;
                } else {
                    v8_2 = com.yunke.lib_common.R$color.minute_gray_400;
                }
                int v6_1;
                v9_4.tvCompanyTip.setTextColor(fn0.a(v1_0, v8_2));
                v9_4.cardEffective.setVisibility(0);
                v9_4.tvEffectiveTitle.setText(v1_0.getString(com.yunke.lib_common.R$string.minute_detail));
                int v7_6 = (v0_15.getCustomizeMinutes() + v0_15.getMinutes());
                android.widget.LinearLayout v0_14 = (v0_15.getUserCustomizeMinutes() + v0_15.getUserMinutes());
                int v1_8 = v9_4.rowEffectiveCompany;
                v1_8.getClass();
                android.widget.TextView v8_5 = v9_4.tvEffectiveCompany;
                v8_5.getClass();
                bm2.a(v1_8, v8_5, v7_6, v4_1, v6_0);
                int v1_9 = v9_4.rowEffectivePersonal;
                v1_9.getClass();
                android.widget.TextView v8_6 = v9_4.tvEffectivePersonal;
                v8_6.getClass();
                bm2.a(v1_9, v8_6, v0_14, v4_1, v5_1);
                if (v6_0 == 0) {
                    v6_1 = 8;
                } else {
                    v6_1 = 0;
                }
                int v5_2;
                v9_4.tvCompanyDisabledTag.setVisibility(v6_1);
                if (v5_1 == 0) {
                    v5_2 = 8;
                } else {
                    v5_2 = 0;
                }
                v9_4.tvPersonalDisabledTag.setVisibility(v5_2);
                int v1_12 = v9_4.tvEffectiveTotal;
                int v7_7 = (v7_6 + v0_14);
                android.widget.LinearLayout v0_17 = new StringBuilder();
                v0_17.append(v7_7);
                v0_17.append(v4_1);
                v1_12.setText(v0_17.toString());
                v9_4.rowEffectiveTip.setVisibility(8);
                v9_4.cardPending.setVisibility(8);
                if ((v9_4.rowEffectiveCompany.getVisibility() != 0) && (v9_4.rowEffectivePersonal.getVisibility() != 0)) {
                    v9_4.cardEffective.setVisibility(8);
                }
                if ((v9_4.rowPendingCompany.getVisibility() != 0) && (v9_4.rowPendingPersonal.getVisibility() != 0)) {
                    v9_4.cardPending.setVisibility(8);
                }
                if ((v9_4.cardEffective.getVisibility() == 0) || (v9_4.cardPending.getVisibility() == 0)) {
                    v2 = 8;
                }
                v9_4.emptyState.setVisibility(v2);
                return;
            } else {
                v9_4.cardEffective.setVisibility(8);
                v9_4.cardPending.setVisibility(8);
                v9_4.emptyState.setVisibility(0);
                return;
            }
        } else {
            return;
        }
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        int v2_2 = this.getToolBarView();
        if (v2_2 != 0) {
            String v0_1 = this.getString(com.yunke.lib_common.R$string.minute_detail_unlimited);
            v0_1.getClass();
            v2_2.setTitleText(v0_1);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v1_1 = this.getToolBarView();
        if (v1_1 != null) {
            v1_1.setMenuLayoutVisibility(8);
        }
        return;
    }

    public void setListener()
    {
        return;
    }
}
