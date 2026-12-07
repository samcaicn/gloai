package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokVideoCommentSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding a;
    private java.util.ArrayList b;
    private final kotlin.Lazy c;
    private com.yunke.repository.model.WechatVideoCommentTaskModel d;
    private boolean e;
    private String f;
    private java.util.ArrayList g;
    private final kotlin.Lazy h;

    static AiTiktokVideoCommentSettingActivity()
    {
        return;
    }

    public AiTiktokVideoCommentSettingActivity()
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity v0_1 = ;
v0_1.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.d = new com.yunke.repository.model.WechatVideoCommentTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
        v0_1.f = com.yunke.login.l0.C().userType;
        v0_1.h = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$special$$inlined$viewModels$default$5(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$special$$inlined$viewModels$default$4(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$special$$inlined$viewModels$default$6(0, v0_1));
        return;
    }

    private static final void A0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.setOneClickLeadEnabled(p2);
        return;
    }

    private static final void B0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0;
        if (!p3) {
            v0 = 8;
        } else {
            v0 = 0;
        }
        v2_1.clFollowModeGroup.setVisibility(v0);
        p1.d.setFollowEnabled(p3);
        return;
    }

    private static final void C0(java.util.List p5, java.util.List p6, java.util.List p7, int p8)
    {
        int v0 = p5.size();
        int v2 = 0;
        while (v2 < v0) {
            int v3_1;
            if (v2 != p8) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            int v3_0;
            ((androidx.constraintlayout.widget.ConstraintLayout) p5.get(v2)).setSelected(v3_1);
            ((android.widget.TextView) p6.get(v2)).setSelected(v3_1);
            android.widget.ImageView v4_4 = p7.get(v2);
            if (v3_1 == 0) {
                v3_0 = 8;
            } else {
                v3_0 = 0;
            }
            ((android.widget.ImageView) v4_4).setVisibility(v3_0);
            v2++;
        }
        return;
    }

    private static final void D0(java.util.List p5, java.util.List p6, java.util.List p7, int p8)
    {
        int v0 = p5.size();
        int v2 = 0;
        while (v2 < v0) {
            int v3_1;
            if (v2 != p8) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            int v3_0;
            ((androidx.constraintlayout.widget.ConstraintLayout) p5.get(v2)).setSelected(v3_1);
            ((android.widget.TextView) p6.get(v2)).setSelected(v3_1);
            android.widget.ImageView v4_4 = p7.get(v2);
            if (v3_1 == 0) {
                v3_0 = 8;
            } else {
                v3_0 = 0;
            }
            ((android.widget.ImageView) v4_4).setVisibility(v3_0);
            v2++;
        }
        return;
    }

    private final void E0()
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.typeChooseDmView.m(this.d.getReplyPrivateType(), 1);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.typeChooseDmView.setContent(this.d.getReplyPrivateContent());
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.typeChooseCommentView.m(this.d.getReplyCommentType(), 1);
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.typeChooseCommentView.setContent(this.d.getReplyCommentContent());
        return;
    }

    private final void F0()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.e1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.btnSave.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.w0(this));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvPersonnel.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.e1(this));
        return;
    }

    private static final void G0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        com.yunke.repository.model.WechatVideoCommentTaskModel v6_14 = p5.a;
        String v0_0 = 0;
        if (v6_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_14 = 0;
        }
        com.yunke.repository.model.WechatVideoCommentTaskModel v6_1 = v6_14.typeFrequencyChooseGroupView.getType();
        if (v6_1 >= null) {
            int v3 = 1;
            p5.d.setFrequencyType((v6_1 + 1));
            com.yunke.repository.model.WechatVideoCommentTaskModel v6_10 = p5.d.getFrequencyType();
            if (v6_10 == 1) {
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_16 = p5.d;
                String v4_38 = p5.a;
                if (v4_38 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_38 = 0;
                }
                v6_16.setFrequencyInterval(v4_38.typeFrequencyChooseGroupView.getMinute());
            } else {
                if (v6_10 == 2) {
                    com.yunke.repository.model.WechatVideoCommentTaskModel v6_49 = p5.d;
                    String v4_42 = p5.a;
                    if (v4_42 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_42 = 0;
                    }
                    v6_49.setFrequencyInterval(v4_42.typeFrequencyChooseGroupView.getHour());
                } else {
                    if (v6_10 == 3) {
                        com.yunke.repository.model.WechatVideoCommentTaskModel v6_63 = p5.d;
                        String v4_46 = p5.a;
                        if (v4_46 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_46 = 0;
                        }
                        v6_63.setFrequencyDailyTime(v4_46.typeFrequencyChooseGroupView.getDayTime());
                    }
                }
            }
            if ((p5.d.getFrequencyType() != 1) || (p5.d.getFrequencyInterval() >= 5)) {
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_68 = p5.d;
                String v4_50 = p5.a;
                if (v4_50 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_50 = 0;
                }
                v6_68.setLikeEnabled(v4_50.switchLike.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_69 = p5.d;
                String v4_53 = p5.a;
                if (v4_53 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_53 = 0;
                }
                v6_69.setBusinessToolEnabled(v4_53.switchBusinessToolEnabled.isChecked());
                if (p5.d.getBusinessToolEnabled() == 1) {
                    com.yunke.repository.model.WechatVideoCommentTaskModel v6_73 = p5.a;
                    if (v6_73 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_73 = 0;
                    }
                    com.yunke.repository.model.WechatVideoCommentTaskModel v6_75 = v6_73.etBusinessToolEnabled.getText();
                    if (!android.text.TextUtils.isEmpty(v6_75)) {
                        p5.d.setBusinessToolName(v6_75.toString());
                    } else {
                        com.yunke.common.util.a.b(p5, "请输入营销工具名称");
                        return;
                    }
                }
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_77 = p5.d;
                String v4_0 = p5.a;
                if (v4_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_0 = 0;
                }
                v6_77.setOneClickLeadEnabled(v4_0.switchOneClickLeadEnabled.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_2 = p5.d;
                String v4_3 = p5.a;
                if (v4_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_3 = 0;
                }
                String v4_9;
                if (!v4_3.clLike01.isSelected()) {
                    String v4_6 = p5.a;
                    if (v4_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_6 = 0;
                    }
                    if (!v4_6.clLike02.isSelected()) {
                        v4_9 = 1;
                    } else {
                        v4_9 = 2;
                    }
                }
                v6_2.setLikeType(v4_9);
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_3 = p5.d;
                String v4_10 = p5.a;
                if (v4_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_10 = 0;
                }
                v6_3.setFollowEnabled(v4_10.switchFollow.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_4 = p5.d;
                String v4_13 = p5.a;
                if (v4_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_13 = 0;
                }
                String v4_19;
                if (!v4_13.clFollow01.isSelected()) {
                    String v4_16 = p5.a;
                    if (v4_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_16 = 0;
                    }
                    if (!v4_16.clFollow02.isSelected()) {
                        v4_19 = 1;
                    } else {
                        v4_19 = 2;
                    }
                }
                v6_4.setFollowType(v4_19);
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_6 = p5.d;
                String v4_20 = p5.a;
                if (v4_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_20 = 0;
                }
                v6_6.setReplyPrivateEnabled(v4_20.switchReplyDm.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_8 = p5.d;
                String v4_23 = p5.a;
                if (v4_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_23 = 0;
                }
                v6_8.setReplyPrivateType(v4_23.typeChooseDmView.getChooseId());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_9 = p5.d;
                String v4_26 = p5.a;
                if (v4_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_26 = 0;
                }
                v6_9.setReplyPrivateContent(v4_26.typeChooseDmView.getContent());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_11 = p5.d;
                String v4_29 = p5.a;
                if (v4_29 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_29 = 0;
                }
                v6_11.setReplyCommentEnabled(v4_29.switchReplyComment.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_12 = p5.d;
                String v4_32 = p5.a;
                if (v4_32 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_32 = 0;
                }
                v6_12.setReplyCommentType(v4_32.typeChooseCommentView.getChooseId());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_13 = p5.d;
                String v4_35 = p5.a;
                if (v4_35 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_35 = 0;
                }
                v6_13.setReplyCommentContent(v4_35.typeChooseCommentView.getContent());
                if ((p5.d.getReplyCommentEnabled() != 0) || (p5.d.getReplyPrivateEnabled() != 0)) {
                    if ((p5.d.getReplyCommentEnabled() != 1) || ((p5.d.getReplyCommentType() == 2) || (!android.text.TextUtils.isEmpty(p5.d.getReplyCommentContent())))) {
                        if ((p5.d.getReplyPrivateEnabled() != 1) || ((p5.d.getReplyPrivateType() == 2) || (!android.text.TextUtils.isEmpty(p5.d.getReplyPrivateContent())))) {
                            if (p5.d.getReplyCommentType() == 2) {
                                p5.d.setReplyCommentContent("");
                            }
                            if (p5.d.getReplyPrivateType() == 2) {
                                p5.d.setReplyPrivateContent("");
                            }
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_40 = p5.d;
                            com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v2_2 = p5.a;
                            if (v2_2 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_2 = 0;
                            }
                            v6_40.setFilterEnabled(v2_2.switchFilter.isChecked());
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_41 = p5.d;
                            com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v2_5 = p5.a;
                            if (v2_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_5 = 0;
                            }
                            com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v2_9 = kotlin.text.StringsKt.toIntOrNull(v2_5.etFilterDays.getText().toString());
                            if (v2_9 != null) {
                                v3 = v2_9.intValue();
                            }
                            v6_41.setTimeFilterDays(v3);
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_42 = p5.d;
                            com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v2_10 = p5.a;
                            if (v2_10 != null) {
                                v0_0 = v2_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v6_42.setNegativeEmotionFilterEnabled(v0_0.switchNegative.isChecked());
                            p5.d.setPlatform("tiktok");
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_45 = com.yunke.util.GsonUtils.a.d(p5.d);
                            String v0_6 = new StringBuilder();
                            v0_6.append("抖音评论互动获取评论==");
                            v0_6.append(v6_45);
                            com.yunke.util.j.a("抖音评论互动获取评论", v0_6.toString());
                            if (p5.e) {
                                if ((kotlin.jvm.internal.Intrinsics.areEqual(p5.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(p5.f, "2"))) {
                                    com.yunke.repository.model.WechatVideoCommentTaskModel v6_53 = p5.g;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_53);
                                    if (v6_53.isEmpty()) {
                                        com.yunke.helper.util.f.a("执行人员不能为空");
                                        return;
                                    }
                                }
                                p5.i0(p5.d);
                                return;
                            } else {
                                p5.m0().i(p5.d);
                                return;
                            }
                        } else {
                            com.yunke.common.util.a.b(p5, "请输入私信内容");
                            return;
                        }
                    } else {
                        com.yunke.common.util.a.b(p5, "请输入评论内容");
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(p5, "回复用户评论、回复用户私信最少选择一个");
                    return;
                }
            } else {
                com.yunke.common.util.a.b(p5, "分钟最小间隔为5分钟");
                return;
            }
        } else {
            android.widget.Toast.makeText(p5, "请选择互动频率类型", 0).show();
            return;
        }
    }

    private static final void H0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.I0();
        return;
    }

    private final void I0()
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
        v0_1.putExtra("showUser", 1);
        String v1_5 = this.g;
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.g));
        }
        String v1_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_3 != null) {
            v1_3.c(v0_1, 0, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$showTaskPeople$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.p0(p0, p1, p2);
        return;
    }

    private final void J0()
    {
        int v0_0 = this.a;
        int v2_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v6_1;
        java.util.List v3_44 = v0_0.typeFrequencyChooseGroupView;
        java.util.List v4_0 = kotlin.ranges.RangesKt.coerceAtLeast((this.d.getFrequencyType() - 1), 0);
        if (this.d.getFrequencyType() != 1) {
            v6_1 = 0;
        } else {
            v6_1 = Integer.valueOf(this.d.getFrequencyInterval());
        }
        android.widget.ImageView v7_1;
        if (this.d.getFrequencyType() != 2) {
            v7_1 = 0;
        } else {
            v7_1 = Integer.valueOf(this.d.getFrequencyInterval());
        }
        int v8_1;
        if (this.d.getFrequencyType() != 3) {
            v8_1 = 0;
        } else {
            v8_1 = this.d.getFrequencyDailyTime();
        }
        int v0_52;
        v3_44.F(v4_0, 1, v6_1, v7_1, v8_1);
        int v0_51 = this.d.getLikeType();
        if ((v0_51 != 1) && (v0_51 == 2)) {
            v0_52 = 1;
        } else {
            v0_52 = 0;
        }
        java.util.List v3_43 = this.a;
        if (v3_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_43 = 0;
        }
        java.util.List v3_45 = v3_43.clLike01;
        java.util.List v4_8 = this.a;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        java.util.List v3_47 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v3_45, v4_8.clLike02}));
        java.util.List v4_10 = this.a;
        if (v4_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_10 = 0;
        }
        java.util.List v4_11 = v4_10.tvLike01;
        int v5_7 = this.a;
        if (v5_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        java.util.List v4_13 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v4_11, v5_7.tvLike02}));
        int v5_9 = this.a;
        if (v5_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_9 = 0;
        }
        int v5_10 = v5_9.ivLike01;
        int v6_5 = this.a;
        if (v6_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        int v5_12 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v5_10, v6_5.ivLike02}));
        int v6_0 = v3_47.size();
        android.widget.ImageView v7_0 = 0;
        while(true) {
            int v8_0 = 8;
            if (v7_0 >= v6_0) {
                break;
            }
            int v12;
            if (v7_0 != v0_52) {
                v12 = 0;
            } else {
                v12 = 1;
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v3_47.get(v7_0)).setSelected(v12);
            ((android.widget.TextView) v4_13.get(v7_0)).setSelected(v12);
            android.widget.ImageView v13_4 = v5_12.get(v7_0);
            if (v12 != 0) {
                v8_0 = 0;
            }
            ((android.widget.ImageView) v13_4).setVisibility(v8_0);
            v7_0++;
        }
        int v0_1 = this.a;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        java.util.List v3_2;
        if (this.d.getLikeEnabled() <= 0) {
            v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        v0_1.switchLike.setChecked(v3_2);
        if (!android.text.TextUtils.isEmpty(this.d.getBusinessToolName())) {
            int v0_7 = this.a;
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.etBusinessToolEnabled.setText(this.d.getBusinessToolName());
        }
        int v0_9 = this.a;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        java.util.List v3_7;
        if (this.d.getBusinessToolEnabled() <= 0) {
            v3_7 = 0;
        } else {
            v3_7 = 1;
        }
        v0_9.switchBusinessToolEnabled.setChecked(v3_7);
        int v0_11 = this.a;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        java.util.List v3_10;
        if (this.d.getOneClickLeadEnabled() <= 0) {
            v3_10 = 0;
        } else {
            v3_10 = 1;
        }
        v0_11.switchOneClickLeadEnabled.setChecked(v3_10);
        int v0_14 = this.a;
        if (v0_14 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        java.util.List v3_13;
        if (this.d.getFollowEnabled() <= 0) {
            v3_13 = 0;
        } else {
            v3_13 = 1;
        }
        v0_14.switchFollow.setChecked(v3_13);
        int v0_16 = this.a;
        if (v0_16 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        java.util.List v3_16;
        if (this.d.getReplyPrivateEnabled() != 1) {
            v3_16 = 0;
        } else {
            v3_16 = 1;
        }
        v0_16.switchReplyDm.setChecked(v3_16);
        int v0_19 = this.a;
        if (v0_19 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        java.util.List v3_19;
        if (this.d.getReplyCommentEnabled() != 1) {
            v3_19 = 0;
        } else {
            v3_19 = 1;
        }
        v0_19.switchReplyComment.setChecked(v3_19);
        int v0_21 = this.a;
        if (v0_21 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.typeChooseDmView.m(this.d.getReplyPrivateType(), 1);
        int v0_24 = this.a;
        if (v0_24 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.typeChooseDmView.setContent(this.d.getReplyPrivateContent());
        int v0_26 = this.a;
        if (v0_26 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.typeChooseCommentView.m(this.d.getReplyCommentType(), 1);
        int v0_28 = this.a;
        if (v0_28 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.typeChooseCommentView.setContent(this.d.getReplyCommentContent());
        int v0_31 = this.a;
        if (v0_31 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        java.util.List v3_30;
        if (this.d.getFilterEnabled() <= 0) {
            v3_30 = 0;
        } else {
            v3_30 = 1;
        }
        v0_31.switchFilter.setChecked(v3_30);
        int v0_33 = this.a;
        if (v0_33 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        int v0_35 = v0_33.etFilterDays;
        java.util.List v3_33 = Integer.valueOf(this.d.getTimeFilterDays());
        if (v3_33.intValue() <= 0) {
            v3_33 = 0;
        }
        java.util.List v3_34;
        if (v3_33 == null) {
            v3_34 = 1;
        } else {
            v3_34 = v3_33.intValue();
        }
        v0_35.setText(String.valueOf(v3_34));
        int v0_37 = this.a;
        if (v0_37 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        java.util.List v3_38;
        if (this.d.getNegativeEmotionFilterEnabled() <= 0) {
            v3_38 = 0;
        } else {
            v3_38 = 1;
        }
        int v0_41;
        v0_37.switchNegative.setChecked(v3_38);
        int v0_40 = this.d.getFollowType();
        if ((v0_40 != 1) && (v0_40 == 2)) {
            v0_41 = 1;
        } else {
            v0_41 = 0;
        }
        java.util.List v3_39 = this.a;
        if (v3_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_39 = 0;
        }
        java.util.List v3_40 = v3_39.clFollow01;
        java.util.List v4_2 = this.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        java.util.List v3_42 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v3_40, v4_2.clFollow02}));
        java.util.List v4_4 = this.a;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        java.util.List v4_5 = v4_4.tvFollow01;
        int v5_0 = this.a;
        if (v5_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.List v4_7 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v4_5, v5_0.tvFollow02}));
        int v5_2 = this.a;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        int v5_3 = v5_2.ivFollow01;
        int v6_2 = this.a;
        if (v6_2 != 0) {
            v2_0 = v6_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v5_3, v2_0.ivFollow02}));
        int v2_1 = v3_42.size();
        int v5_4 = 0;
        while (v5_4 < v2_1) {
            int v6_3;
            if (v5_4 != v0_41) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            int v6_4;
            ((androidx.constraintlayout.widget.ConstraintLayout) v3_42.get(v5_4)).setSelected(v6_3);
            ((android.widget.TextView) v4_7.get(v5_4)).setSelected(v6_3);
            android.widget.ImageView v7_6 = v1_3.get(v5_4);
            if (v6_3 == 0) {
                v6_4 = 8;
            } else {
                v6_4 = 0;
            }
            ((android.widget.ImageView) v7_6).setVisibility(v6_4);
            v5_4++;
        }
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.H0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.t0(p0);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.r0(p0, p1, p2);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.u0(p0, p1, p2);
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.n0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.z0(p0, p1, p2);
        return;
    }

    public static synthetic void Q(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.x0(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.B0(p0, p1, p2);
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.q0(p0, p1, p2);
        return;
    }

    public static synthetic boolean T(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.v0(p0, p1, p2, p3);
    }

    public static synthetic void U(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.s0(p0, p1);
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.o0(p0, p1, p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.y0(p0, p1, p2);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.A0(p0, p1, p2);
        return;
    }

    public static synthetic void Y(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.w0(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void Z(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.G0(p0, p1);
        return;
    }

    public static final synthetic void a0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0)
    {
        p0.h0();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding b0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.ArrayList c0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel d0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0)
    {
        return p0.m0();
    }

    public static final synthetic void e0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, java.util.ArrayList p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void f0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, com.yunke.repository.model.WechatVideoCommentTaskModel p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void g0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0)
    {
        p0.J0();
        return;
    }

    private final void h0()
    {
        android.content.pm.ShortcutManager v0_2 = ((android.content.pm.ShortcutManager) this.getSystemService(android.content.pm.ShortcutManager));
        if ((v0_2 != null) && (v0_2.isRequestPinShortcutSupported() == 1)) {
            android.content.pm.ShortcutInfo v1_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("myapp://tiktokvideocommentsend")).setClass(this, com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "Intent(Intent.ACTION_VIE…mentActivity::class.java)");
            android.content.pm.ShortcutInfo v1_3 = new android.content.pm.ShortcutInfo$Builder(this, "tiktokvideocomment").setShortLabel("抖音评论互动").setLongLabel("抖音评论互动").setIcon(android.graphics.drawable.Icon.createWithResource(this, 2131233240)).setIntent(v1_1).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "Builder(this, \"tiktokvid…                 .build()");
            v0_2.requestPinShortcut(v1_3, android.app.PendingIntent.getBroadcast(this, 0, v0_2.createShortcutResultIntent(v1_3), 67108864).getIntentSender());
        }
        return;
    }

    private final void i0(com.yunke.repository.model.WechatVideoCommentTaskModel p5)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$addTask$1 v0_5 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
        com.yunke.common.net.request.TaskAddSnsNewsBody v1_1 = new com.yunke.common.net.request.TaskAddSnsNewsBody();
        v1_1.setTaskType(23);
        v1_1.setTaskTypeQ("4");
        v1_1.setAddType(1);
        String v2_2 = new StringBuilder();
        v2_2.append("视频评论互动任务");
        v2_2.append(v0_5);
        v1_1.setTaskName(v2_2.toString());
        v1_1.setAddScene("APP");
        v1_1.setMaterialSource("0");
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$addTask$1 v0_4 = this.a;
        String v2_3 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v1_1.setStartTime(v0_4.timeRangeChooseView.getStartTime());
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$addTask$1 v0_8 = this.a;
        if (v0_8 != null) {
            v2_3 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.setEndTime(v2_3.timeRangeChooseView.getEndTime());
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
            com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$addTask$1 v0_15 = this.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_15);
            v1_1.setDoMansElement(this.l0(v0_15));
        }
        v1_1.setInteractConfig(p5);
        retrofit2.Call v5_2 = com.yunke.util.GsonUtils.a.d(v1_1);
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$addTask$1 v0_18 = new StringBuilder();
        v0_18.append("本地创建任务=");
        v0_18.append(v5_2);
        com.yunke.util.j.a("抖音视频号互动", v0_18.toString());
        com.yunke.common.net.d.D().b(v1_1).enqueue(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$addTask$1(this));
        return;
    }

    private final void initLiveData()
    {
        if (this.e) {
            if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
                this.k0().d();
            }
        } else {
            this.m0().f();
        }
        this.m0().a().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$initLiveData$1(this)));
        this.m0().e().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$initLiveData$2(this)));
        return;
    }

    private final void j0()
    {
        android.widget.EditText v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.EditText v0_3;
        android.widget.EditText v0_9 = v0_0.etFilterDays.getText();
        if (v0_9 == null) {
            v0_3 = 1;
        } else {
            android.widget.EditText v0_1 = v0_9.toString();
            if (v0_1 == null) {
            } else {
                android.widget.EditText v0_2 = kotlin.text.StringsKt.toIntOrNull(v0_1);
                if (v0_2 == null) {
                } else {
                    v0_3 = v0_2.intValue();
                }
            }
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v3_0 = kotlin.ranges.RangesKt.coerceIn(v0_3, 1, 365);
        if (v0_3 != v3_0) {
            android.widget.EditText v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.etFilterDays.setText(String.valueOf(v3_0));
            android.widget.EditText v0_6 = this.a;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_6 = 0;
            }
            android.widget.EditText v0_7 = v0_6.etFilterDays;
            com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v3_2 = this.a;
            if (v3_2 != null) {
                v1_0 = v3_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            int v1_3;
            int v1_2 = v1_0.etFilterDays.getText();
            if (v1_2 == 0) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.length();
            }
            v0_7.setSelection(v1_3);
        }
        return;
    }

    private final com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel k0()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel) this.h.getValue());
    }

    private final java.util.ArrayList l0(java.util.ArrayList p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            boolean v1_0 = ((com.yunke.common.net.entity.WxzTreeEntity) v5_1.next());
            com.yunke.common.net.request.DoMansElementBody v2_1 = new com.yunke.common.net.request.DoMansElementBody();
            v2_1.setId(v1_0.getId());
            v2_1.setPid(v1_0.getPid());
            v2_1.setName(v1_0.getName());
            v2_1.setDept(v1_0.isDept());
            v0_1.add(v2_1);
        }
        return v0_1;
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel m0()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel) this.c.getValue());
    }

    private static final void n0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.lxj.xpopup.XPopup$Builder(p2).r(new com.yunke.helper.dialog.TiktokKjDialog(p2).a0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$initView$3$1(p2))).P();
        return;
    }

    private static final void o0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0;
        if (!p3) {
            v0 = 8;
        } else {
            v0 = 0;
        }
        v2_1.typeChooseDmView.setVisibility(v0);
        p1.d.setReplyPrivateEnabled(p3);
        return;
    }

    private static final void p0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0;
        if (!p3) {
            v0 = 8;
        } else {
            v0 = 0;
        }
        v2_1.typeChooseCommentView.setVisibility(v0);
        p1.d.setReplyCommentEnabled(p3);
        return;
    }

    private static final void q0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0;
        if (!p3) {
            v0 = 8;
        } else {
            v0 = 0;
        }
        v2_1.layoutFilterOptions.setVisibility(v0);
        p1.d.setFilterEnabled(p3);
        return;
    }

    private static final void r0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.setNegativeEmotionFilterEnabled(p2);
        return;
    }

    private static final void s0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.os.Handler v4_2 = p3.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        v4_2.etFilterDays.requestFocus();
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.ui.materialHome.aiWork.d1(p3), 200);
        return;
    }

    private static final void t0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        android.view.inputmethod.InputMethodManager v0_3 = p4.a;
        int v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.etFilterDays.requestFocus();
        android.view.inputmethod.InputMethodManager v0_1 = p4.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.view.inputmethod.InputMethodManager v0_2 = v0_1.etFilterDays;
        String v3_0 = p4.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        v0_2.setSelection(v3_0.etFilterDays.getText().length());
        android.view.inputmethod.InputMethodManager v0_5 = p4.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        android.view.inputmethod.InputMethodManager v0_6 = ((android.view.inputmethod.InputMethodManager) v0_5);
        android.widget.EditText v4_1 = p4.a;
        if (v4_1 != null) {
            v1_0 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_6.showSoftInput(v1_0.etFilterDays, 1);
        return;
    }

    private static final void u0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p2) {
            p0.j0();
        }
        return;
    }

    private static final boolean v0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2 != 6) {
            return 0;
        } else {
            p0.j0();
            return 1;
        }
    }

    private static final void w0(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$likeModeCls");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$likeModeTvs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$likeModeIvs");
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.D0(p1, p2, p3, p0);
        return;
    }

    private static final void x0(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$followModeCls");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$followModeTvs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$followModeIvs");
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.C0(p1, p2, p3, p0);
        return;
    }

    private static final void y0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0;
        if (!p3) {
            v0 = 8;
        } else {
            v0 = 0;
        }
        v2_1.clLikeModeGroup.setVisibility(v0);
        p1.d.setLikeEnabled(p3);
        return;
    }

    private static final void z0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0;
        if (!p3) {
            v0 = 8;
        } else {
            v0 = 0;
        }
        v2_1.clBusinessToolEnabledInput.setVisibility(v0);
        p1.d.setBusinessToolEnabled(p3);
        return;
    }

    protected void initView()
    {
        android.widget.EditText v0_0 = this.getIntent();
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$initView$17 v1_0 = 0;
        if (v0_0 != null) {
            this.e = v0_0.getBooleanExtra("fromLocalityPage", 0);
        }
        android.widget.EditText v0_7 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding v2_0 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v4_12;
        if (!this.e) {
            v4_12 = 0;
        } else {
            v4_12 = 8;
        }
        v0_7.typeFrequencyChooseGroupView.setVisibility(v4_12);
        this.g = new java.util.ArrayList();
        android.widget.EditText v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        if ((!this.e) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "0"))) {
            int v4_51 = 8;
        } else {
            v4_51 = 0;
        }
        v0_20.clPersonnel.setVisibility(v4_51);
        android.widget.EditText v0_53 = this.e;
        int v4_52 = this.f;
        int v6_15 = new StringBuilder();
        v6_15.append("fromLocalityPage=");
        v6_15.append(v0_53);
        v6_15.append("---userType=");
        v6_15.append(v4_52);
        com.yunke.util.j.a("LogInterceptor", v6_15.toString());
        android.widget.EditText v0_56 = this.a;
        if (v0_56 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_56 = 0;
        }
        int v4_55;
        if (!this.e) {
            v4_55 = 0;
        } else {
            v4_55 = 8;
        }
        v0_56.clShortcuts.setVisibility(v4_55);
        android.widget.EditText v0_59 = this.a;
        if (v0_59 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_59 = 0;
        }
        int v4_57;
        if (!this.e) {
            v4_57 = 8;
        } else {
            v4_57 = 0;
        }
        v0_59.clTimeRangeContainer.setVisibility(v4_57);
        if (this.e) {
            android.widget.EditText v0_62 = this.a;
            if (v0_62 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_62 = 0;
            }
            v0_62.timeRangeChooseView.i("开始时间", "结束时间");
            android.widget.EditText v0_64 = this.a;
            if (v0_64 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_64 = 0;
            }
            v0_64.timeRangeChooseView.setEndTimeLineVisible(0);
        }
        android.widget.EditText v0_66 = this.a;
        if (v0_66 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_66 = 0;
        }
        v0_66.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$initView$2(this));
        android.widget.EditText v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvAddKj.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.f1(this));
        android.widget.EditText v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.EditText v0_4 = v0_3.clLike01;
        int v4_2 = this.a;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        android.widget.EditText v0_6 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_4, v4_2.clLike02}));
        int v4_4 = this.a;
        if (v4_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        int v4_5 = v4_4.tvLike01;
        int v6_0 = this.a;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        int v4_7 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v4_5, v6_0.tvLike02}));
        int v6_2 = this.a;
        if (v6_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        int v6_3 = v6_2.ivLike01;
        java.util.Iterator v7_0 = this.a;
        if (v7_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_0 = 0;
        }
        int v6_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v6_3, v7_0.ivLike02}));
        java.util.Iterator v7_4 = kotlin.collections.CollectionsKt.listOf(new String[] {"随机点赞", "全部点赞"}));
        int v8_1 = v4_7.size();
        androidx.constraintlayout.widget.ConstraintLayout v9_0 = 0;
        while (v9_0 < v8_1) {
            ((android.widget.TextView) v4_7.get(v9_0)).setText(((CharSequence) v7_4.get(v9_0)));
            v9_0++;
        }
        java.util.Iterator v7_5 = v0_6.iterator();
        int v8_2 = 0;
        while (v7_5.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v9_6 = v7_5.next();
            int v10_3 = (v8_2 + 1);
            if (v8_2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v9_6).setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.k1(v8_2, v0_6, v4_7, v6_5));
            v8_2 = v10_3;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.D0(v0_6, v4_7, v6_5, 0);
        android.widget.EditText v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        android.widget.EditText v0_10 = v0_9.clFollow01;
        int v4_9 = this.a;
        if (v4_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_9 = 0;
        }
        android.widget.EditText v0_12 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_10, v4_9.clFollow02}));
        int v4_11 = this.a;
        if (v4_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_11 = 0;
        }
        int v4_13 = v4_11.tvFollow01;
        int v6_6 = this.a;
        if (v6_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        int v4_15 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v4_13, v6_6.tvFollow02}));
        int v6_8 = this.a;
        if (v6_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_8 = 0;
        }
        int v6_9 = v6_8.ivFollow01;
        java.util.Iterator v7_6 = this.a;
        if (v7_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_6 = 0;
        }
        int v6_11 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v6_9, v7_6.ivFollow02}));
        java.util.Iterator v7_10 = kotlin.collections.CollectionsKt.listOf(new String[] {"随机关注", "全部关注"}));
        int v8_4 = v4_15.size();
        androidx.constraintlayout.widget.ConstraintLayout v9_2 = 0;
        while (v9_2 < v8_4) {
            ((android.widget.TextView) v4_15.get(v9_2)).setText(((CharSequence) v7_10.get(v9_2)));
            v9_2++;
        }
        java.util.Iterator v7_11 = v0_12.iterator();
        int v8_5 = 0;
        while (v7_11.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v9_4 = v7_11.next();
            int v10_0 = (v8_5 + 1);
            if (v8_5 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v9_4).setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.l1(v8_5, v0_12, v4_15, v6_11));
            v8_5 = v10_0;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity.C0(v0_12, v4_15, v6_11, 0);
        this.E0();
        this.b = new java.util.ArrayList();
        this.initLiveData();
        this.J0();
        this.F0();
        android.widget.EditText v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.switchLike.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.m1(this));
        android.widget.EditText v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.switchBusinessToolEnabled.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.x0(this));
        android.widget.EditText v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.switchOneClickLeadEnabled.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.y0(this));
        android.widget.EditText v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.switchFollow.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.z0(this));
        android.widget.EditText v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.switchReplyDm.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.a1(this));
        android.widget.EditText v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.switchReplyComment.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.b1(this));
        android.widget.EditText v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.switchFilter.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.c1(this));
        android.widget.EditText v0_33 = this.a;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.switchNegative.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.g1(this));
        android.widget.EditText v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.tvFilterDaysModify.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.h1(this));
        android.widget.EditText v0_37 = this.a;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        int v4_38;
        if (this.d.getLikeEnabled() <= 0) {
            v4_38 = 8;
        } else {
            v4_38 = 0;
        }
        v0_37.clLikeModeGroup.setVisibility(v4_38);
        android.widget.EditText v0_39 = this.a;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        int v4_41;
        if (this.d.getFollowEnabled() <= 0) {
            v4_41 = 8;
        } else {
            v4_41 = 0;
        }
        v0_39.clFollowModeGroup.setVisibility(v4_41);
        android.widget.EditText v0_41 = this.a;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        int v4_44;
        if (this.d.getReplyPrivateEnabled() != 1) {
            v4_44 = 8;
        } else {
            v4_44 = 0;
        }
        v0_41.typeChooseDmView.setVisibility(v4_44);
        android.widget.EditText v0_43 = this.a;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        int v4_48;
        if (this.d.getReplyCommentEnabled() != 1) {
            v4_48 = 8;
        } else {
            v4_48 = 0;
        }
        v0_43.typeChooseCommentView.setVisibility(v4_48);
        android.widget.EditText v0_45 = this.a;
        if (v0_45 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_45 = 0;
        }
        if (this.d.getFilterEnabled() <= 0) {
            v1_0 = 8;
        }
        v0_45.layoutFilterOptions.setVisibility(v1_0);
        android.widget.EditText v0_47 = this.a;
        if (v0_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_47 = 0;
        }
        v0_47.etFilterDays.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.i1(this));
        android.widget.EditText v0_49 = this.a;
        if (v0_49 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_49 = 0;
        }
        v0_49.etFilterDays.setOnEditorActionListener(new com.yunke.helper.ui.materialHome.aiWork.j1(this));
        android.widget.EditText v0_51 = this.a;
        if (v0_51 != null) {
            v2_0 = v0_51;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.etFilterDays.addTextChangedListener(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity$initView$17(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiTiktokVideoCommentSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…oCommentSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
