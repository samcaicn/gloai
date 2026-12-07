package com.yunke.helper.ui.materialHome.aiWork;
final class AiSnsSettingActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity a;

    AiSnsSettingActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AiSnsInteractionInfoEntity p10)
    {
        if (p10 != null) {
            com.zhy.view.flowlayout.TagFlowLayout v0_4 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.M(this.a);
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity v3_1;
            int v4_2 = 0;
            if (p10.getRange() != 1) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            v0_4.allRadio.setChecked(v3_1);
            com.zhy.view.flowlayout.TagFlowLayout v0_2 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.M(this.a);
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity v3_3;
            if (p10.getRange() != 2) {
                v3_3 = 0;
            } else {
                v3_3 = 1;
            }
            v0_2.labelRadio.setChecked(v3_3);
            com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.T(this.a, (p10.getFrequency() - 1));
            com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.U(this.a, p10.getLike());
            if (!android.text.TextUtils.isEmpty(p10.getLabels())) {
                com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.V(this.a, new java.util.ArrayList());
                com.zhy.view.flowlayout.TagFlowLayout v0_11 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.P(this.a);
                if (v0_11 != null) {
                    com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity v3_9 = p10.getLabels();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "it.labels");
                    v0_11.addAll(new kotlin.text.Regex(",").split(v3_9, 0));
                }
                com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.R(this.a);
                com.zhy.view.flowlayout.TagFlowLayout v0_14 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.M(this.a);
                if (v0_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_14 = 0;
                }
                v0_14.glLable.setVisibility(0);
            }
            java.util.Set v10_2 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.S(this.a, p10.getNoReplyIds());
            com.zhy.view.flowlayout.TagFlowLayout v0_18 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.N(this.a);
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_18 = 0;
            }
            com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity v3_11 = this.a;
            com.zhy.view.flowlayout.TagFlowLayout v0_21 = v0_18.getData().iterator();
            while (v0_21.hasNext()) {
                boolean v5_8 = v0_21.next();
                int v6_2 = (v4_2 + 1);
                if (v4_2 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                boolean v5_0 = ((com.yunke.common.net.entity.StringIdNameEntity) v5_8);
                boolean v7_0 = com.yunke.helper.ui.materialHome.aiWork.AiSnsSettingActivity.N(v3_11);
                if (!v7_0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v7_0 = 0;
                }
                int v4_1;
                int v4_0 = v7_0.getViewByPosition(v4_2, 2131364754);
                if (!(v4_0 instanceof com.kyleduo.switchbutton.SwitchButton)) {
                    v4_1 = 0;
                } else {
                    v4_1 = ((com.kyleduo.switchbutton.SwitchButton) v4_0);
                }
                if (v4_1 != 0) {
                    v4_1.setChecked(v10_2.contains(v5_0.getId()));
                }
                v4_2 = v6_2;
            }
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AiSnsInteractionInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
