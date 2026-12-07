package com.yunke.helper.dialog;
public final class AiDefaultDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int D = 8;
    private String A;
    private String B;
    private com.yunke.helper.dialog.AiDefaultDialog$OnClickListener C;
    private String y;
    private String z;

    static AiDefaultDialog()
    {
        return;
    }

    public AiDefaultDialog(android.content.Context p2, String p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "leftBtn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "rightBtn");
        super(p2);
        super.y = p4;
        super.z = p3;
        super.A = p5;
        super.B = p6;
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.AiDefaultDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiDefaultDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.AiDefaultDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.AiDefaultDialog.Z(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.AiDefaultDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.AiDefaultDialog$OnClickListener v1_1 = p0.C;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.AiDefaultDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.AiDefaultDialog$OnClickListener v1_1 = p0.C;
        if (v1_1 != null) {
            v1_1.b();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365517)).setText(this.y);
        ((android.widget.TextView) this.findViewById(2131366050)).setText(this.z);
        ((android.widget.TextView) this.findViewById(2131365468)).setText(this.A);
        ((android.widget.TextView) this.findViewById(2131365801)).setText(this.B);
        ((com.lihang.ShadowLayout) this.findViewById(2131364613)).setOnClickListener(new com.yunke.helper.dialog.j(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364635)).setOnClickListener(new com.yunke.helper.dialog.k(this));
        return;
    }

    public final com.yunke.helper.dialog.AiDefaultDialog a0(com.yunke.helper.dialog.AiDefaultDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.C = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559082;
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
