package com.yunke.helper.dialog;
public final class AiNumbericalDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int A = 8;
    private String y;
    private com.yunke.helper.dialog.AiNumbericalDialog$OnClickListener z;

    static AiNumbericalDialog()
    {
        return;
    }

    public AiNumbericalDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AiNumbericalDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiNumbericalDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AiNumbericalDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiNumbericalDialog.Z(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.AiNumbericalDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        com.yunke.helper.dialog.AiNumbericalDialog$OnClickListener v0_1 = p0.z;
        if (v0_1 != null) {
            v0_1.a();
        }
        return;
    }

    private static final void Z(com.yunke.helper.dialog.AiNumbericalDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        if (!android.text.TextUtils.isEmpty(this.y)) {
            ((android.widget.TextView) this.findViewById(2131365517)).setText(this.y);
        }
        ((android.widget.TextView) this.findViewById(2131366088)).setOnClickListener(new com.yunke.helper.dialog.l(this));
        ((android.widget.TextView) this.findViewById(2131365950)).setOnClickListener(new com.yunke.helper.dialog.m(this));
        return;
    }

    public final com.yunke.helper.dialog.AiNumbericalDialog a0(com.yunke.helper.dialog.AiNumbericalDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559081;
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
