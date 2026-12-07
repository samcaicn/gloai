package com.yunke.helper.ui;
public final class LikeCommentsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityLikeCommentsBinding a;
    private int b;
    private java.util.ArrayList c;
    private int d;

    static LikeCommentsActivity()
    {
        return;
    }

    public LikeCommentsActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.LikeCommentsActivity p0, com.google.android.material.appbar.AppBarLayout p1, int p2)
    {
        com.yunke.helper.ui.LikeCommentsActivity.Q(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.LikeCommentsActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.LikeCommentsActivity.T(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityLikeCommentsBinding L(com.yunke.helper.ui.LikeCommentsActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void M(com.yunke.helper.ui.LikeCommentsActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void N(com.yunke.helper.ui.LikeCommentsActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    private final void O(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(142)).enqueue(new com.yunke.helper.ui.LikeCommentsActivity$initCount$1(this, p4));
        return;
    }

    private static final void Q(com.yunke.helper.ui.LikeCommentsActivity p4, com.google.android.material.appbar.AppBarLayout p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v0_2 = p4.getWindow();
        v0_2.addFlags(-2147483648);
        v0_2.clearFlags(67108864);
        com.yunke.helper.ui.databinding.ActivityLikeCommentsBinding v3 = 0;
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
            v5_15.titleBar.setRightColor(androidx.core.content.ContextCompat.getColor(p4, 2131100671));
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

    private final void R()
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
        v0_2.setRightText("视频教程");
        v0_2.setTitleClickListener(new com.yunke.helper.ui.LikeCommentsActivity$initTitleBar$1$1(this));
        return;
    }

    private final void S()
    {
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(142).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.LikeCommentsActivity$initType$1(this));
        }
        return;
    }

    private static final void T(com.yunke.helper.ui.LikeCommentsActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(p2, "点赞评论", "142");
        return;
    }

    private final String U()
    {
        String v0_0 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        String v0_3 = v0_0.iterator();
        while (v0_3.hasNext()) {
            androidx.constraintlayout.widget.ConstraintLayout v1_1 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_3.next());
            if (v1_1.isSelected()) {
                return v1_1.getContentDescription().toString();
            }
        }
        return 0;
    }

    public final void P()
    {
        com.google.android.material.appbar.AppBarLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.u4(this));
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.t4 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "点赞评论");
        this.R();
        this.P();
        this.S();
        this.O(this);
        android.widget.TextView v0_2 = new java.util.ArrayList();
        this.c = v0_2;
        int v3_0 = this.a;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        v0_2.add(v3_0.clAll);
        android.widget.TextView v0_3 = this.c;
        if (v0_3 != null) {
            int v3_2 = this.a;
            if (v3_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_2 = 0;
            }
            v0_3.add(v3_2.clLike);
        }
        android.widget.TextView v0_4 = this.c;
        if (v0_4 != null) {
            int v3_4 = this.a;
            if (v3_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_4 = 0;
            }
            v0_4.add(v3_4.clComment);
        }
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clAll.setSelected(1);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.btn.setOnClickListener(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvLikeCount.setOnClickListener(this);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.llLikeCount.setOnClickListener(this);
        android.widget.TextView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.clAll.setOnClickListener(this);
        android.widget.TextView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.clLike.setOnClickListener(this);
        android.widget.TextView v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.clComment.setOnClickListener(this);
        android.widget.TextView v0_20 = this.a;
        if (v0_20 != null) {
            v1_0 = v0_20;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvVideo.setOnClickListener(new com.yunke.helper.ui.t4(this));
        return;
    }

    public void onClick(android.view.View p8)
    {
        int v1_6;
        boolean v0_0 = 0;
        if (p8 == 0) {
            v1_6 = 0;
        } else {
            v1_6 = Integer.valueOf(p8.getId());
        }
        int v2_0 = this.a;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_4 = v2_0.llLikeCount.getId();
        if ((v1_6 == 0) || (v1_6.intValue() != v2_4)) {
            int v2_13 = this.a;
            if (v2_13 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_13 = 0;
            }
            int v2_17 = v2_13.tvLikeCount.getId();
            if ((v1_6 == 0) || (v1_6.intValue() != v2_17)) {
                int v2_18 = this.a;
                if (v2_18 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_18 = 0;
                }
                int v2_20 = v2_18.btn.getId();
                if ((v1_6 == 0) || (v1_6.intValue() != v2_20)) {
                    int v2_2 = this.a;
                    if (v2_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_2 = 0;
                    }
                    int v2_5 = v2_2.clAll.getId();
                    if ((v1_6 == 0) || (v1_6.intValue() != v2_5)) {
                        int v2_6 = this.a;
                        if (v2_6 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_6 = 0;
                        }
                        int v2_8 = v2_6.clLike.getId();
                        if ((v1_6 == 0) || (v1_6.intValue() != v2_8)) {
                            int v2_9 = this.a;
                            if (v2_9 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_9 = 0;
                            }
                            int v2_11 = v2_9.clComment.getId();
                            if ((v1_6 != 0) && (v1_6.intValue() == v2_11)) {
                                int v1_1 = this.c;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                                int v1_2 = v1_1.iterator();
                                while (v1_2.hasNext()) {
                                    int v2_15 = ((androidx.constraintlayout.widget.ConstraintLayout) v1_2.next());
                                    v2_15.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_15, p8));
                                }
                                int v1_3 = this.a;
                                if (v1_3 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v1_3 = 0;
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_3.clLike, p8)) {
                                    int v8_10 = this.a;
                                    if (v8_10 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_10 = 0;
                                    }
                                    v8_10.etVerify.setVisibility(0);
                                    int v8_12 = this.a;
                                    if (v8_12 != 0) {
                                        v0_0 = v8_12;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v0_0.tvSettingComment.setVisibility(0);
                                } else {
                                    int v8_14 = this.a;
                                    if (v8_14 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_14 = 0;
                                    }
                                    v8_14.etVerify.setVisibility(8);
                                    int v8_16 = this.a;
                                    if (v8_16 != 0) {
                                        v0_0 = v8_16;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v0_0.tvSettingComment.setVisibility(8);
                                    return;
                                }
                            }
                        }
                    }
                    return;
                } else {
                    if (com.yunke.helper.f0.a()) {
                        if (!com.yunke.common.utils.b0.n()) {
                            int v8_23 = this.b;
                            if (v8_23 != 1) {
                                if (v8_23 != 2) {
                                    if (v8_23 == 0) {
                                        new com.yunke.helper.r0(this).show();
                                        return;
                                    }
                                } else {
                                    new com.yunke.helper.s0(this, 0, 142).show();
                                    return;
                                }
                                return;
                            }
                        }
                        int v8_24 = this.a;
                        if (v8_24 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_24 = 0;
                        }
                        int v8_30;
                        if (kotlin.jvm.internal.Intrinsics.areEqual("不限制", v8_24.tvLikeCount.getText().toString())) {
                            v8_30 = Integer.valueOf(-1);
                        } else {
                            int v8_31 = this.a;
                            if (v8_31 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_31 = 0;
                            }
                            v8_30 = Integer.valueOf(v8_31.tvLikeCount.getText().toString());
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_30, "if (\"不限制\" != binding.tvL….text.toString()) else -1");
                        int v8_35 = v8_30.intValue();
                        boolean v4_5 = this.a;
                        if (!v4_5) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v4_5 = 0;
                        }
                        boolean v4_7 = v4_5.switch1.isChecked();
                        String v5_0 = this.U();
                        com.yunke.helper.ui.databinding.ActivityLikeCommentsBinding v6 = this.a;
                        if (v6 != null) {
                            v0_0 = v6;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        if (com.yunke.helper.task.m4.M3(this, v8_35, v4_7, v5_0, v0_0.etVerify.getText().toString())) {
                            if ((!com.yunke.common.utils.b0.n()) && (this.b == 1)) {
                                com.yunke.helper.task.data.b0.b(142, this.d);
                            }
                            this.finish();
                        }
                    }
                    return;
                }
            }
        }
        new com.yunke.helper.ui.SelectAddCountDialog(this, "点赞数量", "设置点赞数量").f(new com.yunke.helper.ui.LikeCommentsActivity$onClick$1(this)).show();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityLikeCommentsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@LikeCommentsActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
