package com.yunke.helper.dialog;
public final class DeleteDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int C = 8;
    private final String A;
    private com.yunke.helper.dialog.DeleteDialog$OnClickListener B;
    private final String y;
    private final String z;

    static DeleteDialog()
    {
        return;
    }

    public DeleteDialog(android.app.Activity p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "rightBtn");
        super(p2);
        super.y = p3;
        super.z = p4;
        super.A = p5;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.DeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.DeleteDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.DeleteDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.DeleteDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.DeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.DeleteDialog$OnClickListener v1_1 = p0.B;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.DeleteDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.DeleteDialog$OnClickListener v1_1 = p0.B;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131366050)).setText(this.y);
        ((android.widget.TextView) this.findViewById(2131365517)).setText(this.z);
        android.widget.TextView v0_4 = ((android.widget.TextView) this.findViewById(2131365649));
        v0_4.setText(this.A);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.A, "删除")) {
            v0_4.setTextColor(this.getResources().getColor(2131100605));
        } else {
            v0_4.setTextColor(this.getResources().getColor(2131099913));
        }
        v0_4.setOnClickListener(new com.yunke.helper.dialog.m0(this));
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.n0(this));
        return;
    }

    public final com.yunke.helper.dialog.DeleteDialog a0(com.yunke.helper.dialog.DeleteDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.B = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559120;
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
