package com.yunke.helper.ui.materialHome.aiWork;
public final class AiCustomerProfileSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAiCustomerProfileSettingBinding a;
    private java.util.ArrayList b;
    private com.zhy.view.flowlayout.b c;

    static AiCustomerProfileSettingActivity()
    {
        return;
    }

    public AiCustomerProfileSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity.T(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity.S(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiCustomerProfileSettingBinding L(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.zhy.view.flowlayout.b M(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.ArrayList N(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p0)
    {
        return p0.b;
    }

    public static final synthetic void O(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p0)
    {
        p0.Q();
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p0, java.util.ArrayList p1)
    {
        p0.b = p1;
        return;
    }

    private final void Q()
    {
        this.c = new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity$initLabelAdapter$1(this, this.b);
        com.zhy.view.flowlayout.TagFlowLayout v0_2 = this.a;
        String v1_1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_1 = v0_2.glLable;
        String v2_0 = this.c;
        if (v2_0 != null) {
            v1_1 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
        }
        v0_1.setAdapter(v1_1);
        return;
    }

    private static final void S(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            com.zhy.view.flowlayout.TagFlowLayout v3_3 = p2.a;
            com.yunke.helper.ui.databinding.ActivityAiCustomerProfileSettingBinding v4_1 = 0;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            v3_3.labelRadio.setChecked(0);
            com.zhy.view.flowlayout.TagFlowLayout v3_1 = p2.a;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.glLable.setVisibility(8);
            android.widget.TextView v2_1 = p2.a;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.tvLabel.setVisibility(8);
        }
        return;
    }

    private static final void T(com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            android.widget.RadioButton v3_1 = p2.a;
            com.yunke.helper.ui.databinding.ActivityAiCustomerProfileSettingBinding v4_1 = 0;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.allRadio.setChecked(0);
            android.widget.TextView v2_1 = p2.a;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.tvLabel.setVisibility(0);
        }
        return;
    }

    private final void V(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    private final void W()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v0_9 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity$showSelectLabel$1().getType())));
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
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity$showSelectLabel$2(this)).show();
        return;
    }

    public final void R()
    {
        int v0_4 = com.yunke.common.utils.b0.h("key_ai_customer_profile_setting", "");
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            int v0_3 = ((com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity) new com.google.gson.Gson().fromJson(v0_4, new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity$initSp$settingEntity$1().getType()));
            if (v0_3 != 0) {
                android.widget.RadioButton v1_1 = v0_3.a();
                int v3_1 = new StringBuilder();
                v3_1.append("labels:");
                v3_1.append(v1_1);
                com.yunke.util.LogUtils.a.c(v3_1.toString());
                int v7 = 1;
                com.yunke.helper.ui.databinding.ActivityAiCustomerProfileSettingBinding v9 = 0;
                if (!android.text.TextUtils.isEmpty(v1_1)) {
                    int v2_5 = this.a;
                    if (v2_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_5 = 0;
                    }
                    v2_5.allRadio.setChecked(0);
                    int v2_7 = this.a;
                    if (v2_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_7 = 0;
                    }
                    v2_7.labelRadio.setChecked(1);
                    android.widget.RadioButton v1_3 = kotlin.text.StringsKt.split$default(v1_1, new String[] {","}), 0, 0, 6, 0);
                    if (!v1_3.isEmpty()) {
                        int v2_13 = new java.util.ArrayList();
                        this.b = v2_13;
                        v2_13.addAll(v1_3);
                    }
                    android.widget.RadioButton v1_4 = this.a;
                    if (v1_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_4 = 0;
                    }
                    v1_4.glLable.setVisibility(0);
                    this.Q();
                }
                android.widget.RadioButton v1_7 = this.a;
                if (v1_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_7 = 0;
                }
                int v2_15;
                if (v0_3.b() != 50) {
                    v2_15 = 0;
                } else {
                    v2_15 = 1;
                }
                v1_7.radioFifty.setChecked(v2_15);
                android.widget.RadioButton v1_10 = this.a;
                if (v1_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_10 = 0;
                }
                int v2_18;
                if (v0_3.b() != 100) {
                    v2_18 = 0;
                } else {
                    v2_18 = 1;
                }
                v1_10.radioOneHundred.setChecked(v2_18);
                android.widget.RadioButton v1_12 = this.a;
                if (v1_12 != null) {
                    v9 = v1_12;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (v0_3.b() != 200) {
                    v7 = 0;
                }
                v9.radioTwoHundred.setChecked(v7);
            }
        }
        return;
    }

    public final void U(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "labels");
        int v0_5 = this.b;
        if (v0_5 != 0) {
            int v0_11 = v0_5.iterator();
            while (v0_11.hasNext()) {
                String v1_4 = ((String) v0_11.next());
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("--mWeChatLabel---");
                v3_3.append(v1_4);
                com.yunke.util.LogUtils.a.c(v3_3.toString());
            }
        }
        int v0_1 = this.a;
        String v1_0 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v0_8;
        if (!v0_1.radioFifty.isChecked()) {
            int v0_4 = this.a;
            if (v0_4 != 0) {
                v1_0 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (!v1_0.radioOneHundred.isChecked()) {
                v0_8 = 200;
            } else {
                v0_8 = 100;
            }
        } else {
            v0_8 = 50;
        }
        String v1_2 = new com.yunke.helper.ui.materialHome.entity.AiCustomerProfileSettingEntity(p6, v0_8);
        int v0_9 = com.yunke.util.GsonUtils.a;
        String v2_1 = v0_9.d(v1_2);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("--entity--");
        v3_1.append(v2_1);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        com.yunke.common.utils.b0.s("key_ai_customer_profile_setting", v0_9.d(v1_2));
        return;
    }

    protected void initView()
    {
        this.b = new java.util.ArrayList();
        com.hjq.bar.TitleBar v0_15 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity$initView$3 v1_0 = 0;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.allRadio.setChecked(1);
        com.hjq.bar.TitleBar v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.radioFifty.setChecked(1);
        com.hjq.bar.TitleBar v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        com.hjq.bar.TitleBar v0_13 = v0_12.allRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "binding.allRadio");
        this.V(2131232853, v0_13);
        com.hjq.bar.TitleBar v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        com.hjq.bar.TitleBar v0_16 = v0_14.labelRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "binding.labelRadio");
        this.V(2131232853, v0_16);
        com.hjq.bar.TitleBar v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        com.hjq.bar.TitleBar v0_18 = v0_17.radioFifty;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "binding.radioFifty");
        this.V(2131232853, v0_18);
        com.hjq.bar.TitleBar v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        com.hjq.bar.TitleBar v0_20 = v0_19.radioOneHundred;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "binding.radioOneHundred");
        this.V(2131232853, v0_20);
        com.hjq.bar.TitleBar v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        com.hjq.bar.TitleBar v0_22 = v0_21.radioTwoHundred;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_22, "binding.radioTwoHundred");
        this.V(2131232853, v0_22);
        com.hjq.bar.TitleBar v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.allRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.m(this));
        com.hjq.bar.TitleBar v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.labelRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.n(this));
        com.hjq.bar.TitleBar v0_27 = this.a;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.slFifty.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_29 = this.a;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.slOneHundred.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_31 = this.a;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.slTwoHundred.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_34 = this.a;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.slAll.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.slWcLabel.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvLabel.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.slBtn.setOnClickListener(this);
        this.R();
        com.hjq.bar.TitleBar v0_8 = this.a;
        if (v0_8 != null) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileSettingActivity$initView$3(this));
        return;
    }

    public void onClick(android.view.View p12)
    {
        String v12_21;
        Integer v0_0 = 0;
        if (p12 == null) {
            v12_21 = 0;
        } else {
            v12_21 = Integer.valueOf(p12.getId());
        }
        String v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        String v1_7 = v1_2.slAll.getId();
        if ((v12_21 == null) || (v12_21.intValue() != v1_7)) {
            String v1_14 = this.a;
            if (v1_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_14 = 0;
            }
            String v1_16 = v1_14.slWcLabel.getId();
            if ((v12_21 == null) || (v12_21.intValue() != v1_16)) {
                String v1_18 = this.a;
                if (v1_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_18 = 0;
                }
                String v1_20 = v1_18.tvLabel.getId();
                if ((v12_21 == null) || (v12_21.intValue() != v1_20)) {
                    String v1_21 = this.a;
                    if (v1_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_21 = 0;
                    }
                    String v1_23 = v1_21.slFifty.getId();
                    if ((v12_21 == null) || (v12_21.intValue() != v1_23)) {
                        String v1_0 = this.a;
                        if (v1_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_0 = 0;
                        }
                        String v1_3 = v1_0.slOneHundred.getId();
                        if ((v12_21 == null) || (v12_21.intValue() != v1_3)) {
                            String v1_5 = this.a;
                            if (v1_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_5 = 0;
                            }
                            String v1_8 = v1_5.slTwoHundred.getId();
                            if ((v12_21 == null) || (v12_21.intValue() != v1_8)) {
                                String v1_9 = this.a;
                                if (v1_9 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_9 = 0;
                                }
                                String v1_11 = v1_9.slBtn.getId();
                                if ((v12_21 != null) && (v12_21.intValue() == v1_11)) {
                                    String v12_15 = this.a;
                                    if (v12_15 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v12_15 = 0;
                                    }
                                    String v1_12 = "";
                                    if (!v12_15.allRadio.isChecked()) {
                                        String v12_18 = this.b;
                                        if (v12_18 != null) {
                                            v0_0 = Integer.valueOf(v12_18.size());
                                        }
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
                                        if (v0_0.intValue() > 0) {
                                            java.util.ArrayList v2_0 = this.b;
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                                            v1_12 = kotlin.collections.CollectionsKt.joinToString$default(v2_0, ",", 0, 0, 0, 0, 0, 62, 0);
                                        }
                                    }
                                    if (!android.text.TextUtils.isEmpty(v1_12)) {
                                        this.U(v1_12);
                                        this.finish();
                                    } else {
                                        com.yunke.common.util.a.b(this, "请设置标签内容");
                                        return;
                                    }
                                }
                                return;
                            } else {
                                String v12_8 = this.a;
                                if (v12_8 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_8 = 0;
                                }
                                v12_8.radioFifty.setChecked(0);
                                String v12_10 = this.a;
                                if (v12_10 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v12_10 = 0;
                                }
                                v12_10.radioOneHundred.setChecked(0);
                                String v12_12 = this.a;
                                if (v12_12 != null) {
                                    v0_0 = v12_12;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v0_0.radioTwoHundred.setChecked(1);
                                return;
                            }
                        } else {
                            String v12_2 = this.a;
                            if (v12_2 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_2 = 0;
                            }
                            v12_2.radioFifty.setChecked(0);
                            String v12_4 = this.a;
                            if (v12_4 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v12_4 = 0;
                            }
                            v12_4.radioOneHundred.setChecked(1);
                            String v12_6 = this.a;
                            if (v12_6 != null) {
                                v0_0 = v12_6;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_0.radioTwoHundred.setChecked(0);
                            return;
                        }
                    } else {
                        String v12_29 = this.a;
                        if (v12_29 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_29 = 0;
                        }
                        v12_29.radioFifty.setChecked(1);
                        String v12_31 = this.a;
                        if (v12_31 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_31 = 0;
                        }
                        v12_31.radioOneHundred.setChecked(0);
                        String v12_33 = this.a;
                        if (v12_33 != null) {
                            v0_0 = v12_33;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v0_0.radioTwoHundred.setChecked(0);
                        return;
                    }
                } else {
                    this.W();
                    return;
                }
            } else {
                String v12_27 = this.a;
                if (v12_27 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v12_27 = 0;
                }
                String v12_28 = v12_27.labelRadio;
                String v1_17 = this.a;
                if (v1_17 != null) {
                    v0_0 = v1_17;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v12_28.setChecked((v0_0.labelRadio.isChecked() ^ 1));
                return;
            }
        } else {
            String v12_22 = this.a;
            if (v12_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_22 = 0;
            }
            String v12_25 = v12_22.allRadio;
            String v1_13 = this.a;
            if (v1_13 != null) {
                v0_0 = v1_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v12_25.setChecked((v0_0.allRadio.isChecked() ^ 1));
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiCustomerProfileSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…rProfileSettingActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
