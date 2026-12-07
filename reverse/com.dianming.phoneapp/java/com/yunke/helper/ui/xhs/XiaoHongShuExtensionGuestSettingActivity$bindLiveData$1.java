package com.yunke.helper.ui.xhs;
final class XiaoHongShuExtensionGuestSettingActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity a;

    XiaoHongShuExtensionGuestSettingActivity$bindLiveData$1(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p26)
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_30 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p26, "it");
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.p0(v2_30, p26);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_115 = this.a.Q0();
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v3_0 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.i0(this.a);
        String v4_1 = new StringBuilder();
        v4_1.append("commentFilterWords");
        v4_1.append(v3_0);
        com.yunke.util.j.a(v2_115, v4_1.toString());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_38 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        com.yunke.helper.ui.databinding.ActivityXhsSettingExtensionGuestBinding v3_2 = 0;
        if (v2_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_38 = 0;
        }
        v2_38.etIndustry.setText(p26.getIndustry());
        if (!android.text.TextUtils.isEmpty(p26.getIdentity())) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_79 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
            if (v2_79 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_79 = 0;
            }
            v2_79.etStatusIndustry.setText(p26.getIdentity());
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_96 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
            if (v2_96 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_96 = 0;
            }
            v2_96.etCommunicationStyleIndustry.setText(p26.getStyle());
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_110 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_110 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_110 = 0;
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_112 = v2_110.etIndustry;
        int v6_5 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v6_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        v2_112.setSelection(v6_5.etIndustry.getText().length());
        int v6_2 = 0;
        if ((!p26.getKeywords().isEmpty()) && (com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.h0(this.a).size() == 0)) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_120 = p26.getKeywords().size();
            int v8_10 = 0;
            while (v8_10 < v2_120) {
                int v9_8 = this.a.Q0();
                int v10_24 = p26.getKeywords().get(v8_10);
                String v11_4 = new StringBuilder();
                v11_4.append("commentFilterWords");
                v11_4.append(v10_24);
                com.yunke.util.j.a(v9_8, v11_4.toString());
                String v11_6 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v11_6.setName(((String) p26.getKeywords().get(v8_10)));
                v11_6.setChoose(1);
                int v9_13 = this.a.Q0();
                int v10_27 = com.yunke.util.GsonUtils.a.d(v11_6);
                com.yunke.repository.db.table.TokerTiktokLabelModel v12_4 = new StringBuilder();
                v12_4.append("commentFilterWords");
                v12_4.append(v10_27);
                com.yunke.util.j.a(v9_13, v12_4.toString());
                com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.h0(this.a).add(v11_6);
                v8_10++;
            }
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.f0(this.a);
        }
        if ((!p26.getLocations().isEmpty()) && (com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.k0(this.a).size() == 0)) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_5 = p26.getLocations().size();
            int v5_0 = 0;
            while (v5_0 < v2_5) {
                int v8_2 = this.a.Q0();
                int v9_2 = p26.getLocations().get(v5_0);
                int v10_20 = new StringBuilder();
                v10_20.append("positionFilterWords");
                v10_20.append(v9_2);
                com.yunke.util.j.a(v8_2, v10_20.toString());
                com.yunke.repository.db.table.TokerTiktokLabelModel v12_1 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v12_1.setName(((String) p26.getLocations().get(v5_0)));
                v12_1.setChoose(1);
                int v8_7 = this.a.Q0();
                int v9_5 = com.yunke.util.GsonUtils.a.d(v12_1);
                int v10_22 = new StringBuilder();
                v10_22.append("positionFilterWords");
                v10_22.append(v9_5);
                com.yunke.util.j.a(v8_7, v10_22.toString());
                com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.k0(this.a).add(v12_1);
                v5_0++;
            }
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.n0(this.a);
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_8 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_8 = 0;
        }
        v2_8.clToday.setOnClickListener(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.l0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_11 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        v2_11.cl3Day.setOnClickListener(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.l0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_14 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_14 = 0;
        }
        v2_14.cl7Day.setOnClickListener(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.l0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_17 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_17 = 0;
        }
        v2_17.cl15Day.setOnClickListener(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.l0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_20 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_20 = 0;
        }
        v2_20.etLookTime1.setText(String.valueOf(p26.getExecuteFrequencyMin()));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_23 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_23 = 0;
        }
        v2_23.etLookTime2.setText(String.valueOf(p26.getExecuteFrequencyMax()));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_26 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_26 = 0;
        }
        v2_26.clAddWomanOrMan.k(0, p26.getSex());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_29 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_29 = 0;
        }
        v2_29.clAddTypeSearch.i(p26.getSearchContentType(), 0);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_34 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_34 = 0;
        }
        v2_34.clClickFrequency.k(1, p26.getLikeFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_37 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_37 = 0;
        }
        v2_37.clReplyFrequency.k(2, p26.getReplyFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_41 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_41 = 0;
        }
        v2_41.clPrivateLetterFrequency.k(3, p26.getMessageFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_44 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_44 = 0;
        }
        v2_44.clFollowFrequency.k(4, p26.getFollowFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_47 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_47 = 0;
        }
        v2_47.viewSettingOneNumber.t(p26.getFollowMax(), 0);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_50 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_50 = 0;
        }
        int v5_22;
        int v10_1 = 8;
        if (p26.getFollowerMinSwitch() != 0) {
            v5_22 = 0;
        } else {
            v5_22 = 8;
        }
        v2_50.chooseFansView.setVisibility(v5_22);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_53 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_53 = 0;
        }
        int v5_24;
        if (p26.getFollowerMinSwitch() == 0) {
            v5_24 = 0;
        } else {
            v5_24 = 1;
        }
        v2_53.sbChooseFansBtn.setChecked(v5_24);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_57 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_57 = 0;
        }
        v2_57.chooseFansView.settingBean(p26.getFollowerMin());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_60 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_60 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_60 = 0;
        }
        int v5_27;
        if (p26.getAgeGroupSwitch() == 0) {
            v5_27 = 0;
        } else {
            v5_27 = 1;
        }
        v2_60.sbAgeBtn.setChecked(v5_27);
        if (p26.getAgeGroupSwitch() == 1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_64 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
            if (v2_64 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_64 = 0;
            }
            v2_64.ageView.d(p26.getAgeGroupMin(), p26.getAgeGroupMax());
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_67 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_67 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_67 = 0;
        }
        if (p26.getAgeGroupSwitch() != 0) {
            v10_1 = 0;
        }
        v2_67.ageView.setVisibility(v10_1);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_71 = this.a.Q0();
        int v5_30 = p26.getPublicationDay();
        int v10_3 = new StringBuilder();
        v10_3.append("it.publicationDay=");
        v10_3.append(v5_30);
        com.yunke.util.j.a(v2_71, v10_3.toString());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_72 = p26.getPublicationDay();
        if (v2_72 == -1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_74 = this.a;
            int v10_4 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_74);
            if (v10_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_4 = 0;
            }
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.r0(v2_74, v10_4.clNoLimit.getId());
        } else {
            if (v2_72 == null) {
                com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_75 = this.a;
                int v10_7 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_75);
                if (v10_7 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v10_7 = 0;
                }
                com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.r0(v2_75, v10_7.clToday.getId());
            } else {
                if (v2_72 == 1) {
                    com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_77 = this.a;
                    int v10_10 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_77);
                    if (v10_10 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v10_10 = 0;
                    }
                    com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.r0(v2_77, v10_10.cl3Day.getId());
                } else {
                    if (v2_72 == 2) {
                        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_78 = this.a;
                        int v10_13 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_78);
                        if (v10_13 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v10_13 = 0;
                        }
                        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.r0(v2_78, v10_13.cl7Day.getId());
                    } else {
                        if (v2_72 == 3) {
                            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_80 = this.a;
                            int v10_16 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_80);
                            if (v10_16 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v10_16 = 0;
                            }
                            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.r0(v2_80, v10_16.cl15Day.getId());
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_81 = p26.getCommentDay();
        if (v2_81 == -1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_82 = this.a;
            int v5_33 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_82);
            if (v5_33 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_33 = 0;
            }
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.o0(v2_82, v5_33.clCommentTimeNoLimit.getId());
        } else {
            if (v2_81 == null) {
                com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_83 = this.a;
                int v5_36 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_83);
                if (v5_36 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_36 = 0;
                }
                com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.o0(v2_83, v5_36.clCommentTimeToday.getId());
            } else {
                if (v2_81 == 1) {
                    com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_85 = this.a;
                    int v5_39 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_85);
                    if (v5_39 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_39 = 0;
                    }
                    com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.o0(v2_85, v5_39.clCommentTime3Day.getId());
                } else {
                    if (v2_81 == 2) {
                        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_86 = this.a;
                        int v5_42 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_86);
                        if (v5_42 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v5_42 = 0;
                        }
                        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.o0(v2_86, v5_42.clCommentTime7Day.getId());
                    } else {
                        if (v2_81 == 3) {
                            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_87 = this.a;
                            int v5_45 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(v2_87);
                            if (v5_45 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v5_45 = 0;
                            }
                            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.o0(v2_87, v5_45.clCommentTime15Day.getId());
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_89 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_89 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_89 = 0;
        }
        int v5_49;
        if (p26.getSkipAuthorSwitch() == 0) {
            v5_49 = 0;
        } else {
            v5_49 = 1;
        }
        v2_89.sbSkipAuthor.setChecked(v5_49);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_93 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_93 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_93 = 0;
        }
        int v5_51;
        if (p26.getFilterExecutedSwitch() == 0) {
            v5_51 = 0;
        } else {
            v5_51 = 1;
        }
        v2_93.sbTaskOtherBtn.setChecked(v5_51);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_97 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_97 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_97 = 0;
        }
        int v5_53;
        if (p26.getFilterAdsSponsor() == 0) {
            v5_53 = 0;
        } else {
            v5_53 = 1;
        }
        v2_97.sbTaskAdBtn.setChecked(v5_53);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_100 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_100 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_100 = 0;
        }
        int v5_55;
        if (p26.getDirectMsgSwitch() != 1) {
            v5_55 = 0;
        } else {
            v5_55 = 1;
        }
        v2_100.sendPrivateMsgTypeRadio.setChecked(v5_55);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_103 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_103 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_103 = 0;
        }
        if (p26.getCommentSwitch() == 1) {
            v6_2 = 1;
        }
        v2_103.sendCommentTypeRadio.setChecked(v6_2);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_106 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.g0(this.a);
        if (v2_106 != null) {
            v3_2 = v2_106;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_2.typeChooseCommentView.settingFirstBean(p26);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokTaskConfigModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
