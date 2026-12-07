package com.yunke.helper.ui.materialHome;
final class HomeFloatWindowSettingActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity a;

    HomeFloatWindowSettingActivity$initLiveData$1(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.FunctionalFrequencyModel p12)
    {
        android.widget.EditText v1_41 = 8;
        com.yunke.helper.ui.databinding.ActivityHomeFloatWindowSettingBinding v3 = 0;
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.T(this.a))) {
            android.widget.EditText v0_2 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            int v5_3;
            if (p12 == null) {
                v5_3 = 8;
            } else {
                v5_3 = 0;
            }
            v0_2.groupEnterpriseFrequency.setVisibility(v5_3);
        }
        if (p12 != null) {
            int v5_15;
            android.widget.EditText v0_5 = this.a;
            if (com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).f()) {
                v5_15 = 0;
            } else {
                int v5_13 = p12.getFrequencyUnified();
                if ((v5_13 == 0) || (v5_13.intValue() != 0)) {
                } else {
                    v5_15 = 1;
                }
            }
            v0_5.o0(v5_15);
            int v5_16 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v5_16 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_16 = 0;
            }
            int v5_17 = v5_16.slUpdate;
            double v7_0 = p12.getFrequencyUnified();
            if ((v7_0 != 0) && ((v7_0.intValue() == 0) && (!com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).f()))) {
                v1_41 = 0;
            }
            v5_17.setVisibility(v1_41);
            android.widget.EditText v1_42 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_42 = 0;
            }
            v1_42.editAiContent.setText(String.valueOf(p12.getCompany_daily_user_ai_quota()));
            if (p12.getCompany_daily_user_ai_quota() != null) {
                android.widget.EditText v1_45 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
                if (v1_45 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_45 = 0;
                }
                android.widget.EditText v1_46 = v1_45.tvAiMoney;
                String v2_36 = p12.getCompany_daily_user_ai_quota();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_36);
                String v2_41 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) v2_36.intValue()) / 4636737291354636288))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_41, "format(format, *args)");
                int v5_21 = new StringBuilder();
                v5_21.append("约合人民币");
                v5_21.append(v2_41);
                v5_21.append("元");
                v1_46.setText(v5_21.toString());
            }
            android.widget.EditText v1_0 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            v1_0.editAddMax.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getAddFriendCountDay()));
            android.widget.EditText v1_2 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_2 = 0;
            }
            v1_2.tvAddMaxHint.setText("建议总数不超过200个");
            android.widget.EditText v1_4 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            v1_4.editAddBatch.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getAddFriendCountBatch()));
            android.widget.EditText v1_6 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_6 = 0;
            }
            android.widget.EditText v1_11;
            v1_6.tvAddBatchHint.setText("建议不超过30个");
            if ((com.yunke.common.net.PrivateDomainAddress.a.a()) || (p12.getAddFriendBatchSearchCount() != 0)) {
                v1_11 = p12.getAddFriendBatchSearchCount();
            } else {
                v1_11 = 60;
            }
            String v2_8 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v2_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_8 = 0;
            }
            v2_8.editAddSearchBatch.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(v1_11));
            android.widget.EditText v1_13 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_13 = 0;
            }
            v1_13.tvAddSearchBatchHint.setText("建议不超过60个");
            android.widget.EditText v1_15 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_15 = 0;
            }
            v1_15.editAddTimeLeft.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getAddFriendBatchIntervalLeft()));
            android.widget.EditText v1_17 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_17 = 0;
            }
            v1_17.editAddTimeRight.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getAddFriendBatchIntervalRight()));
            android.widget.EditText v1_19 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_19 = 0;
            }
            v1_19.editAutoAdd.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getAutoVerifyCountDay()));
            android.widget.EditText v1_21 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_21 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_21 = 0;
            }
            v1_21.tvAutoAddHint.setText("建议总数不超过180个");
            android.widget.EditText v1_23 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_23 = 0;
            }
            v1_23.editMessageTimeLeft.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getBatchMsgIntervalLeft()));
            android.widget.EditText v1_25 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_25 = 0;
            }
            v1_25.editMessageTimeRight.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getBatchMsgIntervalRight()));
            android.widget.EditText v1_27 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_27 = 0;
            }
            v1_27.tvMessageTimeHint.setText("建议间隔范围在3~10秒之间");
            android.widget.EditText v1_29 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_29 = 0;
            }
            v1_29.editMessageBatch.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getBatchMsgCountHour()));
            android.widget.EditText v1_31 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_31 = 0;
            }
            v1_31.tvMessageBatchHint.setText("建议不超过800条");
            android.widget.EditText v1_33 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_33 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_33 = 0;
            }
            v1_33.editMessageMax.setText(com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.U(v0_5).c(p12.getBatchMsgCountDay()));
            android.widget.EditText v1_35 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_35 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_35 = 0;
            }
            v1_35.editAssfriendBatch.setText(String.valueOf(p12.getAssFriendCountHour()));
            android.widget.EditText v1_37 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_37 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_37 = 0;
            }
            v1_37.tvAssfriendBatchHint.setText("建议不超过50个，防止被封号");
            android.widget.EditText v1_39 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v1_39 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_39 = 0;
            }
            v1_39.editAssfriendTimeLeft.setText(String.valueOf(p12.getAssFriendIntervalLeft()));
            android.widget.EditText v0_6 = com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity.S(v0_5);
            if (v0_6 != null) {
                v3 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.editAssfriendTimeRight.setText(String.valueOf(p12.getAssFriendIntervalRight()));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.FunctionalFrequencyModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
