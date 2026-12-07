package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWechatVideoCommentSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding a;
    private java.util.ArrayList b;
    private final kotlin.Lazy c;
    private com.yunke.repository.model.WechatVideoCommentTaskModel d;
    private boolean e;
    private String f;
    private java.util.ArrayList g;
    private final kotlin.Lazy h;

    static AiWechatVideoCommentSettingActivity()
    {
        return;
    }

    public AiWechatVideoCommentSettingActivity()
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity v0_1 = ;
v0_1.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.d = new com.yunke.repository.model.WechatVideoCommentTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777215, 0);
        v0_1.f = com.yunke.login.l0.C().userType;
        v0_1.h = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$special$$inlined$viewModels$default$5(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$special$$inlined$viewModels$default$4(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$special$$inlined$viewModels$default$6(0, v0_1));
        return;
    }

    private final void A0()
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

    private final void B0()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.z2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.btnSave.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.y2(this));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvPersonnel.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.z2(this));
        return;
    }

    private static final void C0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        com.yunke.repository.model.WechatVideoCommentTaskModel v6_25 = p5.a;
        String v0_0 = 0;
        if (v6_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_25 = 0;
        }
        com.yunke.repository.model.WechatVideoCommentTaskModel v6_1 = v6_25.typeFrequencyChooseGroupView.getType();
        if (v6_1 >= null) {
            int v3 = 1;
            p5.d.setFrequencyType((v6_1 + 1));
            com.yunke.repository.model.WechatVideoCommentTaskModel v6_14 = p5.d.getFrequencyType();
            if (v6_14 == 1) {
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_31 = p5.d;
                String v4_26 = p5.a;
                if (v4_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_26 = 0;
                }
                v6_31.setFrequencyInterval(v4_26.typeFrequencyChooseGroupView.getMinute());
            } else {
                if (v6_14 == 2) {
                    com.yunke.repository.model.WechatVideoCommentTaskModel v6_57 = p5.d;
                    String v4_29 = p5.a;
                    if (v4_29 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_29 = 0;
                    }
                    v6_57.setFrequencyInterval(v4_29.typeFrequencyChooseGroupView.getHour());
                } else {
                    if (v6_14 == 3) {
                        com.yunke.repository.model.WechatVideoCommentTaskModel v6_58 = p5.d;
                        String v4_33 = p5.a;
                        if (v4_33 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_33 = 0;
                        }
                        v6_58.setFrequencyDailyTime(v4_33.typeFrequencyChooseGroupView.getDayTime());
                    }
                }
            }
            if ((p5.d.getFrequencyType() != 1) || (p5.d.getFrequencyInterval() >= 5)) {
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_63 = p5.d;
                String v4_37 = p5.a;
                if (v4_37 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_37 = 0;
                }
                v6_63.setLikeEnabled(v4_37.switchLike.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_64 = p5.d;
                String v4_40 = p5.a;
                if (v4_40 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_40 = 0;
                }
                String v4_46;
                if (!v4_40.clLike01.isSelected()) {
                    String v4_43 = p5.a;
                    if (v4_43 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_43 = 0;
                    }
                    if (!v4_43.clLike02.isSelected()) {
                        v4_46 = 1;
                    } else {
                        v4_46 = 2;
                    }
                }
                v6_64.setLikeType(v4_46);
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_66 = p5.d;
                String v4_47 = p5.a;
                if (v4_47 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_47 = 0;
                }
                v6_66.setFollowEnabled(v4_47.switchFollow.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_67 = p5.d;
                String v4_0 = p5.a;
                if (v4_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_0 = 0;
                }
                String v4_6;
                if (!v4_0.clFollow01.isSelected()) {
                    String v4_3 = p5.a;
                    if (v4_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v4_3 = 0;
                    }
                    if (!v4_3.clFollow02.isSelected()) {
                        v4_6 = 1;
                    } else {
                        v4_6 = 2;
                    }
                }
                v6_67.setFollowType(v4_6);
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_2 = p5.d;
                String v4_7 = p5.a;
                if (v4_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_7 = 0;
                }
                v6_2.setReplyPrivateEnabled(v4_7.switchReplyDm.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_3 = p5.d;
                String v4_10 = p5.a;
                if (v4_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_10 = 0;
                }
                v6_3.setReplyPrivateType(v4_10.typeChooseDmView.getChooseId());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_4 = p5.d;
                String v4_13 = p5.a;
                if (v4_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_13 = 0;
                }
                v6_4.setReplyPrivateContent(v4_13.typeChooseDmView.getContent());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_6 = p5.d;
                String v4_16 = p5.a;
                if (v4_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_16 = 0;
                }
                v6_6.setReplyCommentEnabled(v4_16.switchReplyComment.isChecked());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_7 = p5.d;
                String v4_19 = p5.a;
                if (v4_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_19 = 0;
                }
                v6_7.setReplyCommentType(v4_19.typeChooseCommentView.getChooseId());
                com.yunke.repository.model.WechatVideoCommentTaskModel v6_9 = p5.d;
                String v4_22 = p5.a;
                if (v4_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_22 = 0;
                }
                v6_9.setReplyCommentContent(v4_22.typeChooseCommentView.getContent());
                if ((p5.d.getReplyCommentEnabled() != 0) || (p5.d.getReplyPrivateEnabled() != 0)) {
                    if ((p5.d.getReplyCommentEnabled() != 1) || ((p5.d.getReplyCommentType() == 2) || (!android.text.TextUtils.isEmpty(p5.d.getReplyCommentContent())))) {
                        if ((p5.d.getReplyPrivateEnabled() != 1) || ((p5.d.getReplyPrivateType() == 2) || (!android.text.TextUtils.isEmpty(p5.d.getReplyPrivateContent())))) {
                            if (p5.d.getReplyCommentType() == 2) {
                                p5.d.setReplyCommentContent("");
                            }
                            if (p5.d.getReplyPrivateType() == 2) {
                                p5.d.setReplyPrivateContent("");
                            }
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_37 = p5.d;
                            com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v2_2 = p5.a;
                            if (v2_2 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_2 = 0;
                            }
                            v6_37.setFilterEnabled(v2_2.switchFilter.isChecked());
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_38 = p5.d;
                            com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v2_5 = p5.a;
                            if (v2_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_5 = 0;
                            }
                            com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v2_9 = kotlin.text.StringsKt.toIntOrNull(v2_5.etFilterDays.getText().toString());
                            if (v2_9 != null) {
                                v3 = v2_9.intValue();
                            }
                            v6_38.setTimeFilterDays(v3);
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_39 = p5.d;
                            com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v2_10 = p5.a;
                            if (v2_10 != null) {
                                v0_0 = v2_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v6_39.setNegativeEmotionFilterEnabled(v0_0.switchNegative.isChecked());
                            com.yunke.repository.model.WechatVideoCommentTaskModel v6_41 = com.yunke.util.GsonUtils.a.d(p5.d);
                            String v0_5 = new StringBuilder();
                            v0_5.append("微信视频号获取评论==");
                            v0_5.append(v6_41);
                            com.yunke.util.j.a("微信视频号获取评论", v0_5.toString());
                            if (p5.e) {
                                if ((kotlin.jvm.internal.Intrinsics.areEqual(p5.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(p5.f, "2"))) {
                                    com.yunke.repository.model.WechatVideoCommentTaskModel v6_48 = p5.g;
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_48);
                                    if (v6_48.isEmpty()) {
                                        com.yunke.helper.util.f.a("执行人员不能为空");
                                        return;
                                    }
                                }
                                p5.g0(p5.d);
                                return;
                            } else {
                                p5.k0().i(p5.d);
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

    private static final void D0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.E0();
        return;
    }

    private final void E0()
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
        v0_1.putExtra("showUser", 1);
        String v1_5 = this.g;
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.g));
        }
        String v1_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_3 != null) {
            v1_3.c(v0_1, 0, new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$showTaskPeople$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    private final void F0()
    {
        int v0_0 = this.a;
        int v2_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v6_1;
        java.util.List v3_36 = v0_0.typeFrequencyChooseGroupView;
        java.util.List v4_0 = kotlin.ranges.RangesKt.coerceAtLeast((this.d.getFrequencyType() - 1), 0);
        if (this.d.getFrequencyType() != 1) {
            v6_1 = 0;
        } else {
            v6_1 = Integer.valueOf(this.d.getFrequencyInterval());
        }
        android.widget.ImageView v7_7;
        if (this.d.getFrequencyType() != 2) {
            v7_7 = 0;
        } else {
            v7_7 = Integer.valueOf(this.d.getFrequencyInterval());
        }
        int v8_1;
        if (this.d.getFrequencyType() != 3) {
            v8_1 = 0;
        } else {
            v8_1 = this.d.getFrequencyDailyTime();
        }
        int v0_43;
        v3_36.F(v4_0, 1, v6_1, v7_7, v8_1);
        int v0_42 = this.d.getLikeType();
        if ((v0_42 != 1) && (v0_42 == 2)) {
            v0_43 = 1;
        } else {
            v0_43 = 0;
        }
        java.util.List v3_35 = this.a;
        if (v3_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_35 = 0;
        }
        java.util.List v3_37 = v3_35.clLike01;
        java.util.List v4_8 = this.a;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        java.util.List v3_39 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v3_37, v4_8.clLike02}));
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
        int v6_0 = v3_39.size();
        android.widget.ImageView v7_0 = 0;
        while(true) {
            int v8_0 = 8;
            if (v7_0 >= v6_0) {
                break;
            }
            int v12;
            if (v7_0 != v0_43) {
                v12 = 0;
            } else {
                v12 = 1;
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v3_39.get(v7_0)).setSelected(v12);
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
        int v0_4 = this.a;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        java.util.List v3_5;
        if (this.d.getFollowEnabled() <= 0) {
            v3_5 = 0;
        } else {
            v3_5 = 1;
        }
        v0_4.switchFollow.setChecked(v3_5);
        int v0_6 = this.a;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        java.util.List v3_8;
        if (this.d.getReplyPrivateEnabled() != 1) {
            v3_8 = 0;
        } else {
            v3_8 = 1;
        }
        v0_6.switchReplyDm.setChecked(v3_8);
        int v0_8 = this.a;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        java.util.List v3_11;
        if (this.d.getReplyCommentEnabled() != 1) {
            v3_11 = 0;
        } else {
            v3_11 = 1;
        }
        v0_8.switchReplyComment.setChecked(v3_11);
        int v0_11 = this.a;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.typeChooseDmView.m(this.d.getReplyPrivateType(), 1);
        int v0_13 = this.a;
        if (v0_13 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.typeChooseDmView.setContent(this.d.getReplyPrivateContent());
        int v0_16 = this.a;
        if (v0_16 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.typeChooseCommentView.m(this.d.getReplyCommentType(), 1);
        int v0_18 = this.a;
        if (v0_18 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.typeChooseCommentView.setContent(this.d.getReplyCommentContent());
        int v0_20 = this.a;
        if (v0_20 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        java.util.List v3_22;
        if (this.d.getFilterEnabled() <= 0) {
            v3_22 = 0;
        } else {
            v3_22 = 1;
        }
        v0_20.switchFilter.setChecked(v3_22);
        int v0_23 = this.a;
        if (v0_23 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        int v0_24 = v0_23.etFilterDays;
        java.util.List v3_25 = Integer.valueOf(this.d.getTimeFilterDays());
        if (v3_25.intValue() <= 0) {
            v3_25 = 0;
        }
        java.util.List v3_26;
        if (v3_25 == null) {
            v3_26 = 1;
        } else {
            v3_26 = v3_25.intValue();
        }
        v0_24.setText(String.valueOf(v3_26));
        int v0_26 = this.a;
        if (v0_26 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        java.util.List v3_30;
        if (this.d.getNegativeEmotionFilterEnabled() <= 0) {
            v3_30 = 0;
        } else {
            v3_30 = 1;
        }
        int v0_30;
        v0_26.switchNegative.setChecked(v3_30);
        int v0_29 = this.d.getFollowType();
        if ((v0_29 != 1) && (v0_29 == 2)) {
            v0_30 = 1;
        } else {
            v0_30 = 0;
        }
        java.util.List v3_31 = this.a;
        if (v3_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_31 = 0;
        }
        java.util.List v3_32 = v3_31.clFollow01;
        java.util.List v4_2 = this.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        java.util.List v3_34 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v3_32, v4_2.clFollow02}));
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
        int v2_1 = v3_34.size();
        int v5_4 = 0;
        while (v5_4 < v2_1) {
            int v6_3;
            if (v5_4 != v0_30) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            int v6_4;
            ((androidx.constraintlayout.widget.ConstraintLayout) v3_34.get(v5_4)).setSelected(v6_3);
            ((android.widget.TextView) v4_7.get(v5_4)).setSelected(v6_3);
            android.widget.ImageView v7_5 = v1_3.get(v5_4);
            if (v6_3 == 0) {
                v6_4 = 8;
            } else {
                v6_4 = 0;
            }
            ((android.widget.ImageView) v7_5).setVisibility(v6_4);
            v5_4++;
        }
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.x0(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.l0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.q0(p0, p1, p2);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.C0(p0, p1);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.p0(p0);
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.D0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.w0(p0, p1, p2);
        return;
    }

    public static synthetic void Q(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.m0(p0, p1, p2);
        return;
    }

    public static synthetic void R(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.t0(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.v0(p0, p1, p2);
        return;
    }

    public static synthetic void T(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.s0(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.n0(p0, p1, p2);
        return;
    }

    public static synthetic boolean V(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.r0(p0, p1, p2, p3);
    }

    public static synthetic void W(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.o0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.u0(p0, p1, p2);
        return;
    }

    public static final synthetic void Y(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0)
    {
        p0.f0();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding Z(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.ArrayList a0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel b0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0)
    {
        return p0.k0();
    }

    public static final synthetic void c0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, java.util.ArrayList p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void d0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, com.yunke.repository.model.WechatVideoCommentTaskModel p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void e0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0)
    {
        p0.F0();
        return;
    }

    private final void f0()
    {
        android.content.pm.ShortcutManager v0_2 = ((android.content.pm.ShortcutManager) this.getSystemService(android.content.pm.ShortcutManager));
        if ((v0_2 != null) && (v0_2.isRequestPinShortcutSupported() == 1)) {
            android.content.pm.ShortcutInfo v1_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("myapp://wechatvideocommentsend")).setClass(this, com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "Intent(Intent.ACTION_VIE…mentActivity::class.java)");
            android.content.pm.ShortcutInfo v1_3 = new android.content.pm.ShortcutInfo$Builder(this, "wechatvcomment").setShortLabel("视频号互动").setLongLabel("视频号互动").setIcon(android.graphics.drawable.Icon.createWithResource(this, 2131233240)).setIntent(v1_1).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "Builder(this, \"wechatvco…                 .build()");
            v0_2.requestPinShortcut(v1_3, android.app.PendingIntent.getBroadcast(this, 0, v0_2.createShortcutResultIntent(v1_3), 67108864).getIntentSender());
        }
        return;
    }

    private final void g0(com.yunke.repository.model.WechatVideoCommentTaskModel p6)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$addTask$1 v0_5 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
        com.yunke.common.net.request.TaskAddSnsNewsBody v1_1 = new com.yunke.common.net.request.TaskAddSnsNewsBody();
        v1_1.setTaskType(22);
        v1_1.setTaskTypeQ("1");
        v1_1.setAddType(1);
        com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v3_2 = new StringBuilder();
        v3_2.append("视频号互动任务");
        v3_2.append(v0_5);
        v1_1.setTaskName(v3_2.toString());
        v1_1.setAddScene("APP");
        v1_1.setMaterialSource("0");
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$addTask$1 v0_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v3_3 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v1_1.setStartTime(v0_4.timeRangeChooseView.getStartTime());
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$addTask$1 v0_8 = this.a;
        if (v0_8 != null) {
            v3_3 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.setEndTime(v3_3.timeRangeChooseView.getEndTime());
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
            com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$addTask$1 v0_15 = this.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_15);
            v1_1.setDoMansElement(this.j0(v0_15));
        }
        v1_1.setInteractConfig(p6);
        retrofit2.Call v6_2 = com.yunke.util.GsonUtils.a.d(v1_1);
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$addTask$1 v0_18 = new StringBuilder();
        v0_18.append("本地创建任务=");
        v0_18.append(v6_2);
        com.yunke.util.j.a("微信视频号互动", v0_18.toString());
        com.yunke.common.net.d.D().b(v1_1).enqueue(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$addTask$1(this));
        return;
    }

    private final void h0()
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
        com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v3_0 = kotlin.ranges.RangesKt.coerceIn(v0_3, 1, 365);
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
            com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v3_2 = this.a;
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

    private final com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel i0()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel) this.h.getValue());
    }

    private final void initLiveData()
    {
        if (this.e) {
            if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
                this.i0().d();
            }
        } else {
            this.k0().g();
        }
        this.k0().b().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$initLiveData$1(this)));
        this.k0().e().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$initLiveData$2(this)));
        return;
    }

    private final java.util.ArrayList j0(java.util.ArrayList p5)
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

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel k0()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel) this.c.getValue());
    }

    private static final void l0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.lxj.xpopup.XPopup$Builder(p2).r(new com.yunke.helper.dialog.TiktokKjDialog(p2).a0(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$initView$3$1(p2))).P();
        return;
    }

    private static final void m0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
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

    private static final void n0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.setNegativeEmotionFilterEnabled(p2);
        return;
    }

    private static final void o0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.os.Handler v4_2 = p3.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        v4_2.etFilterDays.requestFocus();
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.ui.materialHome.aiWork.s2(p3), 200);
        return;
    }

    private static final void p0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p4)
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

    private static final void q0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p2) {
            p0.h0();
        }
        return;
    }

    private static final boolean r0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p0, android.widget.TextView p1, int p2, android.view.KeyEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p2 != 6) {
            return 0;
        } else {
            p0.h0();
            return 1;
        }
    }

    private static final void s0(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$likeModeCls");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$likeModeTvs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$likeModeIvs");
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.z0(p1, p2, p3, p0);
        return;
    }

    private static final void t0(int p0, java.util.List p1, java.util.List p2, java.util.List p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$followModeCls");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$followModeTvs");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$followModeIvs");
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.y0(p1, p2, p3, p0);
        return;
    }

    private static final void u0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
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

    private static final void v0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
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

    private static final void w0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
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

    private static final void x0(com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity p1, android.widget.CompoundButton p2, boolean p3)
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

    private static final void y0(java.util.List p5, java.util.List p6, java.util.List p7, int p8)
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

    private static final void z0(java.util.List p5, java.util.List p6, java.util.List p7, int p8)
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

    protected void initView()
    {
        android.widget.EditText v0_0 = this.getIntent();
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$initView$15 v1_0 = 0;
        if (v0_0 != null) {
            this.e = v0_0.getBooleanExtra("fromLocalityPage", 0);
        }
        android.widget.EditText v0_3 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding v2_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        int v4_12;
        if (!this.e) {
            v4_12 = 0;
        } else {
            v4_12 = 8;
        }
        v0_3.typeFrequencyChooseGroupView.setVisibility(v4_12);
        this.g = new java.util.ArrayList();
        android.widget.EditText v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        if ((!this.e) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "0"))) {
            int v4_44 = 8;
        } else {
            v4_44 = 0;
        }
        v0_19.clPersonnel.setVisibility(v4_44);
        android.widget.EditText v0_45 = this.a;
        if (v0_45 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_45 = 0;
        }
        int v4_46;
        if (!this.e) {
            v4_46 = 0;
        } else {
            v4_46 = 8;
        }
        v0_45.clShortcuts.setVisibility(v4_46);
        android.widget.EditText v0_47 = this.a;
        if (v0_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_47 = 0;
        }
        int v4_48;
        if (!this.e) {
            v4_48 = 8;
        } else {
            v4_48 = 0;
        }
        v0_47.clTimeRangeContainer.setVisibility(v4_48);
        if (this.e) {
            android.widget.EditText v0_51 = this.a;
            if (v0_51 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_51 = 0;
            }
            v0_51.timeRangeChooseView.i("开始时间", "结束时间");
            android.widget.EditText v0_53 = this.a;
            if (v0_53 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_53 = 0;
            }
            v0_53.timeRangeChooseView.setEndTimeLineVisible(0);
        }
        android.widget.EditText v0_55 = this.a;
        if (v0_55 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_55 = 0;
        }
        v0_55.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$initView$2(this));
        android.widget.EditText v0_57 = this.a;
        if (v0_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_57 = 0;
        }
        v0_57.tvAddKj.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.a3(this));
        android.widget.EditText v0_59 = this.a;
        if (v0_59 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_59 = 0;
        }
        android.widget.EditText v0_60 = v0_59.clLike01;
        int v4_54 = this.a;
        if (v4_54 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_54 = 0;
        }
        android.widget.EditText v0_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_60, v4_54.clLike02}));
        int v4_1 = this.a;
        if (v4_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        int v4_2 = v4_1.tvLike01;
        int v6_0 = this.a;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        int v4_4 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v4_2, v6_0.tvLike02}));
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
        int v8_1 = v4_4.size();
        androidx.constraintlayout.widget.ConstraintLayout v9_0 = 0;
        while (v9_0 < v8_1) {
            ((android.widget.TextView) v4_4.get(v9_0)).setText(((CharSequence) v7_4.get(v9_0)));
            v9_0++;
        }
        java.util.Iterator v7_5 = v0_2.iterator();
        int v8_2 = 0;
        while (v7_5.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v9_6 = v7_5.next();
            int v10_3 = (v8_2 + 1);
            if (v8_2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v9_6).setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.d3(v8_2, v0_2, v4_4, v6_5));
            v8_2 = v10_3;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.z0(v0_2, v4_4, v6_5, 0);
        android.widget.EditText v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        android.widget.EditText v0_6 = v0_5.clFollow01;
        int v4_6 = this.a;
        if (v4_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_6 = 0;
        }
        android.widget.EditText v0_8 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v0_6, v4_6.clFollow02}));
        int v4_8 = this.a;
        if (v4_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        int v4_9 = v4_8.tvFollow01;
        int v6_6 = this.a;
        if (v6_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        int v4_11 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v4_9, v6_6.tvFollow02}));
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
        int v8_4 = v4_11.size();
        androidx.constraintlayout.widget.ConstraintLayout v9_2 = 0;
        while (v9_2 < v8_4) {
            ((android.widget.TextView) v4_11.get(v9_2)).setText(((CharSequence) v7_10.get(v9_2)));
            v9_2++;
        }
        java.util.Iterator v7_11 = v0_8.iterator();
        int v8_5 = 0;
        while (v7_11.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v9_4 = v7_11.next();
            int v10_0 = (v8_5 + 1);
            if (v8_5 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v9_4).setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.e3(v8_5, v0_8, v4_11, v6_11));
            v8_5 = v10_0;
        }
        com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity.y0(v0_8, v4_11, v6_11, 0);
        this.A0();
        this.b = new java.util.ArrayList();
        this.initLiveData();
        this.F0();
        this.B0();
        android.widget.EditText v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.switchLike.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.f3(this));
        android.widget.EditText v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.switchFollow.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.g3(this));
        android.widget.EditText v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.switchReplyDm.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.t2(this));
        android.widget.EditText v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.switchReplyComment.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.u2(this));
        android.widget.EditText v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.switchFilter.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.v2(this));
        android.widget.EditText v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.switchNegative.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.w2(this));
        android.widget.EditText v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.tvFilterDaysModify.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.x2(this));
        android.widget.EditText v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        int v4_29;
        if (this.d.getLikeEnabled() <= 0) {
            v4_29 = 8;
        } else {
            v4_29 = 0;
        }
        v0_28.clLikeModeGroup.setVisibility(v4_29);
        android.widget.EditText v0_31 = this.a;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        int v4_33;
        if (this.d.getFollowEnabled() <= 0) {
            v4_33 = 8;
        } else {
            v4_33 = 0;
        }
        v0_31.clFollowModeGroup.setVisibility(v4_33);
        android.widget.EditText v0_33 = this.a;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        int v4_36;
        if (this.d.getReplyPrivateEnabled() != 1) {
            v4_36 = 8;
        } else {
            v4_36 = 0;
        }
        v0_33.typeChooseDmView.setVisibility(v4_36);
        android.widget.EditText v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        int v4_40;
        if (this.d.getReplyCommentEnabled() != 1) {
            v4_40 = 8;
        } else {
            v4_40 = 0;
        }
        v0_35.typeChooseCommentView.setVisibility(v4_40);
        android.widget.EditText v0_37 = this.a;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        if (this.d.getFilterEnabled() <= 0) {
            v1_0 = 8;
        }
        v0_37.layoutFilterOptions.setVisibility(v1_0);
        android.widget.EditText v0_39 = this.a;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.etFilterDays.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.b3(this));
        android.widget.EditText v0_41 = this.a;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.etFilterDays.setOnEditorActionListener(new com.yunke.helper.ui.materialHome.aiWork.c3(this));
        android.widget.EditText v0_43 = this.a;
        if (v0_43 != null) {
            v2_0 = v0_43;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.etFilterDays.addTextChangedListener(new com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity$initView$15(this));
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiWechatVideoCommentSettingBinding.inflate(android.view.LayoutInflater.from(this));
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
