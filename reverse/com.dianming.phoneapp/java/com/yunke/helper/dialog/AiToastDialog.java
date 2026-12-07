package com.yunke.helper.dialog;
public final class AiToastDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private String y;

    static AiToastDialog()
    {
        return;
    }

    public AiToastDialog(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        super(p2);
        super.y = p3;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AiToastDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiToastDialog.X(p0, p1);
        return;
    }

    private static final void X(com.yunke.helper.dialog.AiToastDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365517)).setText(this.y);
        ((com.lihang.ShadowLayout) this.findViewById(2131364582)).setOnClickListener(new com.yunke.helper.dialog.p(this));
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559102;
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
