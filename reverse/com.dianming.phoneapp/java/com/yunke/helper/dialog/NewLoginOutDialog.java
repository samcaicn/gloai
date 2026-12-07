package com.yunke.helper.dialog;
public final class NewLoginOutDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int x = 8;
    private com.yunke.helper.dialog.NewLoginOutDialog$OnClickListener w;

    static NewLoginOutDialog()
    {
        return;
    }

    public NewLoginOutDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.NewLoginOutDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.NewLoginOutDialog.Y(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.NewLoginOutDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.NewLoginOutDialog.X(p0, p1);
        return;
    }

    private static final void X(com.yunke.helper.dialog.NewLoginOutDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.NewLoginOutDialog$OnClickListener v1_1 = p0.w;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void Y(com.yunke.helper.dialog.NewLoginOutDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365312)).setOnClickListener(new com.yunke.helper.dialog.u1(this));
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.v1(this));
        return;
    }

    public final com.yunke.helper.dialog.NewLoginOutDialog Z(com.yunke.helper.dialog.NewLoginOutDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559121;
    }
}
