package com.yunke.helper.dialog;
public final class OperationCacheDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int A = 8;
    private com.yunke.helper.dialog.OperationCacheDialog$OnClickListener y;
    private String z;

    static OperationCacheDialog()
    {
        return;
    }

    public OperationCacheDialog(android.app.Activity p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.z = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.OperationCacheDialog p0)
    {
        com.yunke.helper.dialog.OperationCacheDialog.b0(p0);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.OperationCacheDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.OperationCacheDialog.c0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.OperationCacheDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.OperationCacheDialog.a0(p0, p1);
        return;
    }

    public static synthetic void Z(com.yunke.helper.dialog.OperationCacheDialog p0)
    {
        com.yunke.helper.dialog.OperationCacheDialog.d0(p0);
        return;
    }

    private static final void a0(com.yunke.helper.dialog.OperationCacheDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.v(new com.yunke.helper.dialog.b2(p0));
        return;
    }

    private static final void b0(com.yunke.helper.dialog.OperationCacheDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.OperationCacheDialog$OnClickListener v1_1 = p1.y;
        if (v1_1 != null) {
            v1_1.b();
        }
        return;
    }

    private static final void c0(com.yunke.helper.dialog.OperationCacheDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.v(new com.yunke.helper.dialog.c2(p0));
        return;
    }

    private static final void d0(com.yunke.helper.dialog.OperationCacheDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.OperationCacheDialog$OnClickListener v1_1 = p1.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.d2(this));
        ((android.widget.TextView) this.findViewById(2131365517)).setText(this.z);
        ((android.widget.TextView) this.findViewById(2131364967)).setOnClickListener(new com.yunke.helper.dialog.e2(this));
        return;
    }

    public final com.yunke.helper.dialog.OperationCacheDialog e0(com.yunke.helper.dialog.OperationCacheDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559124;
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
