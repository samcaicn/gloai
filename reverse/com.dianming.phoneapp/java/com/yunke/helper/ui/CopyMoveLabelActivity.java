package com.yunke.helper.ui;
public final class CopyMoveLabelActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding a;
    private final kotlin.Lazy b;

    static CopyMoveLabelActivity()
    {
        return;
    }

    public CopyMoveLabelActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.viewModel.CopyLabelViewModel), new com.yunke.helper.ui.CopyMoveLabelActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.CopyMoveLabelActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.CopyMoveLabelActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.CopyMoveLabelActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.CopyMoveLabelActivity.V(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.CopyMoveLabelActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.CopyMoveLabelActivity.S(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.CopyMoveLabelActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.CopyMoveLabelActivity.U(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding M(com.yunke.helper.ui.CopyMoveLabelActivity p0)
    {
        return p0.a;
    }

    private final com.yunke.helper.ui.viewModel.CopyLabelViewModel P()
    {
        return ((com.yunke.helper.ui.viewModel.CopyLabelViewModel) this.b.getValue());
    }

    private final void Q(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(140)).enqueue(new com.yunke.helper.ui.CopyMoveLabelActivity$initCount$1(this, p4));
        return;
    }

    private static final void S(com.yunke.helper.ui.CopyMoveLabelActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v3 = 0;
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

    private final void T()
    {
        com.kyleduo.switchbutton.SwitchButton v0_0 = this.a;
        com.yunke.helper.ui.q1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.switchBreakUp.setOnCheckedChangeListener(new com.yunke.helper.ui.p1(this));
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.switchBreakStart.setOnCheckedChangeListener(new com.yunke.helper.ui.q1(this));
        return;
    }

    private static final void U(com.yunke.helper.ui.CopyMoveLabelActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v3_1 = 0;
        if (p4 == null) {
            android.widget.TextView v4_8 = p2.a;
            if (v4_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_8 = 0;
            }
            if (!v4_8.switchBreakStart.isChecked()) {
                android.widget.LinearLayout v2_1 = p2.a;
                if (v2_1 != null) {
                    v3_1 = v2_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v3_1.switchBreakUp.setChecked(1);
            }
            return;
        } else {
            android.widget.TextView v4_2 = p2.a;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            v4_2.switchBreakStart.setChecked(0);
            android.widget.TextView v4_4 = p2.a;
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            v4_4.editBreakUp.setVisibility(0);
            android.widget.TextView v4_6 = p2.a;
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            v4_6.tvCountLabel.setVisibility(0);
            android.widget.LinearLayout v2_3 = p2.a;
            if (v2_3 != null) {
                v3_1 = v2_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3_1.ll.setVisibility(8);
            return;
        }
    }

    private static final void V(com.yunke.helper.ui.CopyMoveLabelActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_1 = 0;
        if (p5 == null) {
            android.widget.TextView v5_8 = p3.a;
            if (v5_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_8 = 0;
            }
            if (!v5_8.switchBreakUp.isChecked()) {
                android.widget.LinearLayout v3_1 = p3.a;
                if (v3_1 != null) {
                    v4_1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v4_1.switchBreakStart.setChecked(1);
            }
            return;
        } else {
            android.widget.TextView v5_2 = p3.a;
            if (v5_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_2 = 0;
            }
            v5_2.switchBreakUp.setChecked(0);
            android.widget.TextView v5_4 = p3.a;
            if (v5_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_4 = 0;
            }
            v5_4.editBreakUp.setVisibility(8);
            android.widget.TextView v5_6 = p3.a;
            if (v5_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_6 = 0;
            }
            v5_6.tvCountLabel.setVisibility(8);
            android.widget.LinearLayout v3_3 = p3.a;
            if (v3_3 != null) {
                v4_1 = v3_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.ll.setVisibility(0);
            return;
        }
    }

    private final void W()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.view.TitlebarUI v0_3 = v0_0.titleBar;
        v0_3.d();
        v0_3.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        v0_3.setLeftIvResId(2131232111);
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.a(this, "复制标签");
        return;
    }

    private final void X()
    {
        com.yunke.helper.ui.CopyMoveLabelItemView v0_1 = new com.yunke.common.net.entity.BreakUpLabelItemEntity();
        v0_1.setEnd(1);
        v0_1.setMax(0);
        v0_1.setStartText("");
        v0_1.setEndText("");
        v0_1.setLabelName("");
        androidx.fragment.app.FragmentManager v2 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "supportFragmentManager");
        com.yunke.helper.ui.CopyMoveLabelItemView v0_4 = new com.yunke.helper.ui.CopyMoveLabelItemView(this, v0_1, v2).l(new com.yunke.helper.ui.CopyMoveLabelActivity$inititemView$itemView$1(this));
        android.widget.LinearLayout v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.ll.addView(v0_4);
        return;
    }

    private final void initLiveData()
    {
        this.P().a().observe(this, new com.yunke.helper.ui.CopyMoveLabelActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.CopyMoveLabelActivity$initLiveData$1(this)));
        this.P().b().observe(this, new com.yunke.helper.ui.CopyMoveLabelActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.CopyMoveLabelActivity$initLiveData$2(this)));
        return;
    }

    public final void N()
    {
        com.yunke.helper.ui.CopyMoveLabelItemView v0_0 = this.a;
        android.widget.LinearLayout v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.CopyMoveLabelItemView v0_8 = v0_0.ll;
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        com.yunke.helper.ui.CopyMoveLabelItemView v0_1 = v0_8.getChildAt((v3_0.ll.getChildCount() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type com.yunke.helper.ui.CopyMoveLabelItemView");
        com.yunke.helper.ui.CopyMoveLabelItemView v0_2 = ((com.yunke.helper.ui.CopyMoveLabelItemView) v0_1);
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v3_5 = v0_2.getData();
        v3_5.setEnd(0);
        v0_2.m(v3_5);
        com.yunke.helper.ui.CopyMoveLabelItemView v0_4 = new com.yunke.common.net.entity.BreakUpLabelItemEntity();
        v0_4.setEnd(1);
        v0_4.setMax(1);
        v0_4.setStartText(String.valueOf((Integer.valueOf(v3_5.getEndText()).intValue() + 1)));
        v0_4.setEndText("");
        v0_4.setLabelName("");
        androidx.fragment.app.FragmentManager v4_1 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "supportFragmentManager");
        com.yunke.helper.ui.CopyMoveLabelItemView v0_7 = new com.yunke.helper.ui.CopyMoveLabelItemView(this, v0_4, v4_1).l(new com.yunke.helper.ui.CopyMoveLabelActivity$addItem$listener$1(this));
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v3_14 = this.a;
        if (v3_14 != null) {
            v1_0 = v3_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ll.addView(v0_7);
        return;
    }

    public final java.util.ArrayList O()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        int v1_0 = v1_1.ll.getChildCount();
        int v4 = 0;
        while (v4 < v1_0) {
            com.yunke.common.net.entity.BreakUpLabelItemEntity v5_0 = this.a;
            if (v5_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_0 = 0;
            }
            com.yunke.common.net.entity.BreakUpLabelItemEntity v5_2 = v5_0.ll.getChildAt(v4);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2, "null cannot be cast to non-null type com.yunke.helper.ui.CopyMoveLabelItemView");
            v0_1.add(((com.yunke.helper.ui.CopyMoveLabelItemView) v5_2).getData());
            v4++;
        }
        return v0_1;
    }

    public final void R()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.r1(this));
        return;
    }

    public final void Y()
    {
        com.yunke.helper.ui.CopyMoveLabelItemView v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.CopyMoveLabelItemView v0_7 = v0_0.ll;
        com.yunke.common.net.entity.BreakUpLabelItemEntity v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        int v4 = 1;
        com.yunke.helper.ui.CopyMoveLabelItemView v0_1 = v0_7.getChildAt((v3_0.ll.getChildCount() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type com.yunke.helper.ui.CopyMoveLabelItemView");
        com.yunke.helper.ui.CopyMoveLabelItemView v0_2 = ((com.yunke.helper.ui.CopyMoveLabelItemView) v0_1);
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v5_0.ll.removeView(v0_2);
        com.yunke.helper.ui.CopyMoveLabelItemView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.yunke.helper.ui.CopyMoveLabelItemView v0_4 = v0_3.ll;
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v5_2 = this.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        com.yunke.helper.ui.CopyMoveLabelItemView v0_5 = v0_4.getChildAt((v5_2.ll.getChildCount() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type com.yunke.helper.ui.CopyMoveLabelItemView");
        com.yunke.helper.ui.CopyMoveLabelItemView v0_6 = ((com.yunke.helper.ui.CopyMoveLabelItemView) v0_5);
        com.yunke.common.net.entity.BreakUpLabelItemEntity v3_5 = v0_6.getData();
        v3_5.setEnd(1);
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v5_6 = this.a;
        if (v5_6 != null) {
            v1_0 = v5_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (v1_0.ll.getChildCount() <= 1) {
            v4 = 0;
        }
        v3_5.setMax(v4);
        v0_6.m(v3_5);
        return;
    }

    protected void initView()
    {
        this.W();
        this.R();
        this.Q(this);
        this.initLiveData();
        this.X();
        android.widget.Button v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.switchBreakUp.setChecked(1);
        android.widget.Button v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.switchBreakStart.setChecked(0);
        android.widget.Button v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.editBreakUp.setVisibility(0);
        android.widget.Button v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvCountLabel.setVisibility(0);
        android.widget.Button v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.ll.setVisibility(8);
        this.T();
        android.widget.Button v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tvLabel.setOnClickListener(this);
        android.widget.Button v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvCountLabel.setOnClickListener(this);
        android.widget.Button v0_14 = this.a;
        if (v0_14 != null) {
            v1 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.btn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p16)
    {
        int v2_9;
        java.util.List v1_0 = 0;
        if (p16 == null) {
            v2_9 = 0;
        } else {
            v2_9 = Integer.valueOf(p16.getId());
        }
        String v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        String v3_2 = v3_0.tvLabel.getId();
        if ((v2_9 == 0) || (v2_9.intValue() != v3_2)) {
            String v3_19 = this.a;
            if (v3_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_19 = 0;
            }
            String v3_21 = v3_19.tvCountLabel.getId();
            if ((v2_9 == 0) || (v2_9.intValue() != v3_21)) {
                String v3_23 = this.a;
                if (v3_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_23 = 0;
                }
                String v3_25 = v3_23.btn.getId();
                if ((v2_9 != 0) && (v2_9.intValue() == v3_25)) {
                    int v2_15 = this.a;
                    if (v2_15 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_15 = 0;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_15.tvLabel.getText().toString(), "请选择通讯录群组标签")) {
                        int v2_20 = this.a;
                        if (v2_20 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_20 = 0;
                        }
                        if (v2_20.switchBreakUp.isChecked()) {
                            int v2_23 = this.a;
                            if (v2_23 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_23 = 0;
                            }
                            if (!android.text.TextUtils.isEmpty(v2_23.editBreakUp.getText().toString())) {
                                int v2_3 = this.a;
                                if (v2_3 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_3 = 0;
                                }
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_3.tvCountLabel.getText().toString(), "选择标签")) {
                                    com.yunke.helper.util.f.a("请选择标签");
                                    return;
                                }
                            } else {
                                com.yunke.helper.util.f.a("请选填写拆分数量");
                                return;
                            }
                        }
                        int v2_8 = this.O();
                        Long v6_0 = this.a;
                        if (v6_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v6_0 = 0;
                        }
                        if (v6_0.switchBreakStart.isChecked()) {
                            Long v6_5 = v2_8.get((v2_8.size() - 1));
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "viewListEntity[viewListEntity.size - 1]");
                            Long v6_6 = ((com.yunke.common.net.entity.BreakUpLabelItemEntity) v6_5);
                            if ((!android.text.TextUtils.isEmpty(v6_6.getStartText())) && (!android.text.TextUtils.isEmpty(v6_6.getEndText()))) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v6_6.getLabelName(), "选择标签")) {
                                    com.yunke.helper.util.f.a("请选择标签");
                                    return;
                                }
                            } else {
                                com.yunke.helper.util.f.a("请选填写开始结束数量");
                                return;
                            }
                        }
                        String v3_3 = this.a;
                        if (v3_3 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_3 = 0;
                        }
                        boolean v5_2;
                        if (!android.text.TextUtils.isEmpty(v3_3.etTime.getText().toString())) {
                            String v3_8 = this.a;
                            if (v3_8 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_8 = 0;
                            }
                            v5_2 = Long.parseLong(v3_8.etTime.getText().toString());
                        } else {
                            v5_2 = 0;
                        }
                        String v3_12 = this.a;
                        if (v3_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_12 = 0;
                        }
                        String v3_15 = (v3_12.switchBreakUp.isChecked() ^ 1);
                        int v7_5 = this.a;
                        if (v7_5 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v7_5 = 0;
                        }
                        int v7_9;
                        if (!v7_5.switchBreakUp.isChecked()) {
                            v7_9 = Integer.valueOf(0);
                        } else {
                            int v7_10 = this.a;
                            if (v7_10 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v7_10 = 0;
                            }
                            v7_9 = Integer.valueOf(v7_10.editBreakUp.getText().toString());
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "if (binding.switchBreakU…p.text.toString()) else 0");
                        int v7_14 = v7_9.intValue();
                        String v8_1 = this.a;
                        if (v8_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_1 = 0;
                        }
                        String v8_4 = v8_1.tvLabel.getText().toString();
                        String v9_0 = this.a;
                        if (v9_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v9_0 = 0;
                        }
                        if (v9_0.switchBreakUp.isChecked()) {
                            String v9_3 = this.a;
                            if (v9_3 != null) {
                                v1_0 = v9_3;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1_0 = kotlin.text.StringsKt.split$default(v1_0.tvCountLabel.getText().toString(), new String[] {","}), 0, 0, 6, 0);
                        }
                        if (com.yunke.helper.task.m4.b3(this, v3_15, v7_14, v8_4, v1_0, v2_8, Long.valueOf(v5_2))) {
                            this.finish();
                        }
                    } else {
                        com.yunke.helper.util.f.a("请选择通讯录群组标签");
                        return;
                    }
                }
                return;
            } else {
                int v2_13 = this.P();
                String v3_22 = this.a;
                if (v3_22 != null) {
                    v1_0 = v3_22;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2_13.c(v1_0.tvCountLabel.getText().toString(), this);
                return;
            }
        } else {
            int v2_10 = this.P();
            String v3_16 = this.a;
            if (v3_16 != null) {
                v1_0 = v3_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            java.util.List v1_10 = v1_0.tvLabel.getText().toString();
            String v3_18 = this.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_18, "supportFragmentManager");
            v2_10.d(v1_10, this, v3_18);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityCopyMoveLabelBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…s@CopyMoveLabelActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
