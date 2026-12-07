package com.yunke.helper.ui.followersWork.tiktok;
final class TiktokFollowerSettingActivity$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity a;

    TiktokFollowerSettingActivity$bindLiveData$2(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokFollowersTaskModel p24)
    {
        String v2_19 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p24, "it");
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.T(v2_19, p24);
        String v2_35 = this.a.d0();
        com.yunke.helper.ui.databinding.ActivityTiktokFollowersSettingBinding v3_0 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a);
        String v4_1 = new StringBuilder();
        v4_1.append("commentFilterWords");
        v4_1.append(v3_0);
        com.yunke.util.j.a(v2_35, v4_1.toString());
        String v2_21 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        com.yunke.helper.ui.databinding.ActivityTiktokFollowersSettingBinding v3_1 = 0;
        if (v2_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_21 = 0;
        }
        v2_21.etIndustry.setText(p24.getTarget());
        String v2_24 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v2_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_24 = 0;
        }
        String v2_25 = v2_24.etIndustry;
        int v6_2 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v6_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        v2_25.setSelection(v6_2.etIndustry.getText().length());
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_17 = this.a.c0(p24.getCommentFilterWords());
        if ((!v1_17.isEmpty()) && (com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.Q(this.a).size() == 0)) {
            String v2_32 = v1_17.size();
            int v7 = 0;
            while (v7 < v2_32) {
                java.util.List v8_1 = this.a.d0();
                String v9_0 = v1_17.get(v7);
                com.yunke.repository.db.table.TokerTiktokLabelModel v10_1 = new StringBuilder();
                v10_1.append("commentFilterWords");
                v10_1.append(v9_0);
                com.yunke.util.j.a(v8_1, v10_1.toString());
                com.yunke.repository.db.table.TokerTiktokLabelModel v10_3 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v10_3.setName(((String) v1_17.get(v7)));
                v10_3.setChoose(1);
                java.util.List v8_5 = this.a.d0();
                String v9_3 = com.yunke.util.GsonUtils.a.d(v10_3);
                StringBuilder v11_2 = new StringBuilder();
                v11_2.append("commentFilterWords");
                v11_2.append(v9_3);
                com.yunke.util.j.a(v8_5, v11_2.toString());
                com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.Q(this.a).add(v10_3);
                v7++;
            }
            com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.O(this.a);
        }
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_19 = this.a;
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.S(v1_19, com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(v1_19).getType());
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_21 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_21 = 0;
        }
        v1_21.viewFollowChooseTask.settingBean(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getType());
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_24 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_24 = 0;
        }
        v1_24.followNumberView.d(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getFollowMin(), com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getFollowMax());
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_2 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.etLookTime1.setText(String.valueOf(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getFrequencyLeft()));
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_5 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v1_5.etLookTime2.setText(String.valueOf(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getFrequencyRight()));
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_8 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        v1_8.typeChooseCommentGrow.m(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getPmMethod(), 1);
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_11 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        v1_11.typeChooseCommentGrow.setContent(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getPmScript());
        com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView v1_14 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_14 != null) {
            v3_1 = v1_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_1.typeChooseFollowerFrom.setChooseIdStr(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.R(this.a).getFollowSource());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokFollowersTaskModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
