package com.yunke.home.ui.dialog;
public final class CommonAlignLeftDialog extends com.lxj.xpopup.core.CenterPopupView {
    public final boolean A;
    public final String B;
    public final String C;
    public final j4.l D;
    public final j4.l E;
    public final boolean F;
    public com.yunke.home.databinding.DialogCommonLeftBinding G;
    public final String y;
    public final String z;

    public CommonAlignLeftDialog(android.content.Context p2, String p3, String p4, boolean p5, String p6, String p7, j4.l p8, j4.l p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "cancelText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "confirmText");
        super(p2);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        super.B = p6;
        super.C = p7;
        super.D = p8;
        super.E = p9;
        super.F = p10;
        return;
    }

    public synthetic CommonAlignLeftDialog(android.content.Context p3, String p4, String p5, boolean p6, String p7, String p8, j4.l p9, j4.l p10, boolean p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 8) != 0) {
            p6 = 1;
        }
        if ((p12 & 16) != 0) {
            p7 = p3.getString(com.yunke.home.R$string.text_cancel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p7, "getString(...)");
        }
        if ((p12 & 32) != 0) {
            p8 = p3.getString(com.yunke.home.R$string.text_ok);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p8, "getString(...)");
        }
        if ((p12 & 64) != 0) {
            p9 = 0;
        }
        if ((p12 & 128) != 0) {
            p10 = 0;
        }
        if ((p12 & 256) != 0) {
            p11 = 1;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.CommonAlignLeftDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.CommonAlignLeftDialog.Q(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.dialog.CommonAlignLeftDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.CommonAlignLeftDialog.R(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.CommonAlignLeftDialog p0, android.view.View p1)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.E;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_1.invoke(p0);
            v1_2 = kotlin.l.a;
        }
        if (v1_2 == 0) {
            p0.p();
        }
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.CommonAlignLeftDialog p0, android.view.View p1)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.D;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_1.invoke(p0);
            v1_2 = kotlin.l.a;
        }
        if (v1_2 == 0) {
            p0.p();
        }
        return;
    }

    public void D()
    {
        super.D();
        com.lihang.ShadowLayout v0_0 = com.yunke.home.databinding.DialogCommonLeftBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "bind(...)");
        this.G = v0_0;
        com.yunke.home.ui.dialog.e0 v1_1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.lihang.ShadowLayout v0_1 = v0_0.ivTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "ivTitle");
        x.c.s(v0_1, this.F);
        com.lihang.ShadowLayout v0_2 = this.G;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvRemind.setText(this.y);
        com.lihang.ShadowLayout v0_5 = this.G;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvMessage.setText(this.z);
        com.lihang.ShadowLayout v0_7 = this.G;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvCancel.setText(this.B);
        com.lihang.ShadowLayout v0_9 = this.G;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvConfirm.setText(this.C);
        com.lihang.ShadowLayout v0_11 = this.G;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        com.lihang.ShadowLayout v0_12 = v0_11.slCancel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "slCancel");
        x.c.s(v0_12, this.A);
        com.lihang.ShadowLayout v0_13 = this.G;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.slOk.setOnClickListener(new com.yunke.home.ui.dialog.d0(this));
        com.lihang.ShadowLayout v0_15 = this.G;
        if (v0_15 != null) {
            v1_1 = v0_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.slCancel.setOnClickListener(new com.yunke.home.ui.dialog.e0(this));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_common_left;
    }

    public int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
