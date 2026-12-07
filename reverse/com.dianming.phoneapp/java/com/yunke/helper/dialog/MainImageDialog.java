package com.yunke.helper.dialog;
public final class MainImageDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int B = 8;
    private boolean A;
    private com.yunke.helper.dialog.MainImageDialog$OnDismissListener y;
    private final android.app.Activity z;

    static MainImageDialog()
    {
        return;
    }

    public MainImageDialog(android.app.Activity p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = p2;
        super.A = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.MainImageDialog p0)
    {
        com.yunke.helper.dialog.MainImageDialog.Z(p0);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.MainImageDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.MainImageDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.MainImageDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.v(new com.yunke.helper.dialog.f1(p0));
        return;
    }

    private static final void Z(com.yunke.helper.dialog.MainImageDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.MainImageDialog$OnDismissListener v1_1 = p1.y;
        if (v1_1 != null) {
            v1_1.onDismiss();
        }
        return;
    }

    protected void J()
    {
        super.J();
        android.widget.ImageView v0_2 = ((android.widget.ImageView) this.findViewById(2131363351));
        if (!this.A) {
            v0_2.setImageResource(2131231785);
        } else {
            v0_2.setImageResource(2131231652);
        }
        v0_2.setOnClickListener(new com.yunke.helper.dialog.e1(this));
        return;
    }

    public final com.yunke.helper.dialog.MainImageDialog a0(com.yunke.helper.dialog.MainImageDialog$OnDismissListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559116;
    }

    protected int getMaxHeight()
    {
        return super.getMaxHeight();
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
