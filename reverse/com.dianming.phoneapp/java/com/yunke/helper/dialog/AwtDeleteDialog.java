package com.yunke.helper.dialog;
public final class AwtDeleteDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.AwtDeleteDialog$OnClickListener y;

    static AwtDeleteDialog()
    {
        return;
    }

    public AwtDeleteDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AwtDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AwtDeleteDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AwtDeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AwtDeleteDialog.Z(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.AwtDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.AwtDeleteDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.AwtDeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.AwtDeleteDialog$OnClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365801)).setOnClickListener(new com.yunke.helper.dialog.w(this));
        ((android.widget.TextView) this.findViewById(2131365468)).setOnClickListener(new com.yunke.helper.dialog.x(this));
        return;
    }

    public final com.yunke.helper.dialog.AwtDeleteDialog a0(com.yunke.helper.dialog.AwtDeleteDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559086;
    }

    protected int getMaxWidth()
    {
        return -1;
    }
}
