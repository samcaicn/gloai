package com.yunke.helper.dialog;
public final class TiktokKjDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.TiktokKjDialog$OnViewClickListener y;

    static TiktokKjDialog()
    {
        return;
    }

    public TiktokKjDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.TiktokKjDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.TiktokKjDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.TiktokKjDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.TiktokKjDialog.Z(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.TiktokKjDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.TiktokKjDialog$OnViewClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.onClick();
        }
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.TiktokKjDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.TiktokKjDialog$OnViewClickListener v1_1 = p0.y;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((com.lihang.ShadowLayout) this.findViewById(2131364635)).setOnClickListener(new com.yunke.helper.dialog.l3(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364613)).setOnClickListener(new com.yunke.helper.dialog.m3(this));
        ((android.widget.TextView) this.findViewById(2131365525)).setText(android.text.Html.fromHtml("<font color=\'#3184FF\'><b>*  </b></font>若添加失败，请前往系统设置，为微小助打开<font color=\'#3184FF\'><b>\'添加桌面快捷方式\'</b></font>的权限", 0));
        return;
    }

    public final com.yunke.helper.dialog.TiktokKjDialog a0(com.yunke.helper.dialog.TiktokKjDialog$OnViewClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559144;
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
