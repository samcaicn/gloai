package com.yunke.home.ui.liveStream.quicklive;
public final class ChooseThreeTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final String A;
    public final String B;
    public final String C;
    public final j4.l D;
    public int E;
    public com.yunke.home.databinding.DialogChooseThreeTypeBinding F;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public ChooseThreeTypeDialog(android.content.Context p2, int p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, j4.l p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "option1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "option2");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "option3");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onConfirmCallback");
        super(p2);
        super.w = p4;
        super.x = p5;
        super.y = p6;
        super.z = p7;
        super.A = p8;
        super.B = p9;
        super.C = p10;
        super.D = p11;
        super.E = p3;
        return;
    }

    public synthetic ChooseThreeTypeDialog(android.content.Context p12, int p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20, j4.l p21, int p22, kotlin.jvm.internal.DefaultConstructorMarker p23)
    {
        if ((p22 & 2) != 0) {
            p13 = 0;
        }
        String v7;
        if ((p22 & 64) == 0) {
            v7 = p18;
        } else {
            v7 = 0;
        }
        String v8;
        if ((p22 & 128) == 0) {
            v8 = p19;
        } else {
            v8 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog v0_1;
        j4.l v10;
        String v3;
        String v9;
        android.content.Context v1_1;
        String v4;
        String v6;
        String v5;
        if ((p22 & 256) == 0) {
            v9 = p20;
            v0_1 = this;
            v1_1 = p12;
            v3 = p14;
            v4 = p15;
            v5 = p16;
            v6 = p17;
            v10 = p21;
        } else {
            v9 = 0;
            v0_1 = this;
            v3 = p14;
            v4 = p15;
            v5 = p16;
            v6 = p17;
            v10 = p21;
            v1_1 = p12;
        }
        v0_1(v1_1, p13, v3, v4, v5, v6, v7, v8, v9, v10);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog.V(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog.X(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog.U(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog.W(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog.Y(p0, p1);
        return;
    }

    private final void S(int p12)
    {
        this.E = p12;
        android.widget.ImageView v8 = 0;
        if (p12 == null) {
            androidx.constraintlayout.widget.ConstraintLayout v12_3 = this.F;
            if (v12_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_3 = 0;
            }
            androidx.constraintlayout.widget.ConstraintLayout v12_6 = v12_3.clType1;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_6, "clType1");
            android.widget.ImageView v5_2 = this.F;
            if (v5_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_2 = 0;
            }
            android.widget.ImageView v5_3 = v5_2.ivType1;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "ivType1");
            this.a0(v12_6, v5_3, 1);
            androidx.constraintlayout.widget.ConstraintLayout v12_7 = this.F;
            if (v12_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_7 = 0;
            }
            androidx.constraintlayout.widget.ConstraintLayout v12_8 = v12_7.clType2;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_8, "clType2");
            android.widget.ImageView v3_2 = this.F;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_2 = 0;
            }
            android.widget.ImageView v3_3 = v3_2.ivType2;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "ivType2");
            this.a0(v12_8, v3_3, 0);
            androidx.constraintlayout.widget.ConstraintLayout v12_9 = this.F;
            if (v12_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_9 = 0;
            }
            androidx.constraintlayout.widget.ConstraintLayout v12_10 = v12_9.clType3;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_10, "clType3");
            android.widget.ImageView v1_3 = this.F;
            if (v1_3 != null) {
                v8 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.ImageView v1_4 = v8.ivType3;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "ivType3");
            this.a0(v12_10, v1_4, 0);
            return;
        } else {
            if (p12 == 1) {
                androidx.constraintlayout.widget.ConstraintLayout v12_11 = this.F;
                if (v12_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v12_11 = 0;
                }
                androidx.constraintlayout.widget.ConstraintLayout v12_12 = v12_11.clType1;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_12, "clType1");
                android.widget.ImageView v5_4 = this.F;
                if (v5_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_4 = 0;
                }
                android.widget.ImageView v5_6 = v5_4.ivType1;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "ivType1");
                this.a0(v12_12, v5_6, 0);
                androidx.constraintlayout.widget.ConstraintLayout v12_13 = this.F;
                if (v12_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v12_13 = 0;
                }
                androidx.constraintlayout.widget.ConstraintLayout v12_14 = v12_13.clType2;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_14, "clType2");
                android.widget.ImageView v3_5 = this.F;
                if (v3_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_5 = 0;
                }
                android.widget.ImageView v3_6 = v3_5.ivType2;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "ivType2");
                this.a0(v12_14, v3_6, 1);
                androidx.constraintlayout.widget.ConstraintLayout v12_15 = this.F;
                if (v12_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v12_15 = 0;
                }
                androidx.constraintlayout.widget.ConstraintLayout v12_16 = v12_15.clType3;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_16, "clType3");
                android.widget.ImageView v1_5 = this.F;
                if (v1_5 != null) {
                    v8 = v1_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.widget.ImageView v1_6 = v8.ivType3;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "ivType3");
                this.a0(v12_16, v1_6, 0);
                return;
            } else {
                if (p12 == 2) {
                    androidx.constraintlayout.widget.ConstraintLayout v12_17 = this.F;
                    if (v12_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_17 = 0;
                    }
                    androidx.constraintlayout.widget.ConstraintLayout v12_18 = v12_17.clType1;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_18, "clType1");
                    android.widget.ImageView v5_0 = this.F;
                    if (v5_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_0 = 0;
                    }
                    android.widget.ImageView v5_1 = v5_0.ivType1;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "ivType1");
                    this.a0(v12_18, v5_1, 0);
                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = this.F;
                    if (v12_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_1 = 0;
                    }
                    androidx.constraintlayout.widget.ConstraintLayout v12_2 = v12_1.clType2;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "clType2");
                    android.widget.ImageView v3_0 = this.F;
                    if (v3_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_0 = 0;
                    }
                    android.widget.ImageView v3_1 = v3_0.ivType2;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "ivType2");
                    this.a0(v12_2, v3_1, 0);
                    androidx.constraintlayout.widget.ConstraintLayout v12_4 = this.F;
                    if (v12_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v12_4 = 0;
                    }
                    androidx.constraintlayout.widget.ConstraintLayout v12_5 = v12_4.clType3;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_5, "clType3");
                    android.widget.ImageView v1_0 = this.F;
                    if (v1_0 != null) {
                        v8 = v1_0;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    android.widget.ImageView v1_1 = v8.ivType3;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "ivType3");
                    this.a0(v12_5, v1_1, 1);
                    return;
                } else {
                    this.S(0);
                    return;
                }
            }
        }
    }

    private final void T()
    {
        android.widget.ImageView v0_0 = this.F;
        com.yunke.home.ui.liveStream.quicklive.w v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clType1.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.s(this));
        android.widget.ImageView v0_1 = this.F;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clType2.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.t(this));
        android.widget.ImageView v0_3 = this.F;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clType3.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.u(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.v(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.w(this));
        return;
    }

    public static final void U(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.F;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        if (!v1_2.clType1.isSelected()) {
            p0.S(0);
            return;
        } else {
            return;
        }
    }

    public static final void V(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.F;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        if (!v1_2.clType2.isSelected()) {
            p0.S(1);
            return;
        } else {
            return;
        }
    }

    public static final void W(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.F;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        if (!v1_2.clType3.isSelected()) {
            p0.S(2);
            return;
        } else {
            return;
        }
    }

    public static final void X(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.D.invoke(Integer.valueOf(p1.E));
        p1.p();
        return;
    }

    public static final void Y(com.yunke.home.ui.liveStream.quicklive.ChooseThreeTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    private final void Z()
    {
        android.widget.TextView v0_0 = this.F;
        com.yunke.home.databinding.DialogChooseThreeTypeBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText(this.w);
        android.widget.TextView v0_1 = this.F;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvType1.setText(this.x);
        android.widget.TextView v0_3 = this.F;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvType2.setText(this.y);
        android.widget.TextView v0_5 = this.F;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvType3.setText(this.z);
        android.widget.TextView v0_7 = this.F;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvTypeDesc1.setText(this.A);
        android.widget.TextView v0_9 = this.F;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvTypeDesc2.setText(this.B);
        android.widget.TextView v0_11 = this.F;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvTypeDesc3.setText(this.C);
        android.widget.TextView v0_13 = this.F;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        int v3_8;
        int v3_6 = this.A;
        int v4 = 8;
        if ((v3_6 != 0) && (v3_6.length() != 0)) {
            v3_8 = 0;
        } else {
            v3_8 = 8;
        }
        v0_13.tvTypeDesc1.setVisibility(v3_8);
        android.widget.TextView v0_16 = this.F;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        int v3_12;
        int v3_10 = this.B;
        if ((v3_10 != 0) && (v3_10.length() != 0)) {
            v3_12 = 0;
        } else {
            v3_12 = 8;
        }
        v0_16.tvTypeDesc2.setVisibility(v3_12);
        android.widget.TextView v0_18 = this.F;
        if (v0_18 != null) {
            v1 = v0_18;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v6_1 = this.C;
        if ((v6_1 != 0) && (v6_1.length() != 0)) {
            v4 = 0;
        }
        v1.tvTypeDesc3.setVisibility(v4);
        return;
    }

    private final void a0(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, boolean p3)
    {
        p1.setSelected(p3);
        p2.setSelected(p3);
        return;
    }

    public void D()
    {
        super.D();
        int v0_3 = com.yunke.home.databinding.DialogChooseThreeTypeBinding.bind(this.findViewById(com.yunke.home.R$id.root));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "bind(...)");
        this.F = v0_3;
        this.Z();
        this.T();
        this.S(this.E);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_three_type;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
