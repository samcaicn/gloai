package com.yunke.helper.ui;
public final class WindowFloatMenu extends androidx.constraintlayout.widget.ConstraintLayout implements android.view.View$OnClickListener {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.WindowFloatMenuBinding a;
    private int b;

    static WindowFloatMenu()
    {
        return;
    }

    public WindowFloatMenu(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.l(p2);
        super.m(p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.WindowFloatMenu p0, android.view.View p1)
    {
        com.yunke.helper.ui.WindowFloatMenu.n(p0, p1);
        return;
    }

    public static synthetic void c()
    {
        com.yunke.helper.ui.WindowFloatMenu.t();
        return;
    }

    public static synthetic void d()
    {
        com.yunke.helper.ui.WindowFloatMenu.u();
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.WindowFloatMenu p0)
    {
        com.yunke.helper.ui.WindowFloatMenu.r(p0);
        return;
    }

    public static synthetic void f()
    {
        com.yunke.helper.ui.WindowFloatMenu.k();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.WindowFloatMenuBinding g(com.yunke.helper.ui.WindowFloatMenu p0)
    {
        return p0.a;
    }

    public static final synthetic int h(com.yunke.helper.ui.WindowFloatMenu p0)
    {
        return p0.b;
    }

    public static final synthetic void i(com.yunke.helper.ui.WindowFloatMenu p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private final void j()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_menu");
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.f9(), 300);
        return;
    }

    private static final void k()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_menu_home_move", com.yunke.helper.UiApp.mContext);
        return;
    }

    private final void m(android.content.Context p4)
    {
        androidx.constraintlayout.widget.ConstraintLayout v4_0 = this.a;
        com.yunke.helper.ui.databinding.WindowFloatMenuBinding v0 = 0;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        v4_0.getRoot().setOnClickListener(new com.yunke.helper.ui.i9(this));
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = this.a;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v4_1.clItem1.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v4_3 = this.a;
        if (v4_3 != null) {
            v0 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0.clItem2.setOnClickListener(this);
        this.q();
        return;
    }

    private static final void n(com.yunke.helper.ui.WindowFloatMenu p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.j();
        return;
    }

    private final void o()
    {
        android.widget.ImageView v0_6 = com.yunke.common.utils.b0.b("toggle_sns", 1);
        boolean v1_1 = com.yunke.common.utils.b0.b("key_sns_forwarding", 1);
        com.yunke.helper.ui.databinding.WindowFloatMenuBinding v6 = 0;
        if ((v0_6 == null) || (!v1_1)) {
            if (v0_6 != null) {
                android.widget.ImageView v0_1 = this.a;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_1 = 0;
                }
                v0_1.tvName1.setText("点赞评论");
                android.widget.ImageView v0_3 = this.a;
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_3 = 0;
                }
                v0_3.civHeader1.setImageResource(2131232571);
            }
            if (v1_1) {
                android.widget.ImageView v0_5 = this.a;
                if (v0_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_5 = 0;
                }
                v0_5.tvName1.setText("一键转发");
                android.widget.ImageView v0_8 = this.a;
                if (v0_8 != null) {
                    v6 = v0_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v6.civHeader1.setImageResource(2131231984);
            }
            return;
        } else {
            android.widget.ImageView v0_10 = this.a;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            v0_10.tvName1.setText("一键转发");
            android.widget.ImageView v0_12 = this.a;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.civHeader1.setImageResource(2131231984);
            android.widget.ImageView v0_14 = this.a;
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.tvName2.setText("点赞评论");
            android.widget.ImageView v0_16 = this.a;
            if (v0_16 != null) {
                v6 = v0_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v6.civHeader2.setImageResource(2131232571);
            return;
        }
    }

    private final void p()
    {
        android.widget.ImageView v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvName1.setText("一键转发");
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.civHeader1.setImageResource(2131231984);
        return;
    }

    private final void q()
    {
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.j9(this), 200);
        return;
    }

