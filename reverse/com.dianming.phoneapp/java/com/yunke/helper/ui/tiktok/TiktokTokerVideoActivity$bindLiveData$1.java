package com.yunke.helper.ui.tiktok;
final class TiktokTokerVideoActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity a;

    TiktokTokerVideoActivity$bindLiveData$1(com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p26)
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_30 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p26, "it");
        com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.o0(v2_30, p26);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_109 = this.a.N0();
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v3_0 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.h0(this.a);
        String v4_1 = new StringBuilder();
        v4_1.append("commentFilterWords");
        v4_1.append(v3_0);
        com.yunke.util.j.a(v2_109, v4_1.toString());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_38 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        com.yunke.helper.ui.databinding.ActivityTiktokTokerNewBinding v3_2 = 0;
        if (v2_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_38 = 0;
        }
        v2_38.etIndustry.setText(p26.getIndustry());
        if (!android.text.TextUtils.isEmpty(p26.getIdentity())) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_77 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
            if (v2_77 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_77 = 0;
            }
            v2_77.etStatusIndustry.setText(p26.getIdentity());
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_95 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
            if (v2_95 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_95 = 0;
            }
            v2_95.etCommunicationStyleIndustry.setText(p26.getStyle());
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_104 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_104 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_104 = 0;
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_106 = v2_104.etIndustry;
        int v6_5 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v6_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        v2_106.setSelection(v6_5.etIndustry.getText().length());
        int v6_2 = 0;
        if ((!p26.getKeywords().isEmpty()) && (com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.g0(this.a).size() == 0)) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_114 = p26.getKeywords().size();
            int v8_10 = 0;
            while (v8_10 < v2_114) {
                int v9_8 = this.a.N0();
                int v10_24 = p26.getKeywords().get(v8_10);
                String v11_4 = new StringBuilder();
                v11_4.append("commentFilterWords");
                v11_4.append(v10_24);
                com.yunke.util.j.a(v9_8, v11_4.toString());
                String v11_6 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v11_6.setName(((String) p26.getKeywords().get(v8_10)));
                v11_6.setChoose(1);
                int v9_13 = this.a.N0();
                int v10_27 = com.yunke.util.GsonUtils.a.d(v11_6);
                com.yunke.repository.db.table.TokerTiktokLabelModel v12_4 = new StringBuilder();
                v12_4.append("commentFilterWords");
                v12_4.append(v10_27);
                com.yunke.util.j.a(v9_13, v12_4.toString());
                com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.g0(this.a).add(v11_6);
                v8_10++;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.e0(this.a);
        }
        if ((!p26.getLocations().isEmpty()) && (com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.j0(this.a).size() == 0)) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_5 = p26.getLocations().size();
            int v5_0 = 0;
            while (v5_0 < v2_5) {
                int v8_2 = this.a.N0();
                int v9_2 = p26.getLocations().get(v5_0);
                int v10_20 = new StringBuilder();
                v10_20.append("positionFilterWords");
                v10_20.append(v9_2);
                com.yunke.util.j.a(v8_2, v10_20.toString());
                com.yunke.repository.db.table.TokerTiktokLabelModel v12_1 = new com.yunke.repository.db.table.TokerTiktokLabelModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v12_1.setName(((String) p26.getLocations().get(v5_0)));
                v12_1.setChoose(1);
                int v8_7 = this.a.N0();
                int v9_5 = com.yunke.util.GsonUtils.a.d(v12_1);
                int v10_22 = new StringBuilder();
                v10_22.append("positionFilterWords");
                v10_22.append(v9_5);
                com.yunke.util.j.a(v8_7, v10_22.toString());
                com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.j0(this.a).add(v12_1);
                v5_0++;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.m0(this.a);
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_8 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_8 = 0;
        }
        v2_8.clToday.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_11 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        v2_11.cl3Day.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_14 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_14 = 0;
        }
        v2_14.cl7Day.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_17 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_17 = 0;
        }
        v2_17.cl15Day.setOnClickListener(com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.k0(this.a));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_20 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_20 = 0;
        }
        v2_20.etLookTime1.setText(String.valueOf(p26.getExecuteFrequencyMin()));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_23 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_23 = 0;
        }
        v2_23.etLookTime2.setText(String.valueOf(p26.getExecuteFrequencyMax()));
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_26 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_26 = 0;
        }
        v2_26.clAddWomanOrMan.k(0, p26.getSex());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_29 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_29 = 0;
        }
        v2_29.clClickFrequency.k(1, p26.getLikeFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_34 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_34 = 0;
        }
        v2_34.clReplyFrequency.k(2, p26.getReplyFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_37 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_37 = 0;
        }
        v2_37.clPrivateLetterFrequency.k(3, p26.getMessageFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_41 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_41 = 0;
        }
        v2_41.clFollowFrequency.k(4, p26.getFollowFrequency());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_44 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_44 = 0;
        }
        v2_44.viewSettingOneNumber.t(p26.getFollowMax(), 0);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_47 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_47 = 0;
        }
        int v5_21;
        int v10_1 = 8;
        if (p26.getFollowerMinSwitch() != 0) {
            v5_21 = 0;
        } else {
            v5_21 = 8;
        }
        v2_47.chooseFansView.setVisibility(v5_21);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_50 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_50 = 0;
        }
        int v5_23;
        if (p26.getFollowerMinSwitch() == 0) {
            v5_23 = 0;
        } else {
            v5_23 = 1;
        }
        v2_50.sbChooseFansBtn.setChecked(v5_23);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_53 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_53 = 0;
        }
        v2_53.chooseFansView.settingBean(p26.getFollowerMin());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_57 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_57 = 0;
        }
        int v5_26;
        if (p26.getAgeGroupSwitch() == 0) {
            v5_26 = 0;
        } else {
            v5_26 = 1;
        }
        v2_57.sbAgeBtn.setChecked(v5_26);
        if (p26.getAgeGroupSwitch() == 1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_61 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
            if (v2_61 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_61 = 0;
            }
            v2_61.ageView.d(p26.getAgeGroupMin(), p26.getAgeGroupMax());
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_64 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_64 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_64 = 0;
        }
        if (p26.getAgeGroupSwitch() != 0) {
            v10_1 = 0;
        }
        v2_64.ageView.setVisibility(v10_1);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_67 = this.a.N0();
        int v5_29 = p26.getPublicationDay();
        int v10_3 = new StringBuilder();
        v10_3.append("it.publicationDay=");
        v10_3.append(v5_29);
        com.yunke.util.j.a(v2_67, v10_3.toString());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_69 = p26.getPublicationDay();
        if (v2_69 == -1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_70 = this.a;
            int v10_4 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_70);
            if (v10_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_4 = 0;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.q0(v2_70, v10_4.clNoLimit.getId());
        } else {
            if (v2_69 == null) {
                com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_72 = this.a;
                int v10_7 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_72);
                if (v10_7 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v10_7 = 0;
                }
                com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.q0(v2_72, v10_7.clToday.getId());
            } else {
                if (v2_69 == 1) {
                    com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_73 = this.a;
                    int v10_10 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_73);
                    if (v10_10 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v10_10 = 0;
                    }
                    com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.q0(v2_73, v10_10.cl3Day.getId());
                } else {
                    if (v2_69 == 2) {
                        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_75 = this.a;
                        int v10_13 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_75);
                        if (v10_13 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v10_13 = 0;
                        }
                        com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.q0(v2_75, v10_13.cl7Day.getId());
                    } else {
                        if (v2_69 == 3) {
                            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_76 = this.a;
                            int v10_16 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_76);
                            if (v10_16 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v10_16 = 0;
                            }
                            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.q0(v2_76, v10_16.cl15Day.getId());
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_78 = p26.getCommentDay();
        if (v2_78 == -1) {
            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_79 = this.a;
            int v5_32 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_79);
            if (v5_32 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_32 = 0;
            }
            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.n0(v2_79, v5_32.clCommentTimeNoLimit.getId());
        } else {
            if (v2_78 == null) {
                com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_80 = this.a;
                int v5_35 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_80);
                if (v5_35 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_35 = 0;
                }
                com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.n0(v2_80, v5_35.clCommentTimeToday.getId());
            } else {
                if (v2_78 == 1) {
                    com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_81 = this.a;
                    int v5_38 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_81);
                    if (v5_38 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_38 = 0;
                    }
                    com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.n0(v2_81, v5_38.clCommentTime3Day.getId());
                } else {
                    if (v2_78 == 2) {
                        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_83 = this.a;
                        int v5_41 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_83);
                        if (v5_41 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v5_41 = 0;
                        }
                        com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.n0(v2_83, v5_41.clCommentTime7Day.getId());
                    } else {
                        if (v2_78 == 3) {
                            com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_84 = this.a;
                            int v5_44 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(v2_84);
                            if (v5_44 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v5_44 = 0;
                            }
                            com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.n0(v2_84, v5_44.clCommentTime15Day.getId());
                        }
                    }
                }
            }
        }
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_86 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_86 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_86 = 0;
        }
        int v5_48;
        if (p26.getSkipAuthorSwitch() == 0) {
            v5_48 = 0;
        } else {
            v5_48 = 1;
        }
        v2_86.sbSkipAuthor.setChecked(v5_48);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_89 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_89 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_89 = 0;
        }
        int v5_50;
        if (p26.getFilterExecutedSwitch() == 0) {
            v5_50 = 0;
        } else {
            v5_50 = 1;
        }
        v2_89.sbTaskOtherBtn.setChecked(v5_50);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_93 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_93 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_93 = 0;
        }
        int v5_52;
        if (p26.getDirectMsgSwitch() != 1) {
            v5_52 = 0;
        } else {
            v5_52 = 1;
        }
        v2_93.sendPrivateMsgTypeRadio.setChecked(v5_52);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_97 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_97 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_97 = 0;
        }
        if (p26.getCommentSwitch() == 1) {
            v6_2 = 1;
        }
        v2_97.sendCommentTypeRadio.setChecked(v6_2);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_100 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity.f0(this.a);
        if (v2_100 != null) {
            v3_2 = v2_100;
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
