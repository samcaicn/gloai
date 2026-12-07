package com.yunke.helper.ui;
public final class BreakUpLabelActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding a;

    static BreakUpLabelActivity()
    {
        return;
    }

    public BreakUpLabelActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.BreakUpLabelActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.BreakUpLabelActivity.R(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.BreakUpLabelActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.BreakUpLabelActivity.W(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.BreakUpLabelActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.BreakUpLabelActivity.V(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding M(com.yunke.helper.ui.BreakUpLabelActivity p0)
    {
        return p0.a;
    }

    private final void P(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(139)).enqueue(new com.yunke.helper.ui.BreakUpLabelActivity$initCount$1(this, p4));
        return;
    }

    private static final void R(com.yunke.helper.ui.BreakUpLabelActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v3 = 0;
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

    private final void S()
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

    private final void T()
    {
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_1 = new com.yunke.common.net.entity.BreakUpLabelItemEntity();
        v0_1.setEnd(1);
        v0_1.setMax(0);
        v0_1.setStartText("");
        v0_1.setEndText("");
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_4 = new com.yunke.helper.ui.BreakUpAddLabelItemView(this, v0_1).h(new com.yunke.helper.ui.BreakUpLabelActivity$inititemView$breakUpAddLabelItemView$1(this));
        android.widget.LinearLayout v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.ll.addView(v0_4);
        return;
    }

    private final void U()
    {
        com.kyleduo.switchbutton.SwitchButton v0_0 = this.a;
        com.yunke.helper.ui.o0 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.switchBreakUp.setOnCheckedChangeListener(new com.yunke.helper.ui.n0(this));
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.switchBreakStart.setOnCheckedChangeListener(new com.yunke.helper.ui.o0(this));
        return;
    }

    private static final void V(com.yunke.helper.ui.BreakUpLabelActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.util.LogUtils.a.c("---1111111");
        int v3_1 = 0;
        if (p4 == null) {
            android.widget.EditText v4_1 = p2.a;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            if (!v4_1.switchBreakStart.isChecked()) {
                com.kyleduo.switchbutton.SwitchButton v2_1 = p2.a;
                if (v2_1 != null) {
                    v3_1 = v2_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v3_1.switchBreakUp.setChecked(1);
            }
            return;
        } else {
            android.widget.EditText v4_4 = p2.a;
            if (v4_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            v4_4.switchBreakStart.setChecked(0);
            android.widget.EditText v4_6 = p2.a;
            if (v4_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_6 = 0;
            }
            v4_6.editBreakUp.setVisibility(0);
            com.kyleduo.switchbutton.SwitchButton v2_3 = p2.a;
            if (v2_3 != null) {
                v3_1 = v2_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3_1.ll.setVisibility(8);
            return;
        }
    }

    private static final void W(com.yunke.helper.ui.BreakUpLabelActivity p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.util.LogUtils.a.c("---2222222");
        int v4_1 = 0;
        if (p5 == null) {
            android.widget.EditText v5_1 = p3.a;
            if (v5_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_1 = 0;
            }
            if (!v5_1.switchBreakUp.isChecked()) {
                com.kyleduo.switchbutton.SwitchButton v3_1 = p3.a;
                if (v3_1 != null) {
                    v4_1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v4_1.switchBreakStart.setChecked(1);
            }
            return;
        } else {
            android.widget.EditText v5_4 = p3.a;
            if (v5_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_4 = 0;
            }
            v5_4.switchBreakUp.setChecked(0);
            android.widget.EditText v5_6 = p3.a;
            if (v5_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_6 = 0;
            }
            v5_6.editBreakUp.setVisibility(8);
            com.kyleduo.switchbutton.SwitchButton v3_3 = p3.a;
            if (v3_3 != null) {
                v4_1 = v3_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.ll.setVisibility(0);
            return;
        }
    }

    public final void N()
    {
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_0 = this.a;
        android.widget.LinearLayout v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_8 = v0_0.ll;
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_1 = v0_8.getChildAt((v3_0.ll.getChildCount() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type com.yunke.helper.ui.BreakUpAddLabelItemView");
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_2 = ((com.yunke.helper.ui.BreakUpAddLabelItemView) v0_1);
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v3_5 = v0_2.getData();
        v3_5.setEnd(0);
        v0_2.i(v3_5);
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_4 = new com.yunke.common.net.entity.BreakUpLabelItemEntity();
        v0_4.setEnd(1);
        v0_4.setMax(1);
        v0_4.setStartText(String.valueOf((Integer.valueOf(v3_5.getEndText()).intValue() + 1)));
        v0_4.setEndText("");
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_7 = new com.yunke.helper.ui.BreakUpAddLabelItemView(this, v0_4).h(new com.yunke.helper.ui.BreakUpLabelActivity$addItem$listener$1(this));
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v3_14 = this.a;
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
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2, "null cannot be cast to non-null type com.yunke.helper.ui.BreakUpAddLabelItemView");
            v0_1.add(((com.yunke.helper.ui.BreakUpAddLabelItemView) v5_2).getData());
            v4++;
        }
        return v0_1;
    }

    public final void Q()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.p0(this));
        return;
    }

    public final void X()
    {
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_7 = v0_0.ll;
        com.yunke.common.net.entity.BreakUpLabelItemEntity v3_0 = this.a;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        int v4 = 1;
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_1 = v0_7.getChildAt((v3_0.ll.getChildCount() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type com.yunke.helper.ui.BreakUpAddLabelItemView");
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_2 = ((com.yunke.helper.ui.BreakUpAddLabelItemView) v0_1);
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v5_0 = this.a;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v5_0.ll.removeView(v0_2);
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_4 = v0_3.ll;
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v5_2 = this.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_5 = v0_4.getChildAt((v5_2.ll.getChildCount() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5, "null cannot be cast to non-null type com.yunke.helper.ui.BreakUpAddLabelItemView");
        com.yunke.helper.ui.BreakUpAddLabelItemView v0_6 = ((com.yunke.helper.ui.BreakUpAddLabelItemView) v0_5);
        com.yunke.common.net.entity.BreakUpLabelItemEntity v3_5 = v0_6.getData();
        v3_5.setEnd(1);
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v5_6 = this.a;
        if (v5_6 != null) {
            v1_0 = v5_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (v1_0.ll.getChildCount() <= 1) {
            v4 = 0;
        }
        v3_5.setMax(v4);
        v0_6.i(v3_5);
        return;
    }

    protected void initView()
    {
        android.widget.LinearLayout v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "拆分标签");
        android.widget.LinearLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.btn.setOnClickListener(this);
        android.widget.LinearLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvLabel.setOnClickListener(this);
        this.S();
        this.Q();
        this.P(this);
        android.widget.LinearLayout v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.switchBreakUp.setChecked(1);
        android.widget.LinearLayout v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.switchBreakStart.setChecked(0);
        android.widget.LinearLayout v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.editBreakUp.setVisibility(0);
        android.widget.LinearLayout v0_11 = this.a;
        if (v0_11 != null) {
            v1_0 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ll.setVisibility(8);
        this.T();
        this.U();
        return;
    }

    public void onClick(android.view.View p12)
    {
        boolean v12_20;
        android.text.Editable v0_0 = 0;
        if (!p12) {
            v12_20 = 0;
        } else {
            v12_20 = Integer.valueOf(p12.getId());
        }
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_5 = v1_3.tvLabel.getId();
        String v3 = "";
        if ((!v12_20) || (v12_20.intValue() != v1_5)) {
            com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_21 = this.a;
            if (v1_21 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_21 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_23 = v1_21.btn.getId();
            if ((v12_20) && (v12_20.intValue() == v1_23)) {
                boolean v12_30 = this.a;
                if (!v12_30) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v12_30 = 0;
                }
                String v7 = v12_30.tvLabel.getText().toString();
                if ((!android.text.TextUtils.isEmpty(v7)) && (!kotlin.jvm.internal.Intrinsics.areEqual("点击选择标签", v7))) {
                    boolean v12_36 = this.a;
                    if (!v12_36) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_36 = 0;
                    }
                    if (v12_36.switchBreakUp.isChecked()) {
                        boolean v12_39 = this.a;
                        if (!v12_39) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_39 = 0;
                        }
                        if (android.text.TextUtils.isEmpty(v12_39.editBreakUp.getText().toString())) {
                            com.yunke.helper.util.f.a("请输入需要拆分的数量");
                            return;
                        }
                    }
                    java.util.ArrayList v9 = this.O();
                    boolean v12_44 = this.a;
                    if (!v12_44) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_44 = 0;
                    }
                    if (v12_44.switchBreakStart.isChecked()) {
                        boolean v12_2 = v9.get((v9.size() - 1));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "viewListEntity[viewListEntity.size - 1]");
                        boolean v12_3 = ((com.yunke.common.net.entity.BreakUpLabelItemEntity) v12_2);
                        if ((android.text.TextUtils.isEmpty(v12_3.getStartText())) || (android.text.TextUtils.isEmpty(v12_3.getEndText()))) {
                            com.yunke.helper.util.f.a("请正确输入开始结束数量");
                            return;
                        }
                    }
                    boolean v12_6 = this.a;
                    if (!v12_6) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_6 = 0;
                    }
                    com.yunke.helper.ui.BreakUpLabelActivity v4_0;
                    if (!android.text.TextUtils.isEmpty(v12_6.etTime.getText().toString())) {
                        boolean v12_11 = this.a;
                        if (!v12_11) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v12_11 = 0;
                        }
                        v4_0 = Long.parseLong(v12_11.etTime.getText().toString());
                    } else {
                        v4_0 = 0;
                    }
                    boolean v12_15 = this.a;
                    if (!v12_15) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_15 = 0;
                    }
                    boolean v12_18 = (v12_15.switchBreakUp.isChecked() ^ 1);
                    com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_6 = this.a;
                    if (v1_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_6 = 0;
                    }
                    com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_10;
                    if (!v1_6.switchBreakUp.isChecked()) {
                        v1_10 = Integer.valueOf(0);
                    } else {
                        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_11 = this.a;
                        if (v1_11 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_11 = 0;
                        }
                        v1_10 = Integer.valueOf(v1_11.editBreakUp.getText().toString());
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "if (binding.switchBreakU…p.text.toString()) else 0");
                    int v6_1 = v1_10.intValue();
                    com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_15 = this.a;
                    if (v1_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_15 = 0;
                    }
                    if (!android.text.TextUtils.isEmpty(v1_15.etVerify.getText())) {
                        com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_19 = this.a;
                        if (v1_19 != null) {
                            v0_0 = v1_19;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v3 = v0_0.etVerify.getText().toString();
                    }
                    if (com.yunke.helper.task.m4.G2(this, v12_18, v6_1, v7, v3, v9, Long.valueOf(v4_0))) {
                        this.finish();
                        return;
                    }
                } else {
                    com.yunke.helper.util.f.a("请选择需要拆分的标签");
                }
            }
            return;
        } else {
            boolean v12_25 = new com.yunke.helper.dialog.BreakUpLabelDialogFragment();
            com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding v1_20 = this.a;
            if (v1_20 != null) {
                v0_0 = v1_20;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v12_25.q(v0_0.tvLabel.getText().toString()).r(new com.yunke.helper.ui.BreakUpLabelActivity$onClick$1(this)).show(this.getSupportFragmentManager(), "");
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityBreakUpLabelBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@BreakUpLabelActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