    private static final void r(com.yunke.helper.ui.WindowFloatMenu p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        android.animation.ObjectAnimator v2_3 = p8.a;
        android.animation.ObjectAnimator v3_0 = 0;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        android.animation.ObjectAnimator v2_0 = v2_3.clItem1;
        android.animation.Animator[] v5_0 = new float[1];
        v5_0[0] = -1032847360;
        android.animation.ObjectAnimator v2_1 = android.animation.ObjectAnimator.ofFloat(v2_0, "translationY", v5_0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "ofFloat(binding.clItem1, \"translationY\", -60f)");
        android.animation.Animator[] v5_2 = p8.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        android.animation.Animator[] v5_3 = v5_2.clItem2;
        com.yunke.helper.ui.databinding.WindowFloatMenuBinding v7 = p8.a;
        if (v7 != null) {
            v3_0 = v7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.animation.AnimatorSet v4_1 = new float[1];
        v4_1[0] = (- (((float) v3_0.clItem2.getHeight()) + 1123024896));
        android.animation.ObjectAnimator v3_6 = android.animation.ObjectAnimator.ofFloat(v5_3, "translationY", v4_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "ofFloat(\n               …f),\n                    )");
        android.animation.AnimatorSet v4_4 = new android.animation.AnimatorSet();
        v4_4.setDuration(80);
        android.animation.Animator[] v5_6 = new android.animation.Animator[2];
        v5_6[0] = v2_1;
        v5_6[1] = v3_6;
        v4_4.playTogether(v5_6);
        v4_4.addListener(new com.yunke.helper.ui.WindowFloatMenu$startAnimator$1$1(p8));
        v4_4.start();
        return;
    }

    private final void s(android.widget.TextView p8)
    {
        String v0_2 = com.yunke.login.l0.C().userId;
        com.yunke.helper.ui.FloatWindowUtils v8_13 = p8.getText().toString();
        android.content.Context v1_7 = v8_13.hashCode();
        if (v1_7 == -223762855) {
            if (v8_13.equals("未读消息清理")) {
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_menu");
                new android.os.Handler().postDelayed(new com.yunke.helper.ui.g9(), 300);
                return;
            }
        } else {
            if (v1_7 == 632726931) {
                if (v8_13.equals("一键转发")) {
                    com.yunke.helper.ui.FloatWindowUtils v8_6 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "mContext");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "userId");
                    com.yunke.util.FunctionClickStatisticsHelper.n(v8_6, 5, "192", v0_2);
                    com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_menu");
                    new android.os.Handler().postDelayed(new com.yunke.helper.ui.h9(), 800);
                    return;
                }
            } else {
                if ((v1_7 == 895602427) && (v8_13.equals("点赞评论"))) {
                    com.yunke.helper.ui.FloatWindowUtils v8_12 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_12, "mContext");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "userId");
                    com.yunke.util.FunctionClickStatisticsHelper.n(v8_12, 5, "142", v0_2);
                    com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_menu");
                    com.yunke.helper.ui.FloatWindowUtils.Q().V("function_auto_like_comment_function_detail", this.getContext());
                    return;
                }
            }
        }
        return;
    }

    private static final void t()
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().D0();
        com.yunke.helper.task.m4.R2(0);
        return;
    }

    private static final void u()
    {
        com.yunke.helper.ui.FloatWindowUtil.Q().H0();
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "event");
        if (p3.getKeyCode() != 4) {
            return super.dispatchKeyEvent(p3);
        } else {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_window_menu");
            return 0;
        }
    }

    public final void l(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.ui.databinding.WindowFloatMenuBinding v2_2 = com.yunke.helper.ui.databinding.WindowFloatMenuBinding.inflate(android.view.LayoutInflater.from(p2), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v2_2;
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        return;
    }

    public void onClick(android.view.View p5)
    {
        android.widget.TextView v5_2;
        String v0_0 = 0;
        if (p5 == null) {
            v5_2 = 0;
        } else {
            v5_2 = Integer.valueOf(p5.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.clItem1.getId();
        if ((v5_2 == null) || (v5_2.intValue() != v1_2)) {
            int v1_3 = this.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_5 = v1_3.clItem2.getId();
            if ((v5_2 != null) && (v5_2.intValue() == v1_5)) {
                android.widget.TextView v5_5 = this.a;
                if (v5_5 != null) {
                    v0_0 = v5_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.widget.TextView v5_7 = v0_0.tvName2;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "binding.tvName2");
                this.s(v5_7);
            }
            return;
        } else {
            android.widget.TextView v5_1 = this.a;
            if (v5_1 != null) {
                v0_0 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v5_3 = v0_0.tvName1;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "binding.tvName1");
            this.s(v5_3);
            return;
        }
    }

    protected void onDetachedFromWindow()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
        return;
    }

    public final void setData(com.yunke.helper.event.WindowMenuEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        this.b = p2.getType();
        int v2_1 = p2.getType();
        if (v2_1 == 2) {
            this.o();
            return;
        } else {
            if (v2_1 == 4) {
                this.p();
                return;
            } else {
                return;
            }
        }
    }

    public void setVisibility(int p10)
    {
        if (p10 != 0) {
            android.animation.ObjectAnimator v2_1 = this.a;
            android.animation.ObjectAnimator v3_0 = 0;
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_1 = 0;
            }
            android.animation.ObjectAnimator v2_2 = v2_1.clItem1;
            androidx.constraintlayout.widget.ConstraintLayout v6_0 = new float[1];
            v6_0[0] = 1114636288;
            android.animation.ObjectAnimator v2_0 = android.animation.ObjectAnimator.ofFloat(v2_2, "translationY", v6_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "ofFloat(binding.clItem1, \"translationY\", 60f)");
            androidx.constraintlayout.widget.ConstraintLayout v6_2 = this.a;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            androidx.constraintlayout.widget.ConstraintLayout v6_3 = v6_2.clItem2;
            com.yunke.helper.ui.databinding.WindowFloatMenuBinding v8 = this.a;
            if (v8 != null) {
                v3_0 = v8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.animation.AnimatorSet v4_0 = new float[1];
            v4_0[0] = (((float) v3_0.clItem2.getHeight()) + 1114636288);
            android.animation.ObjectAnimator v3_5 = android.animation.ObjectAnimator.ofFloat(v6_3, "translationY", v4_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "ofFloat(\n               … + 60f,\n                )");
            android.animation.AnimatorSet v4_3 = new android.animation.AnimatorSet();
            v4_3.setDuration(50);
            v4_3.setInterpolator(new android.view.animation.OvershootInterpolator());
            android.animation.Animator[] v5_5 = new android.animation.Animator[2];
            v5_5[0] = v2_0;
            v5_5[1] = v3_5;
            v4_3.playTogether(v5_5);
            v4_3.addListener(new com.yunke.helper.ui.WindowFloatMenu$setVisibility$1(this, p10));
            v4_3.start();
            return;
        } else {
            super.setVisibility(p10);
            this.q();
            return;
        }
    }
}
