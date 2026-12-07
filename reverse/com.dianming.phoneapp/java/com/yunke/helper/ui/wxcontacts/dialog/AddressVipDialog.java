package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressVipDialog extends com.lxj.xpopup.core.CenterPopupView {
    public static final int z = 8;
    private final android.app.Activity y;

    static AddressVipDialog()
    {
        return;
    }

    public AddressVipDialog(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = p2;
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.wxcontacts.dialog.AddressVipDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressVipDialog.Z(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.wxcontacts.dialog.AddressVipDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressVipDialog.Y(p0, p1);
        return;
    }

    private static final void Y(com.yunke.helper.ui.wxcontacts.dialog.AddressVipDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        p3.getContext().startActivity(new android.content.Intent(p3.getContext(), com.yunke.helper.ui.web.PayVipWebView));
        p3.t();
        return;
    }

    private static final void Z(com.yunke.helper.ui.wxcontacts.dialog.AddressVipDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.ui.BrowserUtil.d(p0.y);
        p0.t();
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131364097)).setVisibility(8);
        ((android.widget.TextView) this.findViewById(2131365662)).setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.r(this));
        ((android.widget.TextView) this.findViewById(2131366103)).setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.s(this));
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131560564;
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
