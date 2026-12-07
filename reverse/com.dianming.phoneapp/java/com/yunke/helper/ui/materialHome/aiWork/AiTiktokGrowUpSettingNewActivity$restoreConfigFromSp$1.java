package com.yunke.helper.ui.materialHome.aiWork;
final class AiTiktokGrowUpSettingNewActivity$restoreConfigFromSp$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity a;

    AiTiktokGrowUpSettingNewActivity$restoreConfigFromSp$1(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokGrowUpSettingEntity p18)
    {
        try {
            com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.e0(this.a, p18.getId());
            android.widget.EditText v1_4 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
            String v2_1 = 0;
        } catch (Exception) {
            return;
        }
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        String v4_24;
        int v5 = 0;
        if (p18.getId() != null) {
            if (p18.getDiscoverRecommend() != 1) {
                v4_24 = 0;
            } else {
                v4_24 = 1;
            }
        }
        v1_4.sbDiscoverRecommend.setChecked(v4_24);
        android.widget.EditText v1_42 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_42 = 0;
        }
        String v4_32;
        if (p18.getKeywordSearch() != 1) {
            v4_32 = 0;
        } else {
            v4_32 = 1;
        }
        android.widget.EditText v1_88;
        v1_42.sbKeywordSearch.setChecked(v4_32);
        android.widget.EditText v1_71 = p18.getKeywordList();
        if (v1_71 == null) {
            v1_88 = "";
        } else {
            if (v1_71.length() != 0) {
                int v7_16 = p18.getKeywordList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_16);
                android.widget.EditText v1_85 = kotlin.text.StringsKt.split$default(v7_16, new String[] {","}), 0, 0, 6, 0);
                String v4_46 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_85, 10));
                android.widget.EditText v1_86 = v1_85.iterator();
                while (v1_86.hasNext()) {
                    v4_46.add(kotlin.text.StringsKt.trim(((String) v1_86.next())).toString());
                }
                java.util.ArrayList v8_2 = new java.util.ArrayList();
                android.widget.EditText v1_87 = v4_46.iterator();
                while (v1_87.hasNext()) {
                    String v4_48 = v1_87.next();
                    if (((String) v4_48).length() > 0) {
                        v8_2.add(v4_48);
                    }
                }
                v1_88 = kotlin.collections.CollectionsKt.joinToString$default(v8_2, "、", 0, 0, 0, 0, 0, 62, 0);
            } else {
            }
        }
        String v4_1 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v4_1.etKeywordSearch.setText(v1_88);
        android.widget.EditText v1_2 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.etSingleItemBrowseLimitValue.setText(String.valueOf(p18.getKeywordViewCount()));
        android.widget.EditText v1_6 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        v1_6.etDiscoverVideoBrowseLimitValue.setText(String.valueOf(p18.getDiscoverVideoViewCount()));
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.i0(this.a);
        android.widget.EditText v1_11 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        String v4_8;
        if (p18.getLiveEnable() != 1) {
            v4_8 = 0;
        } else {
            v4_8 = 1;
        }
        v1_11.sbLiveRecommend.setChecked(v4_8);
        android.widget.EditText v1_14 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_14 = 0;
        }
        v1_14.etLiveFollowRate.setText(String.valueOf(p18.getLiveFollowRate()));
        android.widget.EditText v1_17 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_17 = 0;
        }
        v1_17.etLiveBrowseDurationMin.setText(String.valueOf(p18.getLiveStayMin()));
        android.widget.EditText v1_20 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_20 = 0;
        }
        v1_20.etLiveBrowseDurationMax.setText(String.valueOf(p18.getLiveStayMax()));
        android.widget.EditText v1_23 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_23 = 0;
        }
        String v4_19;
        v1_23.etLiveLikeWavesValue.setText(String.valueOf(p18.getLiveLikeWave()));
        if (p18.getLiveEnable() != 1) {
            v4_19 = 0;
        } else {
            v4_19 = 1;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.g0(this.a, v4_19);
        android.widget.EditText v1_27 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_27 = 0;
        }
        String v4_23;
        if (p18.getId() != null) {
            if (p18.getCommentEnable() != 1) {
                v4_23 = 0;
            } else {
                v4_23 = 1;
            }
        }
        v1_27.sbCommentSetting.setChecked(v4_23);
        android.widget.EditText v1_30 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_30 = 0;
        }
        android.widget.EditText v1_33;
        v1_30.etCommentRate.setText(String.valueOf(p18.getCommentRate()));
        android.widget.EditText v1_32 = p18.getCommentType();
        if ((v1_32 != 1) && (v1_32 == 2)) {
            v1_33 = 0;
        } else {
            v1_33 = 1;
        }
        int v7_1 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v7_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_1 = 0;
        }
        v7_1.contentModeChooseComment.setMode(v1_33);
        android.widget.EditText v1_34 = p18.getCommentContent();
        if (v1_34 != null) {
            if (v1_34.length() != 0) {
                android.widget.EditText v1_38 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
                if (v1_38 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_38 = 0;
                }
                v1_38.contentModeChooseComment.setInputContent(p18.getCommentContent());
            } else {
            }
        }
        int v7_5;
        if (p18.getCommentEnable() != 1) {
            v7_5 = 0;
        } else {
            v7_5 = 1;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.f0(this.a, v7_5);
        android.widget.EditText v1_43 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_43 = 0;
        }
        int v7_7;
        if (p18.getDmEnable() != 1) {
            v7_7 = 0;
        } else {
            v7_7 = 1;
        }
        v1_43.sbMessageSetting.setChecked(v7_7);
        android.widget.EditText v1_46 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_46 = 0;
        }
        v1_46.etMessageRate.setText(String.valueOf(p18.getDmRate()));
        android.widget.EditText v1_49 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_49 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_49 = 0;
        }
        int v7_12;
        if (p18.getId() != null) {
            if (p18.getDmSkipEnterprise() != 1) {
                v7_12 = 0;
            } else {
                v7_12 = 1;
            }
        }
        v1_49.sbMessageSkipVerified.setChecked(v7_12);
        android.widget.EditText v1_53 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_53 = 0;
        }
        int v7_15;
        if (p18.getId() != null) {
            if (p18.getDmSkipReplied() != 1) {
                v7_15 = 0;
            } else {
                v7_15 = 1;
            }
        }
        android.widget.EditText v1_56;
        v1_53.sbMessageFilterExecuted.setChecked(v7_15);
        android.widget.EditText v1_55 = p18.getDmType();
        if ((v1_55 != 1) && (v1_55 == 2)) {
            v1_56 = 0;
        } else {
            v1_56 = 1;
        }
        String v4_30 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v4_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_30 = 0;
        }
        v4_30.contentModeChooseMessage.setMode(v1_56);
        android.widget.EditText v1_57 = p18.getDmContent();
        if (v1_57 != null) {
            if (v1_57.length() != 0) {
                android.widget.EditText v1_60 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
                if (v1_60 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_60 = 0;
                }
                v1_60.contentModeChooseMessage.setInputContent(p18.getDmContent());
            } else {
            }
        }
        if (p18.getDmEnable() == 1) {
            v5 = 1;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.h0(this.a, v5);
        android.widget.EditText v1_64 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_64 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_64 = 0;
        }
        v1_64.etLikeVideoPercent.setText(String.valueOf(p18.getLikeRate()));
        android.widget.EditText v1_67 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_67 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_67 = 0;
        }
        v1_67.etCollectVideoPercent.setText(String.valueOf(p18.getCollectRate()));
        android.widget.EditText v1_70 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_70 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_70 = 0;
        }
        v1_70.etForwardSharePercent.setText(String.valueOf(p18.getShareRate()));
        android.widget.EditText v1_74 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_74 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_74 = 0;
        }
        v1_74.etFollowAuthorPercent.setText(String.valueOf(p18.getFollowAfterInteractRate()));
        android.widget.EditText v1_77 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_77 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_77 = 0;
        }
        v1_77.etDiscoverVideoBrowseDurationMin.setText(String.valueOf(p18.getBrowseDurationMin()));
        android.widget.EditText v1_81 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.d0(this.a);
        if (v1_81 != null) {
            v2_1 = v1_81;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_1.etDiscoverVideoBrowseDurationMax.setText(String.valueOf(p18.getBrowseDurationMax()));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokGrowUpSettingEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
