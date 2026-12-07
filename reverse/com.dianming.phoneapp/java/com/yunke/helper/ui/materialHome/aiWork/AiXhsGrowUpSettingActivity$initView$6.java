package com.yunke.helper.ui.materialHome.aiWork;
final class AiXhsGrowUpSettingActivity$initView$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity a;

    AiXhsGrowUpSettingActivity$initView$6(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokGrowUpTaskModel p8)
    {
        if (p8) {
            androidx.constraintlayout.widget.ConstraintLayout v0_33 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity v1_0 = 0;
            if (v0_33 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_33 = 0;
            }
            v0_33.etIndustry.setText(p8.getIndustry());
            androidx.constraintlayout.widget.ConstraintLayout v0_14 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.sbDyClickLikeBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "1", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_32 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_32 = 0;
            }
            v0_32.sbDyCollectVideoBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "2", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_36 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_36 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_36 = 0;
            }
            v0_36.sbDyHomeLookVideoBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "3", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_39 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_39 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_39 = 0;
            }
            v0_39.sbDyLocalityBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "4", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_42 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_42 = 0;
            }
            v0_42.sbAdBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "8", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_45 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_45 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_45 = 0;
            }
            v0_45.sbDirectSeedingBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "9", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.sbFilterLiveBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "10", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.sbDyOpenCommentBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "7", p8.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.etLookTime1.setText(String.valueOf(p8.getFrequencyLeft()));
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_11 = 0;
            }
            v0_11.etLookTime2.setText(String.valueOf(p8.getFrequencyRight()));
            androidx.constraintlayout.widget.ConstraintLayout v0_15 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            String v3_10;
            int v4_2 = 0;
            if (p8.getReplyType() != 1) {
                v3_10 = 0;
            } else {
                v3_10 = 1;
            }
            v0_15.allAiCommentTypeRadio.setChecked(v3_10);
            androidx.constraintlayout.widget.ConstraintLayout v0_18 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_18 = 0;
            }
            String v3_12;
            if (p8.getReplyType() == 1) {
                v3_12 = 0;
            } else {
                v3_12 = 1;
            }
            v0_18.allLoCommentTypeRadio.setChecked(v3_12);
            if (p8.getReplyType() != 1) {
                androidx.constraintlayout.widget.ConstraintLayout v0_22 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
                if (v0_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_22 = 0;
                }
                v0_22.clCommentContent.setVisibility(0);
                androidx.constraintlayout.widget.ConstraintLayout v0_26 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
                if (v0_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_26 = 0;
                }
                v0_26.etCommentContent.setText(p8.getReply());
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_29 = com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.P(this.a);
            if (v0_29 != null) {
                v1_0 = v0_29;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (!com.yunke.helper.ui.materialHome.aiWork.AiXhsGrowUpSettingActivity.Q(this.a, "7", p8.getInteraction())) {
                v4_2 = 8;
            }
            v1_0.clAllCommentContent.setVisibility(v4_2);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokGrowUpTaskModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
