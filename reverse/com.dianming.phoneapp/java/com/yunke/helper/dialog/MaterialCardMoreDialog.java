package com.yunke.helper.dialog;
public final class MaterialCardMoreDialog extends com.lxj.xpopup.core.HorizontalAttachPopupView {
    public static final int H = 8;
    private com.yunke.helper.dialog.MaterialCardMoreDialog$OnClickListener G;

    static MaterialCardMoreDialog()
    {
        return;
    }

    public MaterialCardMoreDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        super(p2);
        return;
    }

    public static synthetic void b0(com.yunke.helper.dialog.MaterialCardMoreDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MaterialCardMoreDialog.c0(p0, p1);
        return;
    }

    private static final void c0(com.yunke.helper.dialog.MaterialCardMoreDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.MaterialCardMoreDialog$OnClickListener v1_1 = p0.G;
        if (v1_1 != null) {
            v1_1.onDelete();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362348)).setOnClickListener(new com.yunke.helper.dialog.p1(this));
        return;
    }

    public final com.yunke.helper.dialog.MaterialCardMoreDialog d0(com.yunke.helper.dialog.MaterialCardMoreDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.G = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559646;
    }
}
