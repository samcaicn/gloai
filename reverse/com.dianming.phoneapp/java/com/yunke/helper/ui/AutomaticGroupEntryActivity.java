package com.yunke.helper.ui;
public final class AutomaticGroupEntryActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener, android.widget.CompoundButton$OnCheckedChangeListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding a;
    private int b;
    private int c;

    static AutomaticGroupEntryActivity()
    {
        return;
    }

    public AutomaticGroupEntryActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.AutomaticGroupEntryActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.AutomaticGroupEntryActivity.P(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding K(com.yunke.helper.ui.AutomaticGroupEntryActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void L(com.yunke.helper.ui.AutomaticGroupEntryActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void M(com.yunke.helper.ui.AutomaticGroupEntryActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    private final void N(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(147)).enqueue(new com.yunke.helper.ui.AutomaticGroupEntryActivity$initCount$1(this, p4));
        return;
    }

    private static final void P(com.yunke.helper.ui.AutomaticGroupEntryActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v3 = 0;
        if (Math.abs(p6) != p5.getTotalScrollRange()) {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131099981, 0));
            v0_2.getDecorView().setSystemUiVisibility(256);
            int v5_5 = p4.a;
            if (v5_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_5 = 0;
            }
            v5_5.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131099981));
            int v5_7 = p4.a;
            if (v5_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_7 = 0;
            }
            v5_7.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_9 = p4.a;
            if (v5_9 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_9 = 0;
            }
            v5_9.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            com.yunke.view.TitlebarUI v4_1 = p4.a;
            if (v4_1 != null) {
                v3 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titleBar.setLeftIvResId(2131231967);
            return;
        } else {
            v0_2.setStatusBarColor(p4.getResources().getColor(2131100721, 0));
            v0_2.getDecorView().setSystemUiVisibility(8192);
            int v5_15 = p4.a;
            if (v5_15 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_15 = 0;
            }
            v5_15.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131099986));
            int v5_17 = p4.a;
            if (v5_17 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_17 = 0;
            }
            v5_17.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(p4, 2131100721));
            int v5_19 = p4.a;
            if (v5_19 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_19 = 0;
            }
            v5_19.titleBar.setTitleColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
            com.yunke.view.TitlebarUI v4_3 = p4.a;
            if (v4_3 != null) {
                v3 = v4_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.titleBar.setLeftIvResId(2131232109);
            return;
        }
    }

    private final void Q()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_2 = v0_0.titleBar;
        v0_2.d();
        v0_2.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        v0_2.setLeftIvResId(2131232111);
        return;
    }

    private final void R()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(147).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.AutomaticGroupEntryActivity$initType$1(this));
        }
        return;
    }

    public final void O()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.f0(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.a(this, "自动进群");
        this.Q();
        this.O();
        this.R();
        this.N(this);
        com.kyleduo.switchbutton.SwitchButton v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.btn.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvEntryChatting.setSelected(1);
        com.kyleduo.switchbutton.SwitchButton v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvEntryChatting.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvEntryFriend.setOnClickListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.switchFilter.setOnCheckedChangeListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.switchMessage.setOnCheckedChangeListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.switchRemark.setOnCheckedChangeListener(this);
        com.kyleduo.switchbutton.SwitchButton v0_18 = this.a;
        if (v0_18 != null) {
            v2 = v0_18;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.switchNotDisturb.setOnCheckedChangeListener(this);
        return;
    }

    public void onCheckedChanged(android.widget.CompoundButton p7, boolean p8)
    {
        androidx.constraintlayout.widget.Group v7_1;
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v0 = 0;
        if (p7 == null) {
            v7_1 = 0;
        } else {
            v7_1 = Integer.valueOf(p7.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.switchFilter.getId();
        int v3 = 8;
        if ((v7_1 == null) || (v7_1.intValue() != v1_2)) {
            int v1_3 = this.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_5 = v1_3.switchMessage.getId();
            if ((v7_1 == null) || (v7_1.intValue() != v1_5)) {
                int v1_6 = this.a;
                if (v1_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_6 = 0;
                }
                int v1_8 = v1_6.switchRemark.getId();
                if ((v7_1 == null) || (v7_1.intValue() != v1_8)) {
                    int v1_9 = this.a;
                    if (v1_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_9 = 0;
                    }
                    int v1_11 = v1_9.switchNotDisturb.getId();
                    if ((v7_1 != null) && (v7_1.intValue() == v1_11)) {
                        androidx.constraintlayout.widget.Group v7_10 = this.a;
                        if (v7_10 != null) {
                            v0 = v7_10;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        if (p8) {
                            v3 = 0;
                        }
                        v0.groupFold.setVisibility(v3);
                    }
                    return;
                } else {
                    androidx.constraintlayout.widget.Group v7_7 = this.a;
                    if (v7_7 != null) {
                        v0 = v7_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (p8) {
                        v3 = 0;
                    }
                    v0.etRemark.setVisibility(v3);
                    return;
                }
            } else {
                androidx.constraintlayout.widget.Group v7_5 = this.a;
                if (v7_5 != null) {
                    v0 = v7_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (p8) {
                    v3 = 0;
                }
                v0.etMessage.setVisibility(v3);
                return;
            }
        } else {
            androidx.constraintlayout.widget.Group v7_2 = this.a;
            if (v7_2 != null) {
                v0 = v7_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (p8) {
                v3 = 0;
            }
            v0.etFilter.setVisibility(v3);
            return;
        }
    }

    public void onClick(android.view.View p6)
    {
        int v1_0;
        int v0_0 = 0;
        if (p6 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p6.getId());
        }
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v2_0 = this.a;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v2_2 = v2_0.tvEntryFriend.getId();
        if ((v1_0 == 0) || (v1_0.intValue() != v2_2)) {
            com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v2_3 = this.a;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v2_5 = v2_3.tvEntryChatting.getId();
            if ((v1_0 == 0) || (v1_0.intValue() != v2_5)) {
                com.yunke.helper.r0 v6_2 = this.a;
                if (v6_2 != null) {
                    v0_0 = v6_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.yunke.helper.r0 v6_4 = v0_0.btn.getId();
                if ((v1_0 != 0) && ((v1_0.intValue() == v6_4) && (com.yunke.helper.f0.a()))) {
                    if (!com.yunke.common.utils.b0.n()) {
                        com.yunke.helper.r0 v6_7 = this.c;
                        if ((v6_7 != 1) || (this.b == 0)) {
                            if (v6_7 != 2) {
                                if ((v6_7 != null) && (this.b != 0)) {
                                    return;
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 147).show();
                                return;
                            }
                        }
                    }
                    com.yunke.helper.task.m4.D2(this);
                }
                return;
            }
        }
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        int v1_2 = v1_1.tvEntryFriend;
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v2_6 = this.a;
        if (v2_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_6 = 0;
        }
        v1_2.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p6, v2_6.tvEntryFriend));
        int v1_4 = this.a;
        if (v1_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        int v1_5 = v1_4.tvEntryChatting;
        com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding v2_9 = this.a;
        if (v2_9 != null) {
            v0_0 = v2_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_5.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p6, v0_0.tvEntryChatting));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAutomaticGroupEntryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…maticGroupEntryActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
