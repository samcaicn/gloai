package com.yunke.home.ui.liveStream.quicklive;
public final class ChooseTwoTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final String A;
    public final j4.l B;
    public int C;
    public com.yunke.home.databinding.DialogChooseTwoTypeBinding D;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public ChooseTwoTypeDialog(android.content.Context p2, boolean p3, String p4, String p5, String p6, String p7, String p8, j4.l p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "option1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "option2");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onConfirmCallback");
        super(p2);
        super.w = p4;
        super.x = p5;
        super.y = p6;
        super.z = p7;
        super.A = p8;
        super.B = p9;
        super.C = (p3 ^ 1);
        return;
    }

    public synthetic ChooseTwoTypeDialog(android.content.Context p10, boolean p11, String p12, String p13, String p14, String p15, String p16, j4.l p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 2) != 0) {
            p11 = 1;
        }
        String v6;
        if ((p18 & 32) == 0) {
            v6 = p15;
        } else {
            v6 = 0;
        }
        android.content.Context v1;
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog v0_1;
        String v3;
        String v4;
        String v5;
        j4.l v8;
        String v7;
        if ((p18 & 64) == 0) {
            v7 = p16;
            v0_1 = this;
            v1 = p10;
            v3 = p12;
            v4 = p13;
            v5 = p14;
            v8 = p17;
        } else {
            v7 = 0;
            v1 = p10;
            v3 = p12;
            v4 = p13;
            v5 = p14;
            v8 = p17;
            v0_1 = this;
        }
        v0_1(v1, p11, v3, v4, v5, v6, v7, v8);
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog.V(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog.T(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog.U(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog.S(p0, p1);
        return;
    }

    private final void R(int p5)
    {
        this.C = p5;
        com.yunke.home.databinding.DialogChooseTwoTypeBinding v2 = 0;
        if (p5 == null) {
            androidx.constraintlayout.widget.ConstraintLayout v5_12 = this.D;
            if (v5_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_12 = 0;
            }
            v5_12.clType1.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v5_2 = this.D;
            if (v5_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_2 = 0;
            }
            v5_2.ivType1.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v5_4 = this.D;
            if (v5_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_4 = 0;
            }
            v5_4.clType2.setSelected(0);
            android.widget.ImageView v4_1 = this.D;
            if (v4_1 != null) {
                v2 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.ivType2.setSelected(0);
            return;
        } else {
            if (p5 == 1) {
                androidx.constraintlayout.widget.ConstraintLayout v5_6 = this.D;
                if (v5_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_6 = 0;
                }
                v5_6.clType1.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v5_8 = this.D;
                if (v5_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_8 = 0;
                }
                v5_8.ivType1.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v5_10 = this.D;
                if (v5_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_10 = 0;
                }
                v5_10.clType2.setSelected(1);
                android.widget.ImageView v4_3 = this.D;
                if (v4_3 != null) {
                    v2 = v4_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.ivType2.setSelected(1);
                return;
            } else {
                return;
            }
        }
    }

    public static final void S(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.D;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        if (!v1_2.clType1.isSelected()) {
            p0.R(0);
            return;
        } else {
            return;
        }
    }

    public static final void T(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_2 = p0.D;
        if (v1_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        if (!v1_2.clType2.isSelected()) {
            p0.R(1);
            return;
        } else {
            return;
        }
    }

    public static final void U(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.B.invoke(Integer.valueOf(p1.C));
        p1.p();
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.quicklive.ChooseTwoTypeDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        int v0_2 = com.yunke.home.databinding.DialogChooseTwoTypeBinding.bind(this.findViewById(com.yunke.home.R$id.root));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "bind(...)");
        this.D = v0_2;
        com.yunke.home.ui.liveStream.quicklive.g0 v1_2 = 0;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvTitle.setText(this.w);
        int v0_4 = this.D;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvType1.setText(this.x);
        int v0_6 = this.D;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvType2.setText(this.y);
        int v0_9 = this.D;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvTypeDesc1.setText(this.z);
        int v0_11 = this.D;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvTypeDesc2.setText(this.A);
        int v0_13 = this.D;
        if (v0_13 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.d0 v3_7;
        com.yunke.home.ui.liveStream.quicklive.d0 v3_5 = this.z;
        int v4 = 8;
        if ((v3_5 != null) && (v3_5.length() != 0)) {
            v3_7 = 0;
        } else {
            v3_7 = 8;
        }
        v0_13.tvTypeDesc1.setVisibility(v3_7);
        int v0_15 = this.D;
        if (v0_15 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.d0 v3_8 = this.A;
        if ((v3_8 != null) && (v3_8.length() != 0)) {
            v4 = 0;
        }
        v0_15.tvTypeDesc2.setVisibility(v4);
        int v0_17 = this.D;
        if (v0_17 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.clType1.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.d0(this));
        int v0_19 = this.D;
        if (v0_19 != 0) {
            v1_2 = v0_19;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_2.clType2.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.e0(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.f0(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.g0(this));
        this.R(this.C);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_two_type;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
