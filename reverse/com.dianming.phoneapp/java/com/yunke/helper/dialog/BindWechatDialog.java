package com.yunke.helper.dialog;
public final class BindWechatDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private com.yunke.helper.dialog.BindWechatDialog$OnClickListener y;

    static BindWechatDialog()
    {
        return;
    }

    public BindWechatDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.BindWechatDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.BindWechatDialog.Y(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.BindWechatDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.BindWechatDialog.Z(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.dialog.BindWechatDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void Z(com.yunke.helper.dialog.BindWechatDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.getContext().startActivity(new android.content.Intent(p3.getContext(), com.yunke.login.BindWechatActivity));
        p3.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.ImageView) this.findViewById(2131363490)).setOnClickListener(new com.yunke.helper.dialog.d0(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364582)).setOnClickListener(new com.yunke.helper.dialog.e0(this));
        return;
    }

    public final com.yunke.helper.dialog.BindWechatDialog a0(com.yunke.helper.dialog.BindWechatDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559090;
    }
}
