package com.yunke.helper.dialog;
public final class SelectorTimeDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int C = 8;
    private int A;
    private int B;
    private com.yunke.helper.dialog.SelectorTimeDialog$OnDismissListener y;
    private final android.app.Activity z;

    static SelectorTimeDialog()
    {
        return;
    }

    public SelectorTimeDialog(android.app.Activity p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = p2;
        super.A = p3;
        super.B = p4;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.SelectorTimeDialog p0, android.widget.EditText p1, android.widget.EditText p2, android.view.View p3)
    {
        com.yunke.helper.dialog.SelectorTimeDialog.X(p0, p1, p2, p3);
        return;
    }

    private static final void X(com.yunke.helper.dialog.SelectorTimeDialog p0, android.widget.EditText p1, android.widget.EditText p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.SelectorTimeDialog$OnDismissListener v3_1 = p0.y;
        if ((v3_1 != null) && (v3_1 != null)) {
            v3_1.a(p1.getText().toString(), p2.getText().toString());
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        android.widget.EditText v0_2 = ((android.widget.EditText) this.findViewById(2131362943));
        android.widget.EditText v1_2 = ((android.widget.EditText) this.findViewById(2131362944));
        v0_2.setText(String.valueOf(this.A));
        v1_2.setText(String.valueOf(this.B));
        ((android.widget.TextView) this.findViewById(2131362909)).setOnClickListener(new com.yunke.helper.dialog.c3(this, v0_2, v1_2));
        return;
    }

    public final com.yunke.helper.dialog.SelectorTimeDialog Y(com.yunke.helper.dialog.SelectorTimeDialog$OnDismissListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559137;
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
