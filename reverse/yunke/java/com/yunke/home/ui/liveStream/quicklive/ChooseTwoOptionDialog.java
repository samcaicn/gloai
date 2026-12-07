package com.yunke.home.ui.liveStream.quicklive;
public final class ChooseTwoOptionDialog extends com.lxj.xpopup.core.BottomPopupView {
    public int A;
    public android.widget.TextView B;
    public android.widget.CheckedTextView C;
    public android.widget.CheckedTextView D;
    public android.widget.ImageView E;
    public android.widget.ImageView F;
    public final String w;
    public final String x;
    public final String y;
    public com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a z;

    public ChooseTwoOptionDialog(android.content.Context p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "option1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "option2");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.y = p5;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog.R(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog.U(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog.T(p0, p1);
        return;
    }

    public static final void R(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_2 = p3.C;
        String v1 = 0;
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            v4_2 = 0;
        }
        if (!v4_2.isChecked()) {
            p3.A = 0;
            int v2_0 = p3.C;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
                v2_0 = 0;
            }
            v2_0.setChecked(1);
            int v2_1 = p3.D;
            if (v2_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
                v2_1 = 0;
            }
            v2_1.setChecked(0);
            int v2_3 = p3.E;
            if (v2_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivFront");
                v2_3 = 0;
            }
            v2_3.setSelected(1);
            String v3_1 = p3.F;
            if (v3_1 != null) {
                v1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivBackground");
            }
            v1.setSelected(0);
            return;
        } else {
            return;
        }
    }

    public static final void S(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        int v5_2 = p4.D;
        String v1 = 0;
        if (v5_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            v5_2 = 0;
        }
        if (!v5_2.isChecked()) {
            p4.A = 1;
            int v2_0 = p4.C;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
                v2_0 = 0;
            }
            v2_0.setChecked(0);
            int v2_2 = p4.D;
            if (v2_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
                v2_2 = 0;
            }
            v2_2.setChecked(1);
            int v0_0 = p4.E;
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivFront");
                v0_0 = 0;
            }
            v0_0.setSelected(0);
            String v4_1 = p4.F;
            if (v4_1 != null) {
                v1 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ivBackground");
            }
            v1.setSelected(1);
            return;
        } else {
            return;
        }
    }

    public static final void T(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a v2_1 = p1.z;
        if (v2_1 != null) {
            v2_1.a(p1.A);
        }
        p1.p();
        return;
    }

    public static final void U(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        int v0_11 = this.findViewById(com.yunke.home.R$id.tv_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "findViewById(...)");
        this.B = ((android.widget.TextView) v0_11);
        int v0_1 = this.findViewById(com.yunke.home.R$id.ctv_by_front);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "findViewById(...)");
        this.C = ((android.widget.CheckedTextView) v0_1);
        int v0_4 = this.findViewById(com.yunke.home.R$id.ctv_by_background);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "findViewById(...)");
        this.D = ((android.widget.CheckedTextView) v0_4);
        int v0_7 = this.findViewById(com.yunke.home.R$id.ivFront);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "findViewById(...)");
        this.E = ((android.widget.ImageView) v0_7);
        int v0_10 = this.findViewById(com.yunke.home.R$id.ivBackground);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "findViewById(...)");
        this.F = ((android.widget.ImageView) v0_10);
        int v0_13 = this.B;
        android.widget.CheckedTextView v1_0 = 0;
        if (v0_13 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            v0_13 = 0;
        }
        v0_13.setText(this.w);
        int v0_15 = this.C;
        if (v0_15 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            v0_15 = 0;
        }
        v0_15.setText(this.x);
        int v0_16 = this.D;
        if (v0_16 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            v0_16 = 0;
        }
        v0_16.setText(this.y);
        int v0_17 = this.C;
        if (v0_17 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            v0_17 = 0;
        }
        v0_17.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.z(this));
        int v0_19 = this.D;
        if (v0_19 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            v0_19 = 0;
        }
        v0_19.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.a0(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.b0(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.c0(this));
        if (this.A != 0) {
            android.widget.CheckedTextView v5_1 = this.D;
            if (v5_1 != null) {
                v1_0 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            }
            v1_0.performClick();
            return;
        } else {
            android.widget.CheckedTextView v5_2 = this.C;
            if (v5_2 != null) {
                v1_0 = v5_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            }
            v1_0.performClick();
            return;
        }
    }

    public final com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog V(com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_two_option_setting;
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(int p1)
    {
        this.A = p1;
        return;
    }
}
