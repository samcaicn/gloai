package com.yunke.home.ui.dialog;
public final class ChooseTwoItemDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.ui.dialog.ChooseTwoItemDialog$a A;
    public int B;
    public android.widget.TextView C;
    public android.widget.TextView D;
    public android.widget.TextView E;
    public android.widget.TextView F;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public ChooseTwoItemDialog(android.content.Context p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "option1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "option2");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.y = p5;
        super.z = p6;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ChooseTwoItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseTwoItemDialog.T(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.ChooseTwoItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseTwoItemDialog.W(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.ChooseTwoItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseTwoItemDialog.V(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.dialog.ChooseTwoItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseTwoItemDialog.U(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.dialog.ChooseTwoItemDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseTwoItemDialog.S(p0, p1);
        return;
    }

    public static final void S(com.yunke.home.ui.dialog.ChooseTwoItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseTwoItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(2);
        }
        p1.p();
        return;
    }

    public static final void T(com.yunke.home.ui.dialog.ChooseTwoItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseTwoItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(0);
        }
        p1.p();
        return;
    }

    public static final void U(com.yunke.home.ui.dialog.ChooseTwoItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseTwoItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(1);
        }
        p1.p();
        return;
    }

    public static final void V(com.yunke.home.ui.dialog.ChooseTwoItemDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseTwoItemDialog$a v2_1 = p1.A;
        if (v2_1 != null) {
            v2_1.a(p1.B);
        }
        p1.p();
        return;
    }

    public static final void W(com.yunke.home.ui.dialog.ChooseTwoItemDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.ui.dialog.b0 v0_11 = this.findViewById(com.yunke.home.R$id.tv_title);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "findViewById(...)");
        this.C = ((android.widget.TextView) v0_11);
        com.yunke.home.ui.dialog.b0 v0_1 = this.findViewById(com.yunke.home.R$id.ctv_by_front);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "findViewById(...)");
        this.D = ((android.widget.TextView) v0_1);
        com.yunke.home.ui.dialog.b0 v0_4 = this.findViewById(com.yunke.home.R$id.ctv_by_background);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "findViewById(...)");
        this.E = ((android.widget.TextView) v0_4);
        com.yunke.home.ui.dialog.b0 v0_7 = this.findViewById(com.yunke.home.R$id.ctv_by_third);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "findViewById(...)");
        this.F = ((android.widget.TextView) v0_7);
        com.yunke.home.ui.dialog.b0 v0_9 = this.C;
        com.yunke.home.ui.dialog.b0 v1_0 = 0;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            v0_9 = 0;
        }
        v0_9.setText(this.w);
        com.yunke.home.ui.dialog.b0 v0_12 = this.D;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            v0_12 = 0;
        }
        v0_12.setText(this.x);
        com.yunke.home.ui.dialog.b0 v0_13 = this.E;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
            v0_13 = 0;
        }
        v0_13.setText(this.y);
        com.yunke.home.ui.dialog.b0 v0_14 = this.z;
        if ((v0_14 != null) && (v0_14.length() != 0)) {
            com.yunke.home.ui.dialog.b0 v0_16 = this.F;
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByThird");
                v0_16 = 0;
            }
            v0_16.setVisibility(0);
            com.yunke.home.ui.dialog.b0 v0_18 = this.F;
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByThird");
                v0_18 = 0;
            }
            v0_18.setText(this.z);
            com.yunke.home.ui.dialog.b0 v0_19 = this.F;
            if (v0_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByThird");
                v0_19 = 0;
            }
            v0_19.setOnClickListener(new com.yunke.home.ui.dialog.x(this));
        }
        com.yunke.home.ui.dialog.b0 v0_20 = this.D;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByFront");
            v0_20 = 0;
        }
        v0_20.setOnClickListener(new com.yunke.home.ui.dialog.y(this));
        com.yunke.home.ui.dialog.b0 v0_22 = this.E;
        if (v0_22 != null) {
            v1_0 = v0_22;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvByBackground");
        }
        v1_0.setOnClickListener(new com.yunke.home.ui.dialog.z(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.dialog.a0(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.dialog.b0(this));
        return;
    }

    public final com.yunke.home.ui.dialog.ChooseTwoItemDialog X(com.yunke.home.ui.dialog.ChooseTwoItemDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.A = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_two_item_setting;
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(int p1)
    {
        this.B = p1;
        return;
    }
}
