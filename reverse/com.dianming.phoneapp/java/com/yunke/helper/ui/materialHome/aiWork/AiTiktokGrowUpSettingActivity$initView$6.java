package com.yunke.helper.ui.materialHome.aiWork;
final class AiTiktokGrowUpSettingActivity$initView$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity a;

    AiTiktokGrowUpSettingActivity$initView$6(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokGrowUpTaskModel p9)
    {
        if (p9) {
            androidx.constraintlayout.widget.ConstraintLayout v0_33 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity v1_0 = 0;
            if (v0_33 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_33 = 0;
            }
            v0_33.etIndustry.setText(p9.getIndustry());
            androidx.constraintlayout.widget.ConstraintLayout v0_13 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.sbDyClickLikeBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "1", p9.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_32 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_32 = 0;
            }
            v0_32.sbDyCollectVideoBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "2", p9.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_36 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_36 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_36 = 0;
            }
            v0_36.sbDyHomeLookVideoBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "3", p9.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_39 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_39 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_39 = 0;
            }
            v0_39.sbDyLocalityBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "4", p9.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_42 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_42 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_42 = 0;
            }
            v0_42.sbDirectSeedingClickLikeBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "6", p9.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_45 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_45 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_45 = 0;
            }
            v0_45.sbDirectSeedingBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "5", p9.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.sbDyOpenCommentBtn.setChecked(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "7", p9.getInteraction()));
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.etLookTime1.setText(String.valueOf(p9.getFrequencyLeft()));
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.etLookTime2.setText(String.valueOf(p9.getFrequencyRight()));
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_11 = 0;
            }
            int v3_8;
            int v4_1 = 0;
            if (p9.getReplyType() != 1) {
                v3_8 = 0;
            } else {
                v3_8 = 1;
            }
            v0_11.allAiCommentTypeRadio.setChecked(v3_8);
            androidx.constraintlayout.widget.ConstraintLayout v0_15 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_15 = 0;
            }
            int v3_10;
            if (p9.getReplyType() == 1) {
                v3_10 = 0;
            } else {
                v3_10 = 1;
            }
            v0_15.allLoCommentTypeRadio.setChecked(v3_10);
            if (p9.getReplyType() != 1) {
                androidx.constraintlayout.widget.ConstraintLayout v0_19 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_19 = 0;
                }
                v0_19.clCommentContent.setVisibility(0);
                androidx.constraintlayout.widget.ConstraintLayout v0_22 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
                if (v0_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_22 = 0;
                }
                v0_22.etCommentContent.setText(p9.getReply());
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_25 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_25 = 0;
            }
            int v3_14;
            if (!com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "7", p9.getInteraction())) {
                v3_14 = 8;
            } else {
                v3_14 = 0;
            }
            v0_25.clAllCommentContent.setVisibility(v3_14);
            androidx.constraintlayout.widget.ConstraintLayout v0_29 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.P(this.a);
            if (v0_29 != null) {
                v1_0 = v0_29;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (!com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Q(this.a, "5", p9.getInteraction())) {
                v4_1 = 8;
            }
            v1_0.clDyDirectSeedingClickLike.setVisibility(v4_1);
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
