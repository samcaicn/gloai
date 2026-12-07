package com.yunke.helper.ui.tiktok;
final class TiktokTokerVideoCityActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity a;

    TiktokTokerVideoCityActivity$bindLiveData$1(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p26)
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_32 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p26, "it");
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.o0(v2_32, p26);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_121 = this.a.O0();
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v3_0 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.h0(this.a);
        String v4_1 = new StringBuilder();
        v4_1.append("commentFilterWords");
        v4_1.append(v3_0);
        com.yunke.util.j.a(v2_121, v4_1.toString());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_39 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v3_2 = 0;
        if (v2_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_39 = 0;
        }
        v2_39.etIndustry.setText(p26.getIndustry());
        if (!android.text.TextUtils.isEmpty(p26.getIdentity())) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_83 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
            if (v2_83 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_83 = 0;
            }
            v2_83.etStatusIndustry.setText(p26.getIdentity());
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_98 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
            if (v2_98 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_98 = 0;
            }
            v2_98.etCommunicationStyleIndustry.setText(p26.getStyle());
        }
        if (!android.text.TextUtils.isEmpty(p26.getPosition())) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_116 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
            if (v2_116 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_116 = 0;
            }
            v2_116.tvPostion.setText(p26.getPosition());
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_119 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
            if (v2_119 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_119 = 0;
            }
            v2_119.tvPostion.setTextColor(androidx.core.content.ContextCompat.getColor(this.a, 2131100632));
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_123 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_123 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_123 = 0;
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_124 = v2_123.etIndustry;
        int v6_9 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v6_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_9 = 0;
        }
        v2_124.setSelection(v6_9.etIndustry.getText().length());
        int v6_1 = 0;
        if ((!p26.getKeywords().isEmpty()) && (com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.g0(this.a).size() == 0)) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_6 = p26.getKeywords().size();
            int v8_0 = 0;
            while (v8_0 < v2_6) {
                int v9_8 = this.a.O0();
                int v10_24 = p26.getKeywords().get(v8_0);
                String v11_4 = new StringBuilder();
                v11_4.append("commentFilterWords");
                v11_4.append(v10_24);
                com.yunke.util.j.a(v9_8, v11_4.toString());
                String v11_6 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v11_6.setName(((String) p26.getKeywords().get(v8_0)));
                v11_6.setChoose(1);
                int v9_13 = this.a.O0();
                int v10_27 = com.yunke.util.GsonUtils.a.d(v11_6);
                com.yunke.repository.db.table.TokerTiktokLabelModel v12_4 = new StringBuilder();
                v12_4.append("commentFilterWords");
                v12_4.append(v10_27);
                com.yunke.util.j.a(v9_13, v12_4.toString());
                com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.g0(this.a).add(v11_6);
                v8_0++;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.e0(this.a);
        }
        if ((!p26.getLocations().isEmpty()) && (com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.j0(this.a).size() == 0)) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_14 = p26.getLocations().size();
            int v5_0 = 0;
            while (v5_0 < v2_14) {
                int v8_3 = this.a.O0();
                int v9_2 = p26.getLocations().get(v5_0);
                int v10_20 = new StringBuilder();
                v10_20.append("positionFilterWords");
                v10_20.append(v9_2);
                com.yunke.util.j.a(v8_3, v10_20.toString());
                com.yunke.repository.db.table.TokerTiktokLabelModel v12_1 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v12_1.setName(((String) p26.getLocations().get(v5_0)));
                v12_1.setChoose(1);
                int v8_8 = this.a.O0();
                int v9_5 = com.yunke.util.GsonUtils.a.d(v12_1);
                int v10_22 = new StringBuilder();
                v10_22.append("positionFilterWords");
                v10_22.append(v9_5);
                com.yunke.util.j.a(v8_8, v10_22.toString());
                com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.j0(this.a).add(v12_1);
                v5_0++;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.m0(this.a);
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_17 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_17 = 0;
        }
        v2_17.clToday.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_20 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_20 = 0;
        }
        v2_20.cl3Day.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_23 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_23 = 0;
        }
        v2_23.cl7Day.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_26 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_26 = 0;
        }
        v2_26.cl15Day.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_29 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_29 = 0;
        }
        v2_29.etLookTime1.setText(String.valueOf(p26.getExecuteFrequencyMin()));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_34 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_34 = 0;
        }
        v2_34.etLookTime2.setText(String.valueOf(p26.getExecuteFrequencyMax()));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_37 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_37 = 0;
        }
        v2_37.clAddWomanOrMan.k(0, p26.getSex());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_41 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_41 = 0;
        }
        v2_41.clClickFrequency.k(1, p26.getLikeFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_44 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_44 = 0;
        }
        v2_44.clReplyFrequency.k(2, p26.getReplyFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_47 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_47 = 0;
        }
        v2_47.clPrivateLetterFrequency.k(3, p26.getMessageFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_50 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_50 = 0;
        }
        v2_50.clFollowFrequency.k(4, p26.getFollowFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_53 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_53 = 0;
        }
        v2_53.viewSettingOneNumber.t(p26.getFollowMax(), 0);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_56 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_56 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_56 = 0;
        }
        int v5_21;
        int v10_1 = 8;
        if (p26.getFollowerMinSwitch() != 0) {
            v5_21 = 0;
        } else {
            v5_21 = 8;
        }
        v2_56.chooseFansView.setVisibility(v5_21);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_60 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_60 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_60 = 0;
        }
        int v5_23;
        if (p26.getFollowerMinSwitch() == 0) {
            v5_23 = 0;
        } else {
            v5_23 = 1;
        }
        v2_60.sbChooseFansBtn.setChecked(v5_23);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_63 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_63 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_63 = 0;
        }
        v2_63.chooseFansView.settingBean(p26.getFollowerMin());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_66 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_66 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_66 = 0;
        }
        int v5_26;
        if (p26.getAgeGroupSwitch() == 0) {
            v5_26 = 0;
        } else {
            v5_26 = 1;
        }
        v2_66.sbAgeBtn.setChecked(v5_26);
        if (p26.getAgeGroupSwitch() == 1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_70 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
            if (v2_70 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_70 = 0;
            }
            v2_70.ageView.d(p26.getAgeGroupMin(), p26.getAgeGroupMax());
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_74 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_74 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_74 = 0;
        }
        if (p26.getAgeGroupSwitch() != 0) {
            v10_1 = 0;
        }
        v2_74.ageView.setVisibility(v10_1);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_78 = this.a.O0();
        int v5_29 = p26.getPublicationDay();
        int v10_3 = new StringBuilder();
        v10_3.append("it.publicationDay=");
        v10_3.append(v5_29);
        com.yunke.util.j.a(v2_78, v10_3.toString());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_79 = p26.getPublicationDay();
        if (v2_79 == -1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_80 = this.a;
            int v10_4 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_80);
            if (v10_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_4 = 0;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.p0(v2_80, v10_4.clNoLimit.getId());
        } else {
            if (v2_79 == null) {
                com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_82 = this.a;
                int v10_7 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_82);
                if (v10_7 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v10_7 = 0;
                }
                com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.p0(v2_82, v10_7.clToday.getId());
            } else {
                if (v2_79 == 1) {
                    com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_84 = this.a;
                    int v10_10 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_84);
                    if (v10_10 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v10_10 = 0;
                    }
                    com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.p0(v2_84, v10_10.cl3Day.getId());
                } else {
                    if (v2_79 == 2) {
                        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_85 = this.a;
                        int v10_13 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_85);
                        if (v10_13 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v10_13 = 0;
                        }
                        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.p0(v2_85, v10_13.cl7Day.getId());
                    } else {
                        if (v2_79 == 3) {
                            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_86 = this.a;
                            int v10_16 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_86);
                            if (v10_16 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v10_16 = 0;
                            }
                            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.p0(v2_86, v10_16.cl15Day.getId());
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_87 = p26.getCommentDay();
        if (v2_87 == -1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_88 = this.a;
            int v5_32 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_88);
            if (v5_32 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_32 = 0;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.n0(v2_88, v5_32.clCommentTimeNoLimit.getId());
        } else {
            if (v2_87 == null) {
                com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_90 = this.a;
                int v5_35 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_90);
                if (v5_35 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_35 = 0;
                }
                com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.n0(v2_90, v5_35.clCommentTimeToday.getId());
            } else {
                if (v2_87 == 1) {
                    com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_91 = this.a;
                    int v5_38 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_91);
                    if (v5_38 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_38 = 0;
                    }
                    com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.n0(v2_91, v5_38.clCommentTime3Day.getId());
                } else {
                    if (v2_87 == 2) {
                        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_92 = this.a;
                        int v5_41 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_92);
                        if (v5_41 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v5_41 = 0;
                        }
                        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.n0(v2_92, v5_41.clCommentTime7Day.getId());
                    } else {
                        if (v2_87 == 3) {
                            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_93 = this.a;
                            int v5_44 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(v2_93);
                            if (v5_44 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v5_44 = 0;
                            }
                            com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.n0(v2_93, v5_44.clCommentTime15Day.getId());
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_96 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_96 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_96 = 0;
        }
        int v5_48;
        if (p26.getSkipAuthorSwitch() == 0) {
            v5_48 = 0;
        } else {
            v5_48 = 1;
        }
        v2_96.sbSkipAuthor.setChecked(v5_48);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_100 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_100 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_100 = 0;
        }
        int v5_50;
        if (p26.getFilterExecutedSwitch() == 0) {
            v5_50 = 0;
        } else {
            v5_50 = 1;
        }
        v2_100.sbTaskOtherBtn.setChecked(v5_50);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_103 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_103 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_103 = 0;
        }
        int v5_52;
        if (p26.getDirectMsgSwitch() != 1) {
            v5_52 = 0;
        } else {
            v5_52 = 1;
        }
        v2_103.sendPrivateMsgTypeRadio.setChecked(v5_52);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_106 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_106 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_106 = 0;
        }
        if (p26.getCommentSwitch() == 1) {
            v6_1 = 1;
        }
        v2_106.sendCommentTypeRadio.setChecked(v6_1);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_110 = com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.f0(this.a);
        if (v2_110 != null) {
            v3_2 = v2_110;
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
