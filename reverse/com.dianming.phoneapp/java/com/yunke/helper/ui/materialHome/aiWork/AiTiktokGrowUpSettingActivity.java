package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokGrowUpSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.repository.model.TiktokGrowUpTaskModel a;
    private java.util.ArrayList b;
    private com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpSettingBinding c;
    private final kotlin.Lazy d;
    private final String e;

    static AiTiktokGrowUpSettingActivity()
    {
        return;
    }

    public AiTiktokGrowUpSettingActivity()
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity v0_1 = ;
v0_1.a = new com.yunke.repository.model.TiktokGrowUpTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        v0_1.d = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.e = "tiktok";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.X(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.Y(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.U(p0, p1, p2);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.V(p0, p1, p2);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.W(p0, p1);
        return;
    }

    public static final synthetic void O(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0)
    {
        p0.R();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpSettingBinding P(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0)
    {
        return p0.c;
    }

    public static final synthetic boolean Q(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, String p1, String p2)
    {
        return p0.Z(p1, p2);
    }

    private final void R()
    {
        android.content.pm.ShortcutManager v0_2 = ((android.content.pm.ShortcutManager) this.getSystemService(android.content.pm.ShortcutManager));
        if ((v0_2 != null) && (v0_2.isRequestPinShortcutSupported() == 1)) {
            android.content.pm.ShortcutInfo v1_1 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("myapp://tiktoktokergrow")).setClass(this, com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "Intent(Intent.ACTION_VIE…owUpActivity::class.java)");
            android.content.pm.ShortcutInfo v1_3 = new android.content.pm.ShortcutInfo$Builder(this, "dycz").setShortLabel("抖音成长").setLongLabel("抖音成长").setIcon(android.graphics.drawable.Icon.createWithResource(this, 2131233240)).setIntent(v1_1).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "Builder(this, \"dycz\")\n  …                 .build()");
            v0_2.requestPinShortcut(v1_3, android.app.PendingIntent.getBroadcast(this, 0, v0_2.createShortcutResultIntent(v1_3), 67108864).getIntentSender());
        }
        return;
    }

    private final void S()
    {
        this.T().g(this.e);
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel T()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel) this.d.getValue());
    }

    private static final void U(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = p0.c;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v1_1;
        if (!p2) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        v0_1.clDyDirectSeedingClickLike.setVisibility(v1_1);
        return;
    }

    private static final void V(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = p0.c;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v1_1;
        if (!p2) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        v0_1.clAllCommentContent.setVisibility(v1_1);
        return;
    }

    private static final void W(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new com.lxj.xpopup.XPopup$Builder(p2).r(new com.yunke.helper.dialog.TiktokKjDialog(p2).a0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$initView$4$1(p2))).P();
        return;
    }

    private static final void X(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            int v3_4 = p2.c;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpSettingBinding v4_1 = 0;
            if (v3_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_4 = 0;
            }
            v3_4.allLoCommentTypeRadio.setChecked(0);
            int v3_1 = p2.c;
            if (v3_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.allAiCommentTypeRadio.setChecked(1);
            androidx.constraintlayout.widget.ConstraintLayout v2_1 = p2.c;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.clCommentContent.setVisibility(8);
        }
        return;
    }

    private static final void Y(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            android.widget.RadioButton v3_3 = p2.c;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpSettingBinding v4_1 = 0;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            v3_3.allLoCommentTypeRadio.setChecked(1);
            android.widget.RadioButton v3_1 = p2.c;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.allAiCommentTypeRadio.setChecked(0);
            androidx.constraintlayout.widget.ConstraintLayout v2_1 = p2.c;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.clCommentContent.setVisibility(0);
        }
        return;
    }

    private final boolean Z(String p4, String p5)
    {
        if ((android.text.TextUtils.isEmpty(p5)) || ((android.text.TextUtils.isEmpty(p4)) || (!kotlin.text.StringsKt.contains$default(p5, p4, 0, 2, 0)))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void a0(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    protected void initView()
    {
        android.widget.RadioButton v0_0 = this.c;
        com.yunke.helper.ui.materialHome.aiWork.z v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.sbDirectSeedingBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.v(this));
        android.widget.RadioButton v0_1 = this.c;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.sbDyOpenCommentBtn.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.w(this));
        android.widget.RadioButton v0_9 = this.c;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$initView$3(this));
        android.widget.RadioButton v0_11 = this.c;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvAddKj.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.x(this));
        this.b = new java.util.ArrayList();
        android.widget.RadioButton v0_15 = this.c;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        android.widget.RadioButton v0_16 = v0_15.allAiCommentTypeRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "binding.allAiCommentTypeRadio");
        this.a0(2131232853, v0_16);
        android.widget.RadioButton v0_17 = this.c;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        android.widget.RadioButton v0_18 = v0_17.allLoCommentTypeRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "binding.allLoCommentTypeRadio");
        this.a0(2131232853, v0_18);
        android.widget.RadioButton v0_19 = this.c;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.allLoCommentTypeRadio.setChecked(1);
        this.S();
        android.widget.RadioButton v0_22 = this.c;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.tvStart.setOnClickListener(this);
        android.widget.RadioButton v0_24 = this.c;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.clCommentClear.setOnClickListener(this);
        android.widget.RadioButton v0_26 = this.c;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.clCommentPaste.setOnClickListener(this);
        android.widget.RadioButton v0_28 = this.c;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.slAiCommentType.setOnClickListener(this);
        android.widget.RadioButton v0_30 = this.c;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.slLoCommentType.setOnClickListener(this);
        this.T().n().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$initView$5(this)));
        this.T().h().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity$initView$6(this)));
        android.widget.RadioButton v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.allAiCommentTypeRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.y(this));
        android.widget.RadioButton v0_6 = this.c;
        if (v0_6 != null) {
            v1_0 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.allLoCommentTypeRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.z(this));
        return;
    }

    public void onClick(android.view.View p15)
    {
        com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_11;
        com.yunke.repository.model.TiktokGrowUpTaskModel v0_0 = 0;
        if (p15 == null) {
            v15_11 = 0;
        } else {
            v15_11 = Integer.valueOf(p15.getId());
        }
        int v1_0 = this.c;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_8 = v1_0.slAiCommentType.getId();
        int v4_3 = 1;
        if ((v15_11 == null) || (v15_11.intValue() != v1_8)) {
            int v1_44 = this.c;
            if (v1_44 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_44 = 0;
            }
            int v1_46 = v1_44.slLoCommentType.getId();
            if ((v15_11 == null) || (v15_11.intValue() != v1_46)) {
                int v1_47 = this.c;
                if (v1_47 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_47 = 0;
                }
                int v1_49 = v1_47.clCommentPaste.getId();
                boolean v3_0 = "";
                if ((v15_11 == null) || (v15_11.intValue() != v1_49)) {
                    int v1_5 = this.c;
                    if (v1_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_5 = 0;
                    }
                    int v1_7 = v1_5.clCommentClear.getId();
                    if ((v15_11 == null) || (v15_11.intValue() != v1_7)) {
                        int v1_9 = this.c;
                        if (v1_9 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_9 = 0;
                        }
                        int v1_11 = v1_9.tvStart.getId();
                        if ((v15_11 != null) && (v15_11.intValue() == v1_11)) {
                            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_7 = this.c;
                            if (v15_7 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v15_7 = 0;
                            }
                            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_10 = v15_7.etCommentContent.getText().toString();
                            java.util.ArrayList v5_2 = new java.util.ArrayList();
                            int v1_12 = this.c;
                            if (v1_12 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_12 = 0;
                            }
                            if (v1_12.sbDyClickLikeBtn.isChecked()) {
                                v5_2.add("1");
                            }
                            int v1_16 = this.c;
                            if (v1_16 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_16 = 0;
                            }
                            if (v1_16.sbDyCollectVideoBtn.isChecked()) {
                                v5_2.add("2");
                            }
                            v5_2.add("3");
                            int v1_21 = this.c;
                            if (v1_21 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_21 = 0;
                            }
                            if (v1_21.sbDyLocalityBtn.isChecked()) {
                                v5_2.add("4");
                            }
                            int v1_25 = this.c;
                            if (v1_25 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_25 = 0;
                            }
                            if (v1_25.sbDirectSeedingBtn.isChecked()) {
                                v5_2.add("5");
                            }
                            int v1_29 = this.c;
                            if (v1_29 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_29 = 0;
                            }
                            if (v1_29.sbDirectSeedingClickLikeBtn.isChecked()) {
                                v5_2.add("6");
                            }
                            int v1_33 = this.a;
                            String v6_0 = this.c;
                            if (v6_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v6_0 = 0;
                            }
                            v1_33.setIndustry(v6_0.etIndustry.getText().toString());
                            int v1_34 = this.a;
                            String v6_4 = this.c;
                            if (v6_4 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v6_4 = 0;
                            }
                            String v6_7;
                            if (!v6_4.allAiCommentTypeRadio.isChecked()) {
                                v6_7 = 2;
                            } else {
                                v6_7 = 1;
                            }
                            v1_34.setReplyType(v6_7);
                            int v1_35 = this.c;
                            if (v1_35 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_35 = 0;
                            }
                            if (!v1_35.sbDyOpenCommentBtn.isChecked()) {
                                this.a.setReply("");
                            } else {
                                int v1_38 = this.a;
                                if (v1_38.getReplyType() != 1) {
                                    v3_0 = v15_10;
                                }
                                v1_38.setReply(v3_0);
                            }
                            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_15 = this.c;
                            if (v15_15 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v15_15 = 0;
                            }
                            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_19 = v15_15.etLookTime1.getText().toString();
                            int v1_39 = this.c;
                            if (v1_39 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_39 = 0;
                            }
                            int v1_42 = v1_39.etLookTime2.getText().toString();
                            boolean v3_2 = this.a;
                            if (!android.text.TextUtils.isEmpty(v15_19)) {
                                v4_3 = Integer.parseInt(v15_19);
                            }
                            int v1_43;
                            v3_2.setFrequencyLeft(v4_3);
                            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_20 = this.a;
                            if (!android.text.TextUtils.isEmpty(v1_42)) {
                                v1_43 = Integer.parseInt(v1_42);
                            } else {
                                v1_43 = 2;
                            }
                            v15_20.setFrequencyRight(v1_43);
                            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_21 = this.c;
                            if (v15_21 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v15_21 = 0;
                            }
                            if ((!v15_21.sbDyOpenCommentBtn.isChecked()) || ((this.a.getReplyType() != 2) || (!android.text.TextUtils.isEmpty(this.a.getReply())))) {
                                if (!v5_2.isEmpty()) {
                                    com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_31 = this.c;
                                    if (v15_31 != null) {
                                        v0_0 = v15_31;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    if (v0_0.sbDyOpenCommentBtn.isChecked()) {
                                        v5_2.add("7");
                                    }
                                    this.a.setInteraction(kotlin.collections.CollectionsKt.joinToString$default(v5_2, ", ", 0, 0, 0, 0, 0, 62, 0));
                                    this.a.setPlatform(this.e);
                                    this.T().p(this.a);
                                } else {
                                    com.yunke.helper.util.f.a("请选择一个任务");
                                    return;
                                }
                            } else {
                                com.yunke.helper.util.f.a("请输入回复的指定内容");
                                return;
                            }
                        }
                        return;
                    } else {
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_4 = this.c;
                        if (v15_4 != null) {
                            v0_0 = v15_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v0_0.etCommentContent.setText("");
                        return;
                    }
                } else {
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_49 = this.c;
                    if (v15_49 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v15_49 = 0;
                    }
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_52 = v15_49.etCommentContent.getText().toString();
                    int v1_50 = com.blankj.utilcode.util.v.e();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_50, "clipText");
                    if (v1_50.length() > 0) {
                        if (v15_52.length() > 0) {
                            v3_0 = "\n";
                        }
                        int v4_2 = new StringBuilder();
                        v4_2.append(v15_52);
                        v4_2.append(v3_0);
                        v4_2.append(v1_50);
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_1 = v4_2.toString();
                        int v1_1 = this.c;
                        if (v1_1 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_1 = 0;
                        }
                        v1_1.etCommentContent.setText(v15_1);
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_2 = this.c;
                        if (v15_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v15_2 = 0;
                        }
                        com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_3 = v15_2.etCommentContent;
                        int v1_4 = this.c;
                        if (v1_4 != 0) {
                            v0_0 = v1_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v15_3.setSelection(v0_0.etCommentContent.getText().length());
                    }
                    return;
                }
            } else {
                com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_43 = this.c;
                if (v15_43 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v15_43 = 0;
                }
                v15_43.allLoCommentTypeRadio.setChecked(1);
                com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_45 = this.c;
                if (v15_45 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v15_45 = 0;
                }
                v15_45.allAiCommentTypeRadio.setChecked(0);
                com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_47 = this.c;
                if (v15_47 != null) {
                    v0_0 = v15_47;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.clCommentContent.setVisibility(0);
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_12 = this.c;
            if (v15_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v15_12 = 0;
            }
            v15_12.allLoCommentTypeRadio.setChecked(0);
            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_17 = this.c;
            if (v15_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v15_17 = 0;
            }
            v15_17.allAiCommentTypeRadio.setChecked(1);
            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v15_36 = this.c;
            if (v15_36 != null) {
                v0_0 = v15_36;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.clCommentContent.setVisibility(8);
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…okGrowUpSettingActivity))");
        this.c = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
