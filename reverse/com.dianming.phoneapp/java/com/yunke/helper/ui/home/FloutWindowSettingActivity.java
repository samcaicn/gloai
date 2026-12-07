package com.yunke.helper.ui.home;
public final class FloutWindowSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int l = 8;
    private int a;
    private com.yunke.helper.ui.databinding.ActivityFloutWindowSettingBinding b;
    private Boolean c;
    private Boolean d;
    private Boolean e;
    private Boolean f;
    private Boolean g;
    private Boolean h;
    private Boolean i;
    private Boolean j;
    private android.widget.CompoundButton$OnCheckedChangeListener k;

    static FloutWindowSettingActivity()
    {
        return;
    }

    public FloutWindowSettingActivity()
    {
        this.k = new com.yunke.helper.ui.home.a(this);
        return;
    }

    public static synthetic void J(android.widget.RadioGroup p0, int p1)
    {
        com.yunke.helper.ui.home.FloutWindowSettingActivity.T(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.home.FloutWindowSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.home.FloutWindowSettingActivity.V(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.home.FloutWindowSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.FloutWindowSettingActivity.U(p0, p1);
        return;
    }

    public static synthetic void M(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.helper.ui.home.FloutWindowSettingActivity.S(p0, p1);
        return;
    }

    public static synthetic void N(android.widget.RadioGroup p0, int p1)
    {
        com.yunke.helper.ui.home.FloutWindowSettingActivity.R(p0, p1);
        return;
    }

    public static final synthetic void O(com.yunke.helper.ui.home.FloutWindowSettingActivity p0, int p1)
    {
        p0.a = p1;
        return;
    }

    private final void P()
    {
        boolean v0_45 = com.yunke.common.utils.b0.b("fl_main_window", 1);
        String v2_19 = this.b;
        androidx.constraintlayout.widget.Group v3 = 0;
        if (v2_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_19 = 0;
        }
        String v7_0;
        if (!v0_45) {
            v7_0 = 8;
        } else {
            v7_0 = 0;
        }
        v2_19.clFunction.setVisibility(v7_0);
        String v2_11 = this.b;
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        v2_11.switchMain.setChecked(v0_45);
        this.c = Boolean.valueOf(com.yunke.common.utils.b0.b("toggle_auto_add_friend", 0));
        boolean v0_44 = this.b;
        if (!v0_44) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        boolean v0_46 = v0_44.switchAutoAddFriend;
        String v2_17 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_17, "null cannot be cast to non-null type kotlin.Boolean");
        v0_46.setChecked(v2_17.booleanValue());
        this.d = Boolean.valueOf(com.yunke.common.utils.b0.b("toggle_sns", 1));
        boolean v0_50 = this.b;
        if (!v0_50) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        boolean v0_51 = v0_50.switchWechat;
        String v2_20 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_20, "null cannot be cast to non-null type kotlin.Boolean");
        v0_51.setChecked(v2_20.booleanValue());
        this.e = Boolean.valueOf(com.yunke.common.utils.b0.b("toggle_auto_verify", 1));
        boolean v0_55 = this.b;
        if (!v0_55) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_55 = 0;
        }
        boolean v0_56 = v0_55.switchVerification;
        String v2_22 = this.e;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_22, "null cannot be cast to non-null type kotlin.Boolean");
        v0_56.setChecked(v2_22.booleanValue());
        this.f = Boolean.valueOf(com.yunke.common.utils.b0.b("toggle_group_add_friend", 1));
        boolean v0_60 = this.b;
        if (!v0_60) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_60 = 0;
        }
        boolean v0_61 = v0_60.switchGroupAdd;
        String v2_24 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_24, "null cannot be cast to non-null type kotlin.Boolean");
        v0_61.setChecked(v2_24.booleanValue());
        boolean v0_62 = this.b;
        if (!v0_62) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_62 = 0;
        }
        boolean v0_63 = v0_62.switchQuick;
        String v2_26 = this.i;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_26, "null cannot be cast to non-null type kotlin.Boolean");
        v0_63.setChecked(v2_26.booleanValue());
        this.j = Boolean.valueOf(com.yunke.common.utils.b0.b("toggle_words_art_library", 1));
        boolean v0_3 = this.b;
        if (!v0_3) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        boolean v0_4 = v0_3.switchWordsArtLibrary;
        String v2_1 = this.j;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type kotlin.Boolean");
        v0_4.setChecked(v2_1.booleanValue());
        boolean v0_6 = com.yunke.common.utils.b0.b("key_sns_forwarding", 1);
        String v2_3 = this.b;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        v2_3.switchSns.setChecked(v0_6);
        String v2_5 = this.b;
        if (v2_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_5 = 0;
        }
        boolean v0_7;
        if (!v0_6) {
            v0_7 = 8;
        } else {
            v0_7 = 0;
        }
        v2_5.rgSns.setVisibility(v0_7);
        boolean v0_8 = this.b;
        if (!v0_8) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        boolean v0_9 = v0_8.switchContactInfo;
        String v2_7 = this.g;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_7, "null cannot be cast to non-null type kotlin.Boolean");
        v0_9.setChecked(v2_7.booleanValue());
        boolean v0_10 = this.b;
        if (!v0_10) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        boolean v0_11 = v0_10.switchContactLabel;
        String v2_9 = this.h;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_9, "null cannot be cast to non-null type kotlin.Boolean");
        v0_11.setChecked(v2_9.booleanValue());
        if (com.yunke.login.l0.A().x()) {
            boolean v0_14 = this.b;
            if (!v0_14) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.weworkGroup.setVisibility(0);
            boolean v0_16 = this.b;
            if (!v0_16) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            v0_16.gContactInfo.setVisibility(0);
            boolean v0_18 = this.b;
            if (!v0_18) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_18 = 0;
            }
            v0_18.groupAddTime.setVisibility(0);
            boolean v0_21 = com.yunke.common.utils.b0.b("key_task_add_friend_interval_setting", 1);
            String v1_1 = this.b;
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            v1_1.switchAddTime.setChecked(v0_21);
        } else {
            boolean v0_22 = this.b;
            if (!v0_22) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_22 = 0;
            }
            v0_22.gContactInfo.setVisibility(8);
            boolean v0_24 = this.b;
            if (!v0_24) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_24 = 0;
            }
            v0_24.weworkGroup.setVisibility(8);
            boolean v0_26 = this.b;
            if (!v0_26) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_26 = 0;
            }
            v0_26.groupAddTime.setVisibility(8);
        }
        boolean v0_28 = this.b;
        if (!v0_28) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        String v1_5;
        if (!com.yunke.common.utils.b0.b("key_sns_forwarding_setting", 0)) {
            v1_5 = 2131364314;
        } else {
            v1_5 = 2131364315;
        }
        v0_28.rgSns.check(v1_5);
        boolean v0_30 = this.b;
        if (!v0_30) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.seekBar.setProgress(((float) com.yunke.helper.w0.c()));
        boolean v0_32 = this.b;
        if (!v0_32) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.seekBar.setOnSeekChangeListener(new com.yunke.helper.ui.home.FloutWindowSettingActivity$initData$1(this));
        boolean v0_35 = com.yunke.login.m1.a();
        if ((!v0_35) || ((android.text.TextUtils.isEmpty(v0_35.getCompanyCode())) || ((!android.text.TextUtils.equals(v0_35.getCompanyCode(), "z2xogs")) && ((!android.text.TextUtils.equals(v0_35.getCompanyCode(), "s94fh2")) && ((!android.text.TextUtils.equals(v0_35.getCompanyCode(), "Yunkecn")) && ((!android.text.TextUtils.equals(v0_35.getCompanyCode(), "eym3mb")) && (!android.text.TextUtils.equals(v0_35.getCompanyCode(), "n25e94")))))))) {
            boolean v0_39 = this.b;
            if (v0_39) {
                v3 = v0_39;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.groupAutoAddFriend.setVisibility(8);
            return;
        } else {
            boolean v0_42 = this.b;
            if (v0_42) {
                v3 = v0_42;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.groupAutoAddFriend.setVisibility(0);
            return;
        }
    }

    private final void Q()
    {
        android.widget.ImageView v0_0 = this.b;
        com.yunke.helper.ui.home.e v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.switchAutoAddFriend.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.switchMain.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.switchWechat.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.switchVerification.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_9 = this.b;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.switchGroupAdd.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_11 = this.b;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.switchSns.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_13 = this.b;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.switchQuick.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_15 = this.b;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.switchWordsArtLibrary.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_17 = this.b;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.switchContactInfo.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_20 = this.b;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.switchContactLabel.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_22 = this.b;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.switchWwLabel.setOnCheckedChangeListener(this.k);
        android.widget.ImageView v0_24 = this.b;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.rgWidowLocation.setOnCheckedChangeListener(new com.yunke.helper.ui.home.b());
        android.widget.ImageView v0_26 = this.b;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.switchAddTime.setOnCheckedChangeListener(new com.yunke.helper.ui.home.c());
        android.widget.ImageView v0_28 = this.b;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.rgSns.setOnCheckedChangeListener(new com.yunke.helper.ui.home.d());
        android.widget.ImageView v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivRadical.setOnClickListener(new com.yunke.helper.ui.home.e(this));
        return;
    }

    private static final void R(android.widget.RadioGroup p0, int p1)
    {
        return;
    }

    private static final void S(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.common.utils.b0.p("key_task_add_friend_interval_setting", p1);
        return;
    }

    private static final void T(android.widget.RadioGroup p0, int p1)
    {
        int v0_1;
        if (p1 != 2131364315) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        com.yunke.common.utils.b0.p("key_sns_forwarding_setting", v0_1);
        return;
    }

    private static final void U(com.yunke.helper.ui.home.FloutWindowSettingActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.NumberListingDialog.m(p1, 2131232281, "激进模式").show(p1.getSupportFragmentManager(), "");
        return;
    }

    private static final void V(com.yunke.helper.ui.home.FloutWindowSettingActivity p5, android.widget.CompoundButton p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        com.kyleduo.switchbutton.SwitchButton v6_18 = p6.getId();
        int v0_12 = p5.b;
        com.yunke.helper.ui.databinding.ActivityFloutWindowSettingBinding v1 = 0;
        if (v0_12 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        if (v6_18 != v0_12.switchAutoAddFriend.getId()) {
            int v0_3 = p5.b;
            if (v0_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            int v3 = 8;
            if (v6_18 != v0_3.switchMain.getId()) {
                int v0_6 = p5.b;
                if (v0_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_6 = 0;
                }
                if (v6_18 != v0_6.switchWechat.getId()) {
                    int v0_9 = p5.b;
                    if (v0_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_9 = 0;
                    }
                    if (v6_18 != v0_9.switchVerification.getId()) {
                        int v0_13 = p5.b;
                        if (v0_13 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_13 = 0;
                        }
                        if (v6_18 != v0_13.switchGroupAdd.getId()) {
                            int v0_16 = p5.b;
                            if (v0_16 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v0_16 = 0;
                            }
                            if (v6_18 != v0_16.switchQuick.getId()) {
                                int v0_19 = p5.b;
                                if (v0_19 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v0_19 = 0;
                                }
                                if (v6_18 != v0_19.switchWordsArtLibrary.getId()) {
                                    int v0_22 = p5.b;
                                    if (v0_22 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v0_22 = 0;
                                    }
                                    if (v6_18 != v0_22.switchSns.getId()) {
                                        int v0_25 = p5.b;
                                        if (v0_25 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v0_25 = 0;
                                        }
                                        if (v6_18 != v0_25.switchContactInfo.getId()) {
                                            int v0_28 = p5.b;
                                            if (v0_28 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v0_28 = 0;
                                            }
                                            if (v6_18 != v0_28.switchContactLabel.getId()) {
                                                com.kyleduo.switchbutton.SwitchButton v6_19 = p5.b;
                                                if (v6_19 != null) {
                                                    v1 = v6_19;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                v1.switchWwLabel.getId();
                                            } else {
                                                p5.h = Boolean.valueOf(p7);
                                            }
                                        } else {
                                            p5.g = Boolean.valueOf(p7);
                                        }
                                    } else {
                                        com.kyleduo.switchbutton.SwitchButton v6_1 = p5.b;
                                        if (v6_1 != null) {
                                            v1 = v6_1;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        if (p7) {
                                            v3 = 0;
                                        }
                                        v1.rgSns.setVisibility(v3);
                                        com.yunke.common.utils.b0.p("key_sns_forwarding", p7);
                                    }
                                } else {
                                    p5.j = Boolean.valueOf(p7);
                                    com.yunke.common.utils.b0.p("toggle_words_art_library", p7);
                                }
                            } else {
                                p5.i = Boolean.valueOf(p7);
                            }
                        } else {
                            p5.f = Boolean.valueOf(p7);
                            com.yunke.common.utils.b0.p("toggle_group_add_friend", p7);
                        }
                    } else {
                        p5.e = Boolean.valueOf(p7);
                        com.yunke.common.utils.b0.p("toggle_auto_verify", p7);
                    }
                } else {
                    p5.d = Boolean.valueOf(p7);
                    com.yunke.common.utils.b0.p("toggle_sns", p7);
                }
            } else {
                com.kyleduo.switchbutton.SwitchButton v6_13 = p5.b;
                if (v6_13 != null) {
                    v1 = v6_13;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (p7) {
                    v3 = 0;
                }
                v1.clFunction.setVisibility(v3);
                com.yunke.common.utils.b0.p("fl_main_window", p7);
            }
        } else {
            p5.c = Boolean.valueOf(p7);
            com.yunke.common.utils.b0.p("toggle_auto_add_friend", p7);
        }
        p5.W();
        return;
    }

    private final void W()
    {
        int v1_0 = Boolean.TRUE;
        com.yunke.helper.ui.databinding.ActivityFloutWindowSettingBinding v2 = 0;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.f, v1_0)) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.g, v1_0))) {
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.b;
            if (v0_1 != null) {
                v2 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.clRb.setVisibility(8);
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.b;
            if (v0_3 != null) {
                v2 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.clRb.setVisibility(0);
            return;
        }
    }

    protected void initView()
    {
        this.P();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titlebar.a(this, "悬浮窗管理");
        this.Q();
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if ((com.yunke.login.l0.A().x()) || (!com.yunke.common.utils.b0.n())) {
            int v1_4 = 8;
        } else {
            v1_4 = 0;
        }
        v1_0.clAdd.setVisibility(v1_4);
        return;
    }

    protected void onPause()
    {
        super.onPause();
        int v0 = this.a;
        if (v0 > 0) {
            com.yunke.helper.w0.f(v0);
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityFloutWindowSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…utWindowSettingActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
