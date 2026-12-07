package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokGrowUpSettingNewActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding a;
    private final kotlin.Lazy b;
    private final String c;
    private Integer d;

    static AiTiktokGrowUpSettingNewActivity()
    {
        return;
    }

    public AiTiktokGrowUpSettingNewActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$special$$inlined$viewModels$default$3(0, this));
        this.c = "tiktok";
        return;
    }

    private static final void A0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.L0(p2);
        return;
    }

    private static final void B0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.N0(p2);
        return;
    }

    private static final void C0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_6 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            String v4_4;
            String v4_3 = kotlin.text.StringsKt.toIntOrNull(v4_6.etSingleItemBrowseLimitValue.getText().toString());
            if (v4_3 == null) {
                v4_4 = 10;
            } else {
                v4_4 = v4_3.intValue();
            }
            String v4_5 = kotlin.ranges.RangesKt.coerceIn(v4_4, 1, 100);
            android.widget.EditText v3_1 = p3.a;
            if (v3_1 != null) {
                v5_1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_1.etSingleItemBrowseLimitValue.setText(String.valueOf(v4_5));
        }
        return;
    }

    private static final void D0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_6 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            String v4_4;
            String v4_3 = kotlin.text.StringsKt.toIntOrNull(v4_6.etLiveFollowRate.getText().toString());
            if (v4_3 == null) {
                v4_4 = 10;
            } else {
                v4_4 = v4_3.intValue();
            }
            String v4_5 = kotlin.ranges.RangesKt.coerceIn(v4_4, 0, 100);
            android.widget.EditText v3_1 = p3.a;
            if (v3_1 != null) {
                v5_1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_1.etLiveFollowRate.setText(String.valueOf(v4_5));
        }
        return;
    }

    private static final void E0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_8 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_8 = 0;
            }
            String v4_6;
            String v4_5 = p3.k0(kotlin.text.StringsKt.trim(v4_8.etLiveBrowseDurationMin.getText().toString()).toString());
            if (v4_5 == null) {
                v4_6 = 10;
            } else {
                v4_6 = v4_5.intValue();
            }
            String v4_7 = kotlin.ranges.RangesKt.coerceIn(v4_6, 1, 999);
            int v1_1 = p3.a;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            v1_1.etLiveBrowseDurationMin.setText(String.valueOf(v4_7));
            int v1_3 = p3.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_10;
            int v1_9 = p3.k0(kotlin.text.StringsKt.trim(v1_3.etLiveBrowseDurationMax.getText().toString()).toString());
            if (v1_9 == 0) {
                v1_10 = 20;
            } else {
                v1_10 = v1_9.intValue();
            }
            if (v4_7 > v1_10) {
                android.widget.EditText v3_1 = p3.a;
                if (v3_1 != null) {
                    v5_1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_1.etLiveBrowseDurationMax.setText(String.valueOf(v4_7));
            }
        }
        return;
    }

    private static final void F0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_8 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_8 = 0;
            }
            String v4_6;
            String v4_5 = p3.k0(kotlin.text.StringsKt.trim(v4_8.etLiveBrowseDurationMax.getText().toString()).toString());
            if (v4_5 == null) {
                v4_6 = 20;
            } else {
                v4_6 = v4_5.intValue();
            }
            String v4_7 = kotlin.ranges.RangesKt.coerceIn(v4_6, 1, 999);
            int v1_1 = p3.a;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            v1_1.etLiveBrowseDurationMax.setText(String.valueOf(v4_7));
            int v1_3 = p3.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_10;
            int v1_9 = p3.k0(kotlin.text.StringsKt.trim(v1_3.etLiveBrowseDurationMin.getText().toString()).toString());
            if (v1_9 == 0) {
                v1_10 = 10;
            } else {
                v1_10 = v1_9.intValue();
            }
            if (v4_7 < v1_10) {
                android.widget.EditText v3_1 = p3.a;
                if (v3_1 != null) {
                    v5_1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_1.etLiveBrowseDurationMin.setText(String.valueOf(v4_7));
            }
        }
        return;
    }

    private final boolean G0(String p3)
    {
        return new kotlin.text.Regex("\\d+").matches(p3);
    }

    private final void H0()
    {
        this.l0().i("dy");
        this.l0().j().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$restoreConfigFromSp$1(this)));
        return;
    }

    private final void I0()
    {
        try {
            String v0_0 = this.a;
            com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel v1_0 = 0;
        } catch (IllegalArgumentException) {
            return;
        }
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_6 = v0_0.sbDiscoverRecommend.isChecked();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3 = this.a;
        if (v3 != null) {
            v1_0 = v3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        boolean vtmp3 = v1_0.sbKeywordSearch.isChecked();
        if ((v0_6 != null) || (vtmp3)) {
            this.l0().q(this.j0());
            return;
        } else {
            com.yunke.common.util.a.b(this, "请至少选择一种浏览方式");
            return;
        }
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, java.util.Map p1, android.view.View p2, boolean p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.p0(p0, p1, p2, p3);
        return;
    }

    private final void J0(android.view.View p2, android.widget.EditText p3)
    {
        p2.setClickable(1);
        p2.setFocusable(1);
        p2.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.k0(p3, this));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.A0(p0, p1, p2);
        return;
    }

    private static final void K0(android.widget.EditText p0, com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p1, android.view.View p2)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$editText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p0.requestFocus();
        int v1_2 = p1.getSystemService("input_method");
        if (!(v1_2 instanceof android.view.inputmethod.InputMethodManager)) {
            v1_1 = 0;
        } else {
            v1_1 = ((android.view.inputmethod.InputMethodManager) v1_2);
        }
        if (v1_1 != 0) {
            v1_1.showSoftInput(p0, 1);
        }
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.x0(p0, p1, p2);
        return;
    }

    private final void L0(boolean p7)
    {
        android.view.View v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v5_0;
        int v3 = 8;
        if (!p7) {
            v5_0 = 8;
        } else {
            v5_0 = 0;
        }
        v0_0.clCommentRate.setVisibility(v5_0);
        android.view.View v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5_1;
        if (!p7) {
            v5_1 = 8;
        } else {
            v5_1 = 0;
        }
        v0_1.contentModeChooseComment.setVisibility(v5_1);
        android.view.View v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p7) {
            v3 = 0;
        }
        v1.lineMessageTwo.setVisibility(v3);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.u0(p0, p1, p2);
        return;
    }

    private final void M0(boolean p2)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v2_1;
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        v0_0.clLiveConfigItem.setVisibility(v2_1);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.v0(p0, p1, p2);
        return;
    }

    private final void N0(boolean p7)
    {
        android.view.View v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v5_0;
        int v3 = 8;
        if (!p7) {
            v5_0 = 8;
        } else {
            v5_0 = 0;
        }
        v0_0.clMessageRate.setVisibility(v5_0);
        android.view.View v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5_1;
        if (!p7) {
            v5_1 = 8;
        } else {
            v5_1 = 0;
        }
        v0_1.clMessageSkipVerified.setVisibility(v5_1);
        android.view.View v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        int v5_2;
        if (!p7) {
            v5_2 = 8;
        } else {
            v5_2 = 0;
        }
        v0_3.clMessageFilterExecuted.setVisibility(v5_2);
        android.view.View v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v5_3;
        if (!p7) {
            v5_3 = 8;
        } else {
            v5_3 = 0;
        }
        v0_5.contentModeChooseMessage.setVisibility(v5_3);
        android.view.View v0_7 = this.a;
        if (v0_7 != null) {
            v1 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (p7) {
            v3 = 0;
        }
        v1.lineMessageOne.setVisibility(v3);
        return;
    }

    public static synthetic void O(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.D0(p0, p1, p2);
        return;
    }

    private final void O0()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = v0_0.sbDiscoverRecommend.isChecked();
        boolean v3_0 = this.a;
        if (!v3_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        boolean v3_2 = v3_0.sbKeywordSearch.isChecked();
        androidx.constraintlayout.widget.ConstraintLayout v4_0 = this.a;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        int v5 = 0;
        v4_0.clBasicConfig.setVisibility(0);
        androidx.constraintlayout.widget.ConstraintLayout v4_2 = this.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1;
        if (v0_5 == null) {
            v0_1 = 8;
        } else {
            v0_1 = 0;
        }
        v4_2.clDiscoverRecommendContent.setVisibility(v0_1);
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.a;
        if (v0_2 != null) {
            v1 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (!v3_2) {
            v5 = 8;
        }
        v1.clKeywordSearchContent.setVisibility(v5);
        return;
    }

    public static synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.y0(p0, p1, p2);
        return;
    }

    private final void P0(android.widget.EditText p2, int p3, int p4, String p5)
    {
        Integer v5_4 = kotlin.text.StringsKt.trim(p2.getText().toString()).toString();
        if ((!android.text.TextUtils.isEmpty(v5_4)) && (this.G0(v5_4))) {
            Integer v5_1 = kotlin.text.StringsKt.toIntOrNull(v5_4);
            if (v5_1 != null) {
                p3 = v5_1.intValue();
            }
            if (p3 > p4) {
                p2.setText(String.valueOf(p4));
                String v2_2 = new StringBuilder();
                v2_2.append("为了账号安全，已自动修正为 ");
                v2_2.append(p4);
                v2_2.append("%");
                com.yunke.common.util.a.b(this, v2_2.toString());
            }
            return;
        } else {
            p2.setText("0");
            return;
        }
    }

    public static synthetic void Q(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.w0(p0, p1, p2);
        return;
    }

    public static synthetic void R(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.r0(p0, p1, p2);
        return;
    }

    public static synthetic void S(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, java.util.Map p1, android.view.View p2, boolean p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.o0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void T(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.C0(p0, p1, p2);
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.z0(p0, p1, p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.B0(p0, p1, p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.s0(p0, p1, p2);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.F0(p0, p1, p2);
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.t0(p0, p1, p2);
        return;
    }

    public static synthetic void Z(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.view.View p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.E0(p0, p1, p2);
        return;
    }

    public static synthetic void a0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, java.util.Map p1, android.view.View p2, boolean p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.q0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void b0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, java.util.Map p1, android.view.View p2, boolean p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.n0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void c0(android.widget.EditText p0, com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p1, android.view.View p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity.K0(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding d0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void e0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, Integer p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void f0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, boolean p1)
    {
        p0.L0(p1);
        return;
    }

    public static final synthetic void g0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, boolean p1)
    {
        p0.M0(p1);
        return;
    }

    public static final synthetic void h0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, boolean p1)
    {
        p0.N0(p1);
        return;
    }

    public static final synthetic void i0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0)
    {
        p0.O0();
        return;
    }

    private final com.yunke.repository.model.TiktokGrowUpSettingEntity j0()
    {
        int v1_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        if (v1_0.sbKeywordSearch.isChecked()) {
            int v1_3 = this.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            if (android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_3.etKeywordSearch.getText().toString()).toString())) {
                throw new IllegalArgumentException("请填写关键词");
            }
        }
        int v1_41 = this.a;
        if (v1_41 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_41 = 0;
        }
        if (v1_41.sbCommentSetting.isChecked()) {
            int v1_44 = this.a;
            if (v1_44 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_44 = 0;
            }
            if (android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_44.contentModeChooseComment.getInputContent()).toString())) {
                throw new IllegalArgumentException("请填写评论内容");
            }
        }
        int v1_52 = this.a;
        if (v1_52 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_52 = 0;
        }
        if (v1_52.sbMessageSetting.isChecked()) {
            int v1_55 = this.a;
            if (v1_55 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_55 = 0;
            }
            if (android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v1_55.contentModeChooseMessage.getInputContent()).toString())) {
                throw new IllegalArgumentException("请填写私信内容");
            }
        }
        int v1_64 = this.a;
        if (v1_64 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_64 = 0;
        }
        int v15;
        int v1_70 = kotlin.text.StringsKt.trim(v1_64.etSingleItemBrowseLimitValue.getText().toString()).toString();
        String v7_0 = 10;
        if ((!android.text.TextUtils.isEmpty(v1_70)) && (this.G0(v1_70))) {
            int v1_1 = kotlin.text.StringsKt.toIntOrNull(v1_70);
            if (v1_1 == 0) {
                v15 = 10;
            } else {
                v15 = kotlin.ranges.RangesKt.coerceIn(v1_1.intValue(), 1, 100);
            }
        }
        int v1_5 = this.a;
        if (v1_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        int v12;
        int v1_10 = kotlin.text.StringsKt.trim(v1_5.etDiscoverVideoBrowseLimitValue.getText().toString()).toString();
        if ((!android.text.TextUtils.isEmpty(v1_10)) && (this.G0(v1_10))) {
            int v1_11 = kotlin.text.StringsKt.toIntOrNull(v1_10);
            if (v1_11 == 0) {
                v12 = 10;
            } else {
                v12 = kotlin.ranges.RangesKt.coerceIn(v1_11.intValue(), 1, 100);
            }
        }
        int v1_14 = this.a;
        if (v1_14 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_14 = 0;
        }
        int v26;
        int v1_20 = kotlin.text.StringsKt.trim(v1_14.etLiveFollowRate.getText().toString()).toString();
        com.yunke.repository.model.TiktokGrowUpSettingEntity v8_0 = 0;
        if ((!android.text.TextUtils.isEmpty(v1_20)) && (this.G0(v1_20))) {
            int v1_21 = kotlin.text.StringsKt.toIntOrNull(v1_20);
            if (v1_21 == 0) {
                v26 = 10;
            } else {
                v26 = kotlin.ranges.RangesKt.coerceIn(v1_21.intValue(), 0, 100);
            }
        }
        int v1_25 = this.a;
        if (v1_25 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_25 = 0;
        }
        int v1_30 = kotlin.text.StringsKt.trim(v1_25.etLiveBrowseDurationMin.getText().toString()).toString();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_5 = this.a;
        if (v4_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_5 = 0;
        }
        int v1_33;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_10 = kotlin.text.StringsKt.trim(v4_5.etLiveBrowseDurationMax.getText().toString()).toString();
        int v1_32 = this.k0(v1_30);
        if (v1_32 == 0) {
            v1_33 = 10;
        } else {
            v1_33 = kotlin.ranges.RangesKt.coerceIn(v1_32.intValue(), 1, 999);
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_12;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_11 = this.k0(v4_10);
        if (v4_11 == null) {
            v4_12 = 20;
        } else {
            v4_12 = kotlin.ranges.RangesKt.coerceIn(v4_11.intValue(), 1, 999);
        }
        int v1_36 = kotlin.ranges.RangesKt.coerceAtMost(v1_33, v4_12);
        int v24 = kotlin.ranges.RangesKt.coerceAtLeast(v4_12, v1_36);
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_14 = this.a;
        if (v4_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_14 = 0;
        }
        int v25;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_19 = kotlin.text.StringsKt.trim(v4_14.etLiveLikeWavesValue.getText().toString()).toString();
        if ((!android.text.TextUtils.isEmpty(v4_19)) && (this.G0(v4_19))) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_20 = kotlin.text.StringsKt.toIntOrNull(v4_19);
            if (v4_20 == null) {
                v25 = 3;
            } else {
                v25 = kotlin.ranges.RangesKt.coerceIn(v4_20.intValue(), 1, 99);
            }
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_23 = this.a;
        if (v4_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_23 = 0;
        }
        int v28;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_28 = kotlin.text.StringsKt.trim(v4_23.etCommentRate.getText().toString()).toString();
        if ((!android.text.TextUtils.isEmpty(v4_28)) && (this.G0(v4_28))) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_29 = kotlin.text.StringsKt.toIntOrNull(v4_28);
            if (v4_29 == null) {
                v28 = 20;
            } else {
                v28 = kotlin.ranges.RangesKt.coerceIn(v4_29.intValue(), 0, 50);
            }
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_32 = this.a;
        if (v4_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_32 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_37 = kotlin.text.StringsKt.trim(v4_32.etMessageRate.getText().toString()).toString();
        String v14_0 = 5;
        if ((!android.text.TextUtils.isEmpty(v4_37)) && (this.G0(v4_37))) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_38 = kotlin.text.StringsKt.toIntOrNull(v4_37);
            if (v4_38 != null) {
                v14_0 = kotlin.ranges.RangesKt.coerceIn(v4_38.intValue(), 0, 50);
            }
        }
        int v32 = v14_0;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_40 = this.a;
        if (v4_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_40 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_45 = kotlin.text.StringsKt.trim(v4_40.etLikeVideoPercent.getText().toString()).toString();
        String v14_1 = 30;
        if ((!android.text.TextUtils.isEmpty(v4_45)) && (this.G0(v4_45))) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_46 = kotlin.text.StringsKt.toIntOrNull(v4_45);
            if (v4_46 != null) {
                v14_1 = kotlin.ranges.RangesKt.coerceIn(v4_46.intValue(), 0, 50);
            }
        }
        int v16 = v14_1;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_48 = this.a;
        if (v4_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_48 = 0;
        }
        int v17;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_53 = kotlin.text.StringsKt.trim(v4_48.etCollectVideoPercent.getText().toString()).toString();
        if ((!android.text.TextUtils.isEmpty(v4_53)) && (this.G0(v4_53))) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_54 = kotlin.text.StringsKt.toIntOrNull(v4_53);
            if (v4_54 == null) {
                v17 = 10;
            } else {
                v17 = kotlin.ranges.RangesKt.coerceIn(v4_54.intValue(), 0, 50);
            }
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_57 = this.a;
        if (v4_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_57 = 0;
        }
        int v18;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_62 = kotlin.text.StringsKt.trim(v4_57.etForwardSharePercent.getText().toString()).toString();
        if ((!android.text.TextUtils.isEmpty(v4_62)) && (this.G0(v4_62))) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_63 = kotlin.text.StringsKt.toIntOrNull(v4_62);
            if (v4_63 == null) {
                v18 = 0;
            } else {
                v18 = kotlin.ranges.RangesKt.coerceIn(v4_63.intValue(), 0, 20);
            }
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_66 = this.a;
        if (v4_66 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_66 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_71 = kotlin.text.StringsKt.trim(v4_66.etFollowAuthorPercent.getText().toString()).toString();
        if ((!android.text.TextUtils.isEmpty(v4_71)) && (this.G0(v4_71))) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_72 = kotlin.text.StringsKt.toIntOrNull(v4_71);
            if (v4_72 != null) {
                v8_0 = kotlin.ranges.RangesKt.coerceIn(v4_72.intValue(), 0, 50);
            }
        }
        int v19 = v8_0;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_74 = this.a;
        if (v4_74 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_74 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_79 = kotlin.text.StringsKt.trim(v4_74.etDiscoverVideoBrowseDurationMin.getText().toString()).toString();
        com.yunke.repository.model.TiktokGrowUpSettingEntity v8_1 = this.a;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        com.yunke.repository.model.TiktokGrowUpSettingEntity v8_6 = kotlin.text.StringsKt.trim(v8_1.etDiscoverVideoBrowseDurationMax.getText().toString()).toString();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_80 = this.k0(v4_79);
        if (v4_80 != null) {
            v7_0 = kotlin.ranges.RangesKt.coerceIn(v4_80.intValue(), 1, 999);
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_83;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_82 = this.k0(v8_6);
        if (v4_82 == null) {
            v4_83 = 60;
        } else {
            v4_83 = kotlin.ranges.RangesKt.coerceIn(v4_82.intValue(), 1, 999);
        }
        int v5_1 = kotlin.ranges.RangesKt.coerceAtMost(v7_0, v4_83);
        int v21 = kotlin.ranges.RangesKt.coerceAtLeast(v4_83, v5_1);
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_85 = this.a;
        if (v4_85 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_85 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_87 = v4_85.contentModeChooseComment.getMode();
        boolean v6_0 = this.a;
        if (!v6_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        int v30;
        boolean v6_4 = kotlin.text.StringsKt.trim(v6_0.contentModeChooseComment.getInputContent()).toString();
        if (android.text.TextUtils.isEmpty(v6_4)) {
            v30 = 0;
        } else {
            v30 = v6_4;
        }
        boolean v6_5 = this.a;
        if (!v6_5) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        boolean v6_7 = v6_5.contentModeChooseMessage.getMode();
        String v7_2 = this.a;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        int v36;
        String v7_6 = kotlin.text.StringsKt.trim(v7_2.contentModeChooseMessage.getInputContent()).toString();
        if (android.text.TextUtils.isEmpty(v7_6)) {
            v36 = 0;
        } else {
            v36 = v7_6;
        }
        String v7_7 = this.a;
        if (v7_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_7 = 0;
        }
        String v14_2;
        java.util.ArrayList v37_0 = kotlin.text.StringsKt.trim(v7_7.etKeywordSearch.getText().toString()).toString();
        if (v37_0.length() <= 0) {
            v14_2 = 0;
        } else {
            String v7_14 = kotlin.text.StringsKt.split$default(v37_0, new String[] {"、"}), 0, 0, 6, 0);
            com.yunke.repository.model.TiktokGrowUpSettingEntity v8_9 = new java.util.ArrayList();
            String v7_15 = v7_14.iterator();
            while (v7_15.hasNext()) {
                Integer v9_5 = v7_15.next();
                if (!kotlin.text.StringsKt.isBlank(((String) v9_5))) {
                    v8_9.add(v9_5);
                }
            }
            v14_2 = kotlin.collections.CollectionsKt.joinToString$default(v8_9, ",", 0, 0, 0, 0, 0, 62, 0);
        }
        String v29;
        if (v4_87 == null) {
            v29 = 2;
        } else {
            v29 = 3;
        }
        String v35;
        if (!v6_7) {
            v35 = 2;
        } else {
            v35 = 3;
        }
        Integer v9_4 = this.d;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_88 = this.a;
        if (v4_88 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_88 = 0;
        }
        boolean v11_1 = v4_88.sbDiscoverRecommend.isChecked();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_90 = this.a;
        if (v4_90 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_90 = 0;
        }
        boolean v13_1 = v4_90.sbKeywordSearch.isChecked();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_92 = this.a;
        if (v4_92 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_92 = 0;
        }
        boolean v22 = v4_92.sbLiveRecommend.isChecked();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_94 = this.a;
        if (v4_94 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_94 = 0;
        }
        boolean v27 = v4_94.sbCommentSetting.isChecked();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_96 = this.a;
        if (v4_96 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_96 = 0;
        }
        boolean v31 = v4_96.sbMessageSetting.isChecked();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_98 = this.a;
        if (v4_98 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_98 = 0;
        }
        boolean v33 = v4_98.sbMessageSkipVerified.isChecked();
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v4_100 = this.a;
        if (v4_100 != null) {
            v3 = v4_100;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        return new com.yunke.repository.model.TiktokGrowUpSettingEntity(v9_4, "dy", v11_1, v12, v13_1, v14_2, v15, v16, v17, v18, v19, v5_1, v21, v22, v1_36, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v3.sbMessageFilterExecuted.isChecked(), v35, v36);
    }

    private final Integer k0(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            return kotlin.text.StringsKt.toIntOrNull(p2);
        } else {
            return 0;
        }
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel l0()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel) this.b.getValue());
    }

    private final void m0()
    {
        android.widget.EditText v1_4 = Integer.valueOf(30);
        com.yunke.helper.ui.materialHome.aiWork.n0 v2_4 = Integer.valueOf(50);
        java.util.Map v0_1 = kotlin.TuplesKt.to("like_video", new kotlin.Pair(v1_4, v2_4));
        android.widget.EditText v1_3 = kotlin.TuplesKt.to("collect_video", new kotlin.Pair(Integer.valueOf(10), v2_4));
        int v4_1 = Integer.valueOf(0);
        java.util.Map v0_3 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v0_1, v1_3, kotlin.TuplesKt.to("forward_share", new kotlin.Pair(v4_1, Integer.valueOf(20))), kotlin.TuplesKt.to("follow_author", new kotlin.Pair(v4_1, v2_4))}));
        android.widget.EditText v1_5 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.n0 v2_3 = 0;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v1_5.etLikeVideoPercent.setInputType(2);
        android.widget.EditText v1_7 = this.a;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_7 = 0;
        }
        v1_7.etLikeVideoPercent.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.a0(this, v0_3));
        android.widget.EditText v1_9 = this.a;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_9 = 0;
        }
        v1_9.etCollectVideoPercent.setInputType(2);
        android.widget.EditText v1_11 = this.a;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        v1_11.etCollectVideoPercent.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.l0(this, v0_3));
        android.widget.EditText v1_13 = this.a;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_13 = 0;
        }
        v1_13.etForwardSharePercent.setInputType(2);
        android.widget.EditText v1_15 = this.a;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_15 = 0;
        }
        v1_15.etForwardSharePercent.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.m0(this, v0_3));
        android.widget.EditText v1_18 = this.a;
        if (v1_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_18 = 0;
        }
        v1_18.etFollowAuthorPercent.setInputType(2);
        android.widget.EditText v1_20 = this.a;
        if (v1_20 != null) {
            v2_3 = v1_20;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_3.etFollowAuthorPercent.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.n0(this, v0_3));
        return;
    }

    private static final void n0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p1, java.util.Map p2, android.view.View p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$interactionConfigs");
        if (p4 == null) {
            android.widget.EditText v3_3 = p1.a;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            android.widget.EditText v3_1 = v3_3.etLikeVideoPercent;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "binding.etLikeVideoPercent");
            int v0_0 = p2.get("like_video");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            int v0_4 = ((Number) ((kotlin.Pair) v0_0).getFirst()).intValue();
            int v2_1 = p2.get("like_video");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            p1.P0(v3_1, v0_4, ((Number) ((kotlin.Pair) v2_1).getSecond()).intValue(), "点赞视频");
        }
        return;
    }

    private static final void o0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p1, java.util.Map p2, android.view.View p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$interactionConfigs");
        if (p4 == null) {
            android.widget.EditText v3_3 = p1.a;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            android.widget.EditText v3_1 = v3_3.etCollectVideoPercent;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "binding.etCollectVideoPercent");
            int v0_0 = p2.get("collect_video");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            int v0_4 = ((Number) ((kotlin.Pair) v0_0).getFirst()).intValue();
            int v2_1 = p2.get("collect_video");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            p1.P0(v3_1, v0_4, ((Number) ((kotlin.Pair) v2_1).getSecond()).intValue(), "收藏视频");
        }
        return;
    }

    private static final void p0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p1, java.util.Map p2, android.view.View p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$interactionConfigs");
        if (p4 == null) {
            android.widget.EditText v3_3 = p1.a;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            android.widget.EditText v3_1 = v3_3.etForwardSharePercent;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "binding.etForwardSharePercent");
            int v0_0 = p2.get("forward_share");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            int v0_4 = ((Number) ((kotlin.Pair) v0_0).getFirst()).intValue();
            int v2_1 = p2.get("forward_share");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            p1.P0(v3_1, v0_4, ((Number) ((kotlin.Pair) v2_1).getSecond()).intValue(), "转发分享");
        }
        return;
    }

    private static final void q0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p1, java.util.Map p2, android.view.View p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$interactionConfigs");
        if (p4 == null) {
            android.widget.EditText v3_3 = p1.a;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            android.widget.EditText v3_1 = v3_3.etFollowAuthorPercent;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "binding.etFollowAuthorPercent");
            int v0_0 = p2.get("follow_author");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            int v0_4 = ((Number) ((kotlin.Pair) v0_0).getFirst()).intValue();
            int v2_1 = p2.get("follow_author");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            p1.P0(v3_1, v0_4, ((Number) ((kotlin.Pair) v2_1).getSecond()).intValue(), "互动后关注作者");
        }
        return;
    }

    private static final void r0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.O0();
        return;
    }

    private static final void s0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.O0();
        return;
    }

    private static final void t0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_8 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_8 = 0;
            }
            String v4_6;
            String v4_5 = p3.k0(kotlin.text.StringsKt.trim(v4_8.etDiscoverVideoBrowseDurationMin.getText().toString()).toString());
            if (v4_5 == null) {
                v4_6 = 10;
            } else {
                v4_6 = v4_5.intValue();
            }
            String v4_7 = kotlin.ranges.RangesKt.coerceIn(v4_6, 1, 999);
            int v1_1 = p3.a;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            v1_1.etDiscoverVideoBrowseDurationMin.setText(String.valueOf(v4_7));
            int v1_3 = p3.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_10;
            int v1_9 = p3.k0(kotlin.text.StringsKt.trim(v1_3.etDiscoverVideoBrowseDurationMax.getText().toString()).toString());
            if (v1_9 == 0) {
                v1_10 = 60;
            } else {
                v1_10 = v1_9.intValue();
            }
            if (v4_7 > v1_10) {
                android.widget.EditText v3_1 = p3.a;
                if (v3_1 != null) {
                    v5_1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_1.etDiscoverVideoBrowseDurationMax.setText(String.valueOf(v4_7));
            }
        }
        return;
    }

    private static final void u0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_8 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_8 = 0;
            }
            String v4_6;
            String v4_5 = p3.k0(kotlin.text.StringsKt.trim(v4_8.etDiscoverVideoBrowseDurationMax.getText().toString()).toString());
            if (v4_5 == null) {
                v4_6 = 60;
            } else {
                v4_6 = v4_5.intValue();
            }
            String v4_7 = kotlin.ranges.RangesKt.coerceIn(v4_6, 1, 999);
            int v1_1 = p3.a;
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_1 = 0;
            }
            v1_1.etDiscoverVideoBrowseDurationMax.setText(String.valueOf(v4_7));
            int v1_3 = p3.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_10;
            int v1_9 = p3.k0(kotlin.text.StringsKt.trim(v1_3.etDiscoverVideoBrowseDurationMin.getText().toString()).toString());
            if (v1_9 == 0) {
                v1_10 = 10;
            } else {
                v1_10 = v1_9.intValue();
            }
            if (v4_7 < v1_10) {
                android.widget.EditText v3_1 = p3.a;
                if (v3_1 != null) {
                    v5_1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_1.etDiscoverVideoBrowseDurationMin.setText(String.valueOf(v4_7));
            }
        }
        return;
    }

    private static final void v0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_6 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            String v4_4;
            String v4_3 = kotlin.text.StringsKt.toIntOrNull(v4_6.etLiveLikeWavesValue.getText().toString());
            if (v4_3 == null) {
                v4_4 = 3;
            } else {
                v4_4 = v4_3.intValue();
            }
            String v4_5 = kotlin.ranges.RangesKt.coerceIn(v4_4, 1, 99);
            android.widget.EditText v3_1 = p3.a;
            if (v3_1 != null) {
                v5_1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_1.etLiveLikeWavesValue.setText(String.valueOf(v4_5));
        }
        return;
    }

    private static final void w0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p2, android.view.View p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 == 0) {
            android.widget.EditText v3_1 = p2.a;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            android.widget.EditText v3_3 = v3_1.etCommentRate;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.etCommentRate");
            p2.P0(v3_3, 20, 50, "评论率");
        }
        return;
    }

    private static final void x0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p2, android.view.View p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 == 0) {
            android.widget.EditText v3_1 = p2.a;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            android.widget.EditText v3_3 = v3_1.etMessageRate;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.etMessageRate");
            p2.P0(v3_3, 5, 50, "私信率");
        }
        return;
    }

    private static final void y0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p3, android.view.View p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p5 == null) {
            String v4_6 = p3.a;
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v5_1 = 0;
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            String v4_4;
            String v4_3 = kotlin.text.StringsKt.toIntOrNull(v4_6.etDiscoverVideoBrowseLimitValue.getText().toString());
            if (v4_3 == null) {
                v4_4 = 10;
            } else {
                v4_4 = v4_3.intValue();
            }
            String v4_5 = kotlin.ranges.RangesKt.coerceIn(v4_4, 1, 100);
            android.widget.EditText v3_1 = p3.a;
            if (v3_1 != null) {
                v5_1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_1.etDiscoverVideoBrowseLimitValue.setText(String.valueOf(v4_5));
        }
        return;
    }

    private static final void z0(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.M0(p2);
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        android.widget.EditText v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$initView$1(this));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.sbDiscoverRecommend.setChecked(1);
        android.widget.TextView v0_25 = this.a;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.sbKeywordSearch.setChecked(0);
        android.widget.TextView v0_46 = this.a;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.sbCommentSetting.setChecked(1);
        android.widget.TextView v0_58 = this.a;
        if (v0_58 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_58 = 0;
        }
        v0_58.sbMessageSkipVerified.setChecked(1);
        android.widget.TextView v0_68 = this.a;
        if (v0_68 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_68 = 0;
        }
        v0_68.sbMessageFilterExecuted.setChecked(1);
        this.O0();
        this.l0().o().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity$initView$2(this)));
        android.widget.TextView v0_73 = this.a;
        if (v0_73 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_73 = 0;
        }
        v0_73.sbDiscoverRecommend.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.o0(this));
        android.widget.TextView v0_76 = this.a;
        if (v0_76 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_76 = 0;
        }
        v0_76.sbKeywordSearch.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.b0(this));
        android.widget.TextView v0_78 = this.a;
        if (v0_78 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_78 = 0;
        }
        v0_78.etDiscoverVideoBrowseLimitValue.setInputType(2);
        android.widget.TextView v0_80 = this.a;
        if (v0_80 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_80 = 0;
        }
        v0_80.etDiscoverVideoBrowseLimitValue.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.c0(this));
        android.widget.TextView v0_82 = this.a;
        if (v0_82 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_82 = 0;
        }
        v0_82.sbLiveRecommend.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.d0(this));
        android.widget.TextView v0_84 = this.a;
        if (v0_84 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_84 = 0;
        }
        this.M0(v0_84.sbLiveRecommend.isChecked());
        android.widget.TextView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.sbCommentSetting.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.e0(this));
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        this.L0(v0_4.sbCommentSetting.isChecked());
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.sbMessageSetting.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.f0(this));
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        this.N0(v0_9.sbMessageSetting.isChecked());
        android.widget.TextView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvSaveConfig.setOnClickListener(this);
        android.widget.TextView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.etSingleItemBrowseLimitValue.setInputType(2);
        android.widget.TextView v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.etSingleItemBrowseLimitValue.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.g0(this));
        android.widget.TextView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.etLiveFollowRate.setInputType(2);
        android.widget.TextView v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.etLiveFollowRate.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.h0(this));
        android.widget.TextView v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.etLiveBrowseDurationMin.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.i0(this));
        android.widget.TextView v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.etLiveBrowseDurationMax.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.j0(this));
        android.widget.TextView v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.etDiscoverVideoBrowseDurationMin.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.p0(this));
        android.widget.TextView v0_30 = this.a;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.etDiscoverVideoBrowseDurationMax.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.q0(this));
        android.widget.TextView v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.etLiveLikeWavesValue.setInputType(2);
        android.widget.TextView v0_34 = this.a;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.etLiveLikeWavesValue.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.r0(this));
        android.widget.TextView v0_37 = this.a;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.etCommentRate.setInputType(2);
        android.widget.TextView v0_39 = this.a;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.etCommentRate.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.s0(this));
        android.widget.TextView v0_41 = this.a;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.etMessageRate.setInputType(2);
        android.widget.TextView v0_43 = this.a;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        v0_43.etMessageRate.setOnFocusChangeListener(new com.yunke.helper.ui.materialHome.aiWork.t0(this));
        android.widget.TextView v0_45 = this.a;
        if (v0_45 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_45 = 0;
        }
        v0_45.contentModeChooseComment.setMode(1);
        android.widget.TextView v0_48 = this.a;
        if (v0_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_48 = 0;
        }
        v0_48.contentModeChooseMessage.setMode(1);
        this.m0();
        android.widget.TextView v0_50 = this.a;
        if (v0_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        android.widget.TextView v0_51 = v0_50.tvLikeVideoPercentSymbol;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_51, "binding.tvLikeVideoPercentSymbol");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_3 = v3_2.etLikeVideoPercent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.etLikeVideoPercent");
        this.J0(v0_51, v3_3);
        android.widget.TextView v0_52 = this.a;
        if (v0_52 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_52 = 0;
        }
        android.widget.TextView v0_53 = v0_52.tvCollectVideoPercentSymbol;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_53, "binding.tvCollectVideoPercentSymbol");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_6 = v3_5.etCollectVideoPercent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "binding.etCollectVideoPercent");
        this.J0(v0_53, v3_6);
        android.widget.TextView v0_55 = this.a;
        if (v0_55 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_55 = 0;
        }
        android.widget.TextView v0_56 = v0_55.tvForwardSharePercentSymbol;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_56, "binding.tvForwardSharePercentSymbol");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_8 = this.a;
        if (v3_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_9 = v3_8.etForwardSharePercent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "binding.etForwardSharePercent");
        this.J0(v0_56, v3_9);
        android.widget.TextView v0_57 = this.a;
        if (v0_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_57 = 0;
        }
        android.widget.TextView v0_59 = v0_57.tvFollowAuthorPercentSymbol;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_59, "binding.tvFollowAuthorPercentSymbol");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_11 = this.a;
        if (v3_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_11 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_12 = v3_11.etFollowAuthorPercent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "binding.etFollowAuthorPercent");
        this.J0(v0_59, v3_12);
        android.widget.TextView v0_60 = this.a;
        if (v0_60 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_60 = 0;
        }
        android.widget.TextView v0_61 = v0_60.tvLiveFollowRatePercentSymbol;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_61, "binding.tvLiveFollowRatePercentSymbol");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_14 = this.a;
        if (v3_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_14 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_15 = v3_14.etLiveFollowRate;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "binding.etLiveFollowRate");
        this.J0(v0_61, v3_15);
        android.widget.TextView v0_62 = this.a;
        if (v0_62 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_62 = 0;
        }
        android.widget.TextView v0_63 = v0_62.tvCommentRatePercentSymbol;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_63, "binding.tvCommentRatePercentSymbol");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_17 = this.a;
        if (v3_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_17 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_18 = v3_17.etCommentRate;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_18, "binding.etCommentRate");
        this.J0(v0_63, v3_18);
        android.widget.TextView v0_65 = this.a;
        if (v0_65 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_65 = 0;
        }
        android.widget.TextView v0_66 = v0_65.tvMessageRatePercentSymbol;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_66, "binding.tvMessageRatePercentSymbol");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_20 = this.a;
        if (v3_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_20 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_21 = v3_20.etMessageRate;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_21, "binding.etMessageRate");
        this.J0(v0_66, v3_21);
        android.widget.TextView v0_67 = this.a;
        if (v0_67 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_67 = 0;
        }
        android.widget.TextView v0_69 = v0_67.tvLiveLikeWavesUnit;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_69, "binding.tvLiveLikeWavesUnit");
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding v3_23 = this.a;
        if (v3_23 != null) {
            v1_0 = v3_23;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_1 = v1_0.etLiveLikeWavesValue;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.etLiveLikeWavesValue");
        this.J0(v0_69, v1_1);
        this.H0();
        return;
    }

    public void onClick(android.view.View p3)
    {
        int v3_2;
        int v0_0 = 0;
        if (p3 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = Integer.valueOf(p3.getId());
        }
        String v1_1 = this.a;
        if (v1_1 != null) {
            v0_0 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v0_2 = v0_0.tvSaveConfig.getId();
        if ((v3_2 != 0) && (v3_2.intValue() == v0_2)) {
            this.I0();
        }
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpNewBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…rowUpSettingNewActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
