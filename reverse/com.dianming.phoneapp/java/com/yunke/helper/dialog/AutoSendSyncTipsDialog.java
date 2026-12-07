package com.yunke.helper.dialog;
public final class AutoSendSyncTipsDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.AutoSendSyncTipsDialog$OnDismissListener y;

    static AutoSendSyncTipsDialog()
    {
        return;
    }

    public AutoSendSyncTipsDialog(android.app.Activity p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        super(p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AutoSendSyncTipsDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AutoSendSyncTipsDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AutoSendSyncTipsDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AutoSendSyncTipsDialog.Z(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.AutoSendSyncTipsDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.AutoSendSyncTipsDialog$OnDismissListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.AutoSendSyncTipsDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((com.lihang.ShadowLayout) this.findViewById(2131364647)).setOnClickListener(new com.yunke.helper.dialog.u(this));
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.v(this));
        return;
    }

    public final com.yunke.helper.dialog.AutoSendSyncTipsDialog a0(com.yunke.helper.dialog.AutoSendSyncTipsDialog$OnDismissListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559109;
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
