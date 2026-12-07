package com.yunke.common.dialog;
public final class DialogCommonText extends com.lxj.xpopup.core.CenterPopupView {
    private final String A;
    private final String B;
    private final Integer C;
    private final Integer D;
    private final boolean E;
    private final boolean F;
    private final com.yunke.common.dialog.DialogCommonText$CommonTextCancelListener G;
    private final com.yunke.common.dialog.DialogCommonText$CommonTextConfirmListener H;
    private com.yunke.common.databinding.DialogCommonTextBinding I;
    private final android.view.View$OnClickListener J;
    private final String y;
    private final String z;

    public DialogCommonText(android.content.Context p2, String p3, String p4, String p5, String p6, Integer p7, Integer p8, boolean p9, boolean p10, com.yunke.common.dialog.DialogCommonText$CommonTextCancelListener p11, com.yunke.common.dialog.DialogCommonText$CommonTextConfirmListener p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "cancelText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "confirmText");
        super(p2);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        super.B = p6;
        super.C = p7;
        super.D = p8;
        super.E = p9;
        super.F = p10;
        super.G = p11;
        super.H = p12;
        super.J = new com.yunke.common.dialog.a(super);
        return;
    }

    public synthetic DialogCommonText(android.content.Context p3, String p4, String p5, String p6, String p7, Integer p8, Integer p9, boolean p10, boolean p11, com.yunke.common.dialog.DialogCommonText$CommonTextCancelListener p12, com.yunke.common.dialog.DialogCommonText$CommonTextConfirmListener p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 2) != 0) {
            p4 = "";
        }
        if ((p14 & 4) != 0) {
            p5 = "";
        }
        if ((p14 & 8) != 0) {
            p6 = "";
        }
        if ((p14 & 16) != 0) {
            p7 = "";
        }
        if ((p14 & 32) != 0) {
            p8 = 0;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        com.yunke.common.dialog.DialogCommonText$CommonTextConfirmListener v14_2;
        if ((p14 & 1024) == 0) {
            v14_2 = p13;
        } else {
            v14_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, v14_2);
        return;
    }

    public static synthetic void W(com.yunke.common.dialog.DialogCommonText p0, android.view.View p1)
    {
        com.yunke.common.dialog.DialogCommonText.X(p0, p1);
        return;
    }

    private static final void X(com.yunke.common.dialog.DialogCommonText p4, android.view.View p5)
    {
        int v5_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        p4.t();
        int v0_1 = 0;
        if (p5 == 0) {
            v5_2 = 0;
        } else {
            v5_2 = Integer.valueOf(p5.getId());
        }
        com.yunke.common.databinding.DialogCommonTextBinding v1_0 = p4.I;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.common.databinding.DialogCommonTextBinding v1_2 = v1_0.tvDialogCommonCancel.getId();
        if ((v5_2 == 0) || (v5_2.intValue() != v1_2)) {
            com.yunke.common.databinding.DialogCommonTextBinding v1_3 = p4.I;
            if (v1_3 != null) {
                v0_1 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            int v0_3 = v0_1.tvDialogCommonConfirm.getId();
            if ((v5_2 != 0) && (v5_2.intValue() == v0_3)) {
                com.yunke.common.dialog.DialogCommonText$CommonTextConfirmListener v4_2 = p4.H;
                if (v4_2 != null) {
                    v4_2.a();
                }
            }
        } else {
            com.yunke.common.dialog.DialogCommonText$CommonTextConfirmListener v4_1 = p4.G;
            if (v4_1 != null) {
                v4_1.onCancel();
                return;
            }
        }
        return;
    }

    protected void J()
    {
        super.J();
        android.widget.TextView v0_17 = com.yunke.common.databinding.DialogCommonTextBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "bind(popupImplView)");
        this.I = v0_17;
        android.view.View$OnClickListener v1_0 = 0;
        if (this.y.length() > 0) {
            android.widget.TextView v0_7 = this.I;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            v0_7.tvDialogCommonTitle.setText(this.y);
        }
        if (this.z.length() > 0) {
            android.widget.TextView v0_12 = this.I;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.tvDialogCommonContent.setText(this.z);
        }
        if (this.A.length() > 0) {
            android.widget.TextView v0_16 = this.I;
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            v0_16.tvDialogCommonCancel.setText(this.A);
        }
        if (this.C != null) {
            android.widget.TextView v0_20 = this.I;
            if (v0_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_20 = 0;
            }
            v0_20.tvDialogCommonCancel.setTextColor(this.C.intValue());
        }
        if (this.D != null) {
            android.widget.TextView v0_23 = this.I;
            if (v0_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_23 = 0;
            }
            v0_23.tvDialogCommonConfirm.setTextColor(this.D.intValue());
        }
        if (this.B.length() > 0) {
            android.widget.TextView v0_27 = this.I;
            if (v0_27 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_27 = 0;
            }
            v0_27.tvDialogCommonConfirm.setText(this.B);
        }
        android.widget.TextView v0_29 = this.I;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        android.view.View$OnClickListener v3_11;
        int v4 = 0;
        if (!this.E) {
            v3_11 = 0;
        } else {
            v3_11 = 8;
        }
        v0_29.tvDialogCommonContent.setVisibility(v3_11);
        android.widget.TextView v0_32 = this.I;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        android.view.View$OnClickListener v3_13;
        if (!this.F) {
            v3_13 = 0;
        } else {
            v3_13 = 8;
        }
        v0_32.tvDialogCommonCancel.setVisibility(v3_13);
        android.widget.TextView v0_1 = this.I;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        if (this.F) {
            v4 = 8;
        }
        v0_1.lineDialogCommonVertical.setVisibility(v4);
        android.widget.TextView v0_3 = this.I;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvDialogCommonCancel.setOnClickListener(this.J);
        android.widget.TextView v0_5 = this.I;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvDialogCommonConfirm.setOnClickListener(this.J);
        return;
    }

    protected int getImplLayoutId()
    {
        return com.yunke.common.R$layout.dialog_common_text;
    }
}
