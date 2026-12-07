package com.yunke.helper.dialog;
public final class UnauthorizedPermissionsDialog extends com.lxj.xpopup.impl.FullScreenPopupView {
    public static final int C = 8;
    private android.app.Activity B;

    static UnauthorizedPermissionsDialog()
    {
        return;
    }

    public UnauthorizedPermissionsDialog(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.B = p2;
        return;
    }

    public static final synthetic android.app.Activity W(com.yunke.helper.dialog.UnauthorizedPermissionsDialog p0)
    {
        return p0.getActivity();
    }

    public static final synthetic android.app.Activity X(com.yunke.helper.dialog.UnauthorizedPermissionsDialog p0)
    {
        return p0.B;
    }

    protected void J()
    {
        super.J();
        com.yunke.view.TitlebarUI v0_2 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364887));
        v0_2.a(this.B, "暂无权限");
        v0_2.setTitleClickListener(new com.yunke.helper.dialog.UnauthorizedPermissionsDialog$onCreate$1(this));
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559145;
    }
}
