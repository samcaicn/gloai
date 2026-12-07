package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWeChatGrowthSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.repository.model.WeChatGrowthTaskModel a;
    private java.util.ArrayList b;
    private com.yunke.helper.ui.databinding.ActivityAiWechatGrowthBinding c;
    private com.zhy.view.flowlayout.b d;

    static AiWeChatGrowthSettingActivity()
    {
        return;
    }

    public AiWeChatGrowthSettingActivity()
    {
        this.a = new com.yunke.repository.model.WeChatGrowthTaskModel(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.V(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.T(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity.U(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiWechatGrowthBinding M(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.zhy.view.flowlayout.b N(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.ArrayList O(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0)
    {
        p0.S();
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0, java.util.ArrayList p1)
    {
        p0.b = p1;
        return;
    }

    private final void R()
    {
        android.widget.RadioButton v1_0 = "";
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_setting", "");
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = ((com.yunke.repository.model.WeChatGrowthTaskModel) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity$getHistory$settingEntity$1().getType()));
            if (v0_2 != null) {
                com.yunke.helper.ui.databinding.ActivityAiWechatGrowthBinding v4 = 0;
                if (v0_2.getSendMsgType() == 1) {
                    int v7_5 = v0_2.getLabels();
                    String[] v8_1 = new StringBuilder();
                    v8_1.append("labels:");
                    v8_1.append(v7_5);
                    com.yunke.util.LogUtils.a.c(v8_1.toString());
                    if (!android.text.TextUtils.isEmpty(v7_5)) {
                        int v2_13 = this.c;
                        if (v2_13 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_13 = 0;
                        }
                        v2_13.allRadio.setChecked(0);
                        int v2_15 = this.c;
                        if (v2_15 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_15 = 0;
                        }
                        v2_15.labelRadio.setChecked(1);
                        int v2_19 = kotlin.text.StringsKt.split$default(v7_5, new String[] {","}), 0, 0, 6, 0);
                        if (!v2_19.isEmpty()) {
                            int v7_8 = new java.util.ArrayList();
                            this.b = v7_8;
                            v7_8.addAll(v2_19);
                        }
                        int v2_20 = this.c;
                        if (v2_20 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_20 = 0;
                        }
                        v2_20.glLable.setVisibility(0);
                        int v2_23 = this.c;
                        if (v2_23 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_23 = 0;
                        }
                        v2_23.tvLabel.setVisibility(0);
                        this.S();
                    }
                }
                int v2_25 = this.c;
                if (v2_25 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_25 = 0;
                }
                int v7_10;
                if (v0_2.getSendMsgType() != 1) {
                    v7_10 = 0;
                } else {
                    v7_10 = 1;
                }
                v2_25.sbComment.setChecked(v7_10);
                int v2_28 = this.c;
                if (v2_28 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_28 = 0;
                }
                int v7_12;
                if (v0_2.getVideoType() != 1) {
                    v7_12 = 0;
                } else {
                    v7_12 = 1;
                }
                v2_28.sbWxInteractionVideo.setChecked(v7_12);
                int v2_0 = this.c;
                if (v2_0 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_0 = 0;
                }
                int v7_1;
                if (v0_2.getFriendCircleType() != 1) {
                    v7_1 = 0;
                } else {
                    v7_1 = 1;
                }
                v2_0.sbWxInteractionFriends.setChecked(v7_1);
                int v2_2 = this.c;
                if (v2_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_2 = 0;
                }
                int v2_3 = v2_2.etCommentContent;
                if (!android.text.TextUtils.isEmpty(v0_2.getSendMsg())) {
                    v1_0 = v0_2.getSendMsg();
                }
                v2_3.setText(v1_0);
                android.widget.RadioButton v1_1 = this.c;
                if (v1_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_1 = 0;
                }
                int v2_5;
                if (v0_2.getStartTime() != 0) {
                    v2_5 = 0;
                } else {
                    v2_5 = 1;
                }
                v1_1.allTimeRadio.setChecked(v2_5);
                android.widget.RadioButton v1_3 = this.c;
                if (v1_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_3 = 0;
                }
                int v2_7;
                if (v0_2.getStartTime() != 1) {
                    v2_7 = 0;
                } else {
                    v2_7 = 1;
                }
                v1_3.all918Radio.setChecked(v2_7);
                android.widget.RadioButton v1_5 = this.c;
                if (v1_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_5 = 0;
                }
                int v2_9;
                if (v0_2.getStartTime() != 2) {
                    v2_9 = 0;
                } else {
                    v2_9 = 1;
                }
                v1_5.all921Radio.setChecked(v2_9);
                if (v0_2.getSendMsgType() == 1) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.c;
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_4 = 0;
                    }
                    v0_4.clCommentContent.setVisibility(0);
                    androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.c;
                    if (v0_6 != null) {
                        v4 = v0_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4.clStartChooseFriend.setVisibility(0);
                }
            }
        }
        return;
    }

    private final void S()
    {
        this.d = new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity$initLabelAdapter$1(this, this.b);
        com.zhy.view.flowlayout.TagFlowLayout v0_2 = this.c;
        String v1_1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_1 = v0_2.glLable;
        String v2_0 = this.d;
        if (v2_0 != null) {
            v1_1 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
        }
        v0_1.setAdapter(v1_1);
        return;
    }

    private static final void T(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.a.setVideoType(p2);
        return;
    }

    private static final void U(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.a.setFriendCircleType(p2);
        return;
    }

    private static final void V(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.databinding.ActivityAiWechatGrowthBinding v0 = 0;
        if (p5 == 0) {
            p3.a.setSendMsgType(0);
            androidx.constraintlayout.widget.ConstraintLayout v4_1 = p3.c;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            v4_1.clCommentContent.setVisibility(8);
            androidx.constraintlayout.widget.ConstraintLayout v3_1 = p3.c;
            if (v3_1 != null) {
                v0 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.clStartChooseFriend.setVisibility(8);
            return;
        } else {
            p3.a.setSendMsgType(1);
            int v5_3 = p3.c;
            if (v5_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_3 = 0;
            }
            v5_3.clCommentContent.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v3_3 = p3.c;
            if (v3_3 != null) {
                v0 = v3_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0.clStartChooseFriend.setVisibility(0);
            return;
        }
    }

    private final void W(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    private final void X()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v0_9 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity$showSelectLabel$1().getType())));
        }
        java.util.ArrayList v0_3 = this.b;
        if (v0_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            if (v0_3.size() > 0) {
                java.util.ArrayList v0_5 = this.b;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                v4_1.addAll(v0_5);
            }
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity$showSelectLabel$2(this)).show();
        return;
    }

    protected void initView()
    {
        com.lihang.ShadowLayout v0_0 = this.c;
        com.yunke.helper.ui.databinding.ActivityAiWechatGrowthBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthSettingActivity$initView$1(this));
        this.b = new java.util.ArrayList();
        com.lihang.ShadowLayout v0_13 = this.c;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.allRadio.setChecked(1);
        com.lihang.ShadowLayout v0_20 = this.c;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.allTimeRadio.setChecked(1);
        com.lihang.ShadowLayout v0_22 = this.c;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        com.lihang.ShadowLayout v0_23 = v0_22.allRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "binding.allRadio");
        this.W(2131232853, v0_23);
        com.lihang.ShadowLayout v0_24 = this.c;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        com.lihang.ShadowLayout v0_25 = v0_24.labelRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_25, "binding.labelRadio");
        this.W(2131232853, v0_25);
        com.lihang.ShadowLayout v0_26 = this.c;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        com.lihang.ShadowLayout v0_27 = v0_26.allTimeRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_27, "binding.allTimeRadio");
        this.W(2131232853, v0_27);
        com.lihang.ShadowLayout v0_28 = this.c;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        com.lihang.ShadowLayout v0_29 = v0_28.all918Radio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_29, "binding.all918Radio");
        this.W(2131232853, v0_29);
        com.lihang.ShadowLayout v0_30 = this.c;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        com.lihang.ShadowLayout v0_32 = v0_30.all921Radio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_32, "binding.all921Radio");
        this.W(2131232853, v0_32);
        this.R();
        com.lihang.ShadowLayout v0_33 = this.c;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.tvStart.setOnClickListener(this);
        com.lihang.ShadowLayout v0_35 = this.c;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.tvLabel.setOnClickListener(this);
        com.lihang.ShadowLayout v0_37 = this.c;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.sbWxInteractionVideo.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.t1(this));
        com.lihang.ShadowLayout v0_39 = this.c;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.sbWxInteractionFriends.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.u1(this));
        com.lihang.ShadowLayout v0_41 = this.c;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.sbComment.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.v1(this));
        com.lihang.ShadowLayout v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clCommentClear.setOnClickListener(this);
        com.lihang.ShadowLayout v0_6 = this.c;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clCommentPaste.setOnClickListener(this);
        com.lihang.ShadowLayout v0_8 = this.c;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.slAll.setOnClickListener(this);
        com.lihang.ShadowLayout v0_10 = this.c;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.slWcLabel.setOnClickListener(this);
        com.lihang.ShadowLayout v0_12 = this.c;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.slAllTime.setOnClickListener(this);
        com.lihang.ShadowLayout v0_15 = this.c;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.sl918Time.setOnClickListener(this);
        com.lihang.ShadowLayout v0_17 = this.c;
        if (v0_17 != null) {
            v1 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.sl921Time.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p18)
    {
        int v2_26;
        String v1_0 = 0;
        if (p18 == null) {
            v2_26 = 0;
        } else {
            v2_26 = Integer.valueOf(p18.getId());
        }
        String v3_3 = this.c;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        String v3_8 = v3_3.slWcLabel.getId();
        if ((v2_26 == 0) || (v2_26.intValue() != v3_8)) {
            String v3_40 = this.c;
            if (v3_40 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_40 = 0;
            }
            String v3_42 = v3_40.slAll.getId();
            if ((v2_26 == 0) || (v2_26.intValue() != v3_42)) {
                String v3_44 = this.c;
                if (v3_44 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_44 = 0;
                }
                String v3_46 = v3_44.slAllTime.getId();
                if ((v2_26 == 0) || (v2_26.intValue() != v3_46)) {
                    String v3_0 = this.c;
                    if (v3_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_0 = 0;
                    }
                    String v3_2 = v3_0.sl918Time.getId();
                    if ((v2_26 == 0) || (v2_26.intValue() != v3_2)) {
                        String v3_5 = this.c;
                        if (v3_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_5 = 0;
                        }
                        String v3_7 = v3_5.sl921Time.getId();
                        if ((v2_26 == 0) || (v2_26.intValue() != v3_7)) {
                            String v3_9 = this.c;
                            if (v3_9 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_9 = 0;
                            }
                            String v3_11 = v3_9.clCommentPaste.getId();
                            String v7_2 = "";
                            if ((v2_26 == 0) || (v2_26.intValue() != v3_11)) {
                                String v3_16 = this.c;
                                if (v3_16 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_16 = 0;
                                }
                                String v3_18 = v3_16.clCommentClear.getId();
                                if ((v2_26 == 0) || (v2_26.intValue() != v3_18)) {
                                    String v3_19 = this.c;
                                    if (v3_19 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_19 = 0;
                                    }
                                    String v3_21 = v3_19.tvStart.getId();
                                    if ((v2_26 == 0) || (v2_26.intValue() != v3_21)) {
                                        String v3_39 = this.c;
                                        if (v3_39 != null) {
                                            v1_0 = v3_39;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        String v1_30 = v1_0.tvLabel.getId();
                                        if ((v2_26 != 0) && (v2_26.intValue() == v1_30)) {
                                            this.X();
                                        }
                                        return;
                                    } else {
                                        int v2_20 = this.c;
                                        if (v2_20 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v2_20 = 0;
                                        }
                                        int v2_24 = v2_20.etCommentContent.getText().toString();
                                        String v3_22 = this.c;
                                        if (v3_22 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_22 = 0;
                                        }
                                        String v3_29;
                                        if (!v3_22.allRadio.isChecked()) {
                                            String v3_26;
                                            String v3_25 = this.b;
                                            if (v3_25 == null) {
                                                v3_26 = 0;
                                            } else {
                                                v3_26 = Integer.valueOf(v3_25.size());
                                            }
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_26);
                                            if (v3_26.intValue() <= 0) {
                                                v3_29 = "";
                                            } else {
                                                boolean v8_3 = this.b;
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v8_3);
                                                v3_29 = kotlin.collections.CollectionsKt.joinToString$default(v8_3, ",", 0, 0, 0, 0, 0, 62, 0);
                                            }
                                        }
                                        this.a.setLabels(v3_29);
                                        String v3_30 = this.a;
                                        boolean v8_5 = this.c;
                                        if (!v8_5) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v8_5 = 0;
                                        }
                                        v3_30.setSendMsgType(v8_5.sbComment.isChecked());
                                        String v3_31 = this.a;
                                        boolean v8_8 = this.c;
                                        if (!v8_8) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v8_8 = 0;
                                        }
                                        v3_31.setVideoType(v8_8.sbWxInteractionVideo.isChecked());
                                        String v3_32 = this.a;
                                        boolean v8_11 = this.c;
                                        if (!v8_11) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v8_11 = 0;
                                        }
                                        v3_32.setFriendCircleType(v8_11.sbWxInteractionFriends.isChecked());
                                        if ((this.a.getSendMsgType() != 1) || (android.text.TextUtils.isEmpty(v2_24))) {
                                            this.a.setSendMsg("");
                                        } else {
                                            this.a.setSendMsg(v2_24);
                                        }
                                        int v2_29 = this.c;
                                        if (v2_29 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v2_29 = 0;
                                        }
                                        if (!v2_29.allTimeRadio.isChecked()) {
                                            int v2_33 = this.c;
                                            if (v2_33 != 0) {
                                                v1_0 = v2_33;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            if (!v1_0.all918Radio.isChecked()) {
                                                this.a.setStartTime(2);
                                            } else {
                                                this.a.setStartTime(1);
                                            }
                                        } else {
                                            this.a.setStartTime(0);
                                        }
                                        if ((this.a.getSendMsgType() != 1) || (!android.text.TextUtils.isEmpty(this.a.getSendMsg()))) {
                                            if ((this.a.getSendMsgType() != 0) || ((this.a.getVideoType() != 0) || (this.a.getFriendCircleType() != 0))) {
                                                String v1_26 = com.yunke.util.GsonUtils.a.d(this.a);
                                                int v2_37 = new StringBuilder();
                                                v2_37.append("json==");
                                                v2_37.append(v1_26);
                                                com.yunke.util.j.a("AI微信成长保存配置json", v2_37.toString());
                                                com.yunke.common.utils.b0.s("key_ai_wechat_growth_setting", v1_26);
                                                this.finish();
                                                return;
                                            } else {
                                                com.yunke.helper.util.f.a("请选择一个任务");
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.util.f.a("请输入发送内容");
                                            return;
                                        }
                                    }
                                } else {
                                    int v2_19 = this.c;
                                    if (v2_19 != 0) {
                                        v1_0 = v2_19;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v1_0.etCommentContent.setText("");
                                    return;
                                }
                            } else {
                                int v2_11 = this.c;
                                if (v2_11 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_11 = 0;
                                }
                                int v2_14 = v2_11.etCommentContent.getText().toString();
                                String v3_12 = com.blankj.utilcode.util.v.e();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "clipText");
                                if (v3_12.length() > 0) {
                                    if (v2_14.length() > 0) {
                                        v7_2 = "\n";
                                    }
                                    StringBuilder v5_5 = new StringBuilder();
                                    v5_5.append(v2_14);
                                    v5_5.append(v7_2);
                                    v5_5.append(v3_12);
                                    int v2_15 = v5_5.toString();
                                    String v3_13 = this.c;
                                    if (v3_13 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_13 = 0;
                                    }
                                    v3_13.etCommentContent.setText(v2_15);
                                    int v2_16 = this.c;
                                    if (v2_16 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_16 = 0;
                                    }
                                    int v2_17 = v2_16.etCommentContent;
                                    String v3_15 = this.c;
                                    if (v3_15 != null) {
                                        v1_0 = v3_15;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v2_17.setSelection(v1_0.etCommentContent.getText().length());
                                }
                                return;
                            }
                        } else {
                            int v2_6 = this.c;
                            if (v2_6 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_6 = 0;
                            }
                            v2_6.all918Radio.setChecked(0);
                            int v2_8 = this.c;
                            if (v2_8 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_8 = 0;
                            }
                            v2_8.allTimeRadio.setChecked(0);
                            int v2_10 = this.c;
                            if (v2_10 != 0) {
                                v1_0 = v2_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1_0.all921Radio.setChecked(1);
                            return;
                        }
                    } else {
                        int v2_1 = this.c;
                        if (v2_1 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_1 = 0;
                        }
                        v2_1.allTimeRadio.setChecked(0);
                        int v2_3 = this.c;
                        if (v2_3 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_3 = 0;
                        }
                        v2_3.all921Radio.setChecked(0);
                        int v2_5 = this.c;
                        if (v2_5 != 0) {
                            v1_0 = v2_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v1_0.all918Radio.setChecked(1);
                        return;
                    }
                } else {
                    int v2_49 = this.c;
                    if (v2_49 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_49 = 0;
                    }
                    v2_49.all918Radio.setChecked(0);
                    int v2_51 = this.c;
                    if (v2_51 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_51 = 0;
                    }
                    v2_51.all921Radio.setChecked(0);
                    int v2_0 = this.c;
                    if (v2_0 != 0) {
                        v1_0 = v2_0;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v1_0.allTimeRadio.setChecked(1);
                    return;
                }
            } else {
                int v2_42 = this.c;
                if (v2_42 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_42 = 0;
                }
                v2_42.allRadio.setChecked(1);
                int v2_44 = this.c;
                if (v2_44 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_44 = 0;
                }
                v2_44.labelRadio.setChecked(0);
                int v2_46 = this.c;
                if (v2_46 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_46 = 0;
                }
                v2_46.glLable.setVisibility(8);
                int v2_48 = this.c;
                if (v2_48 != 0) {
                    v1_0 = v2_48;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_0.tvLabel.setVisibility(8);
                return;
            }
        } else {
            int v2_18 = this.c;
            if (v2_18 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_18 = 0;
            }
            v2_18.labelRadio.setChecked(1);
            int v2_25 = this.c;
            if (v2_25 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_25 = 0;
            }
            v2_25.allRadio.setChecked(0);
            int v2_30 = this.c;
            if (v2_30 != 0) {
                v1_0 = v2_30;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.tvLabel.setVisibility(0);
            return;
        }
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiWechatGrowthBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…atGrowthSettingActivity))");
        this.c = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
