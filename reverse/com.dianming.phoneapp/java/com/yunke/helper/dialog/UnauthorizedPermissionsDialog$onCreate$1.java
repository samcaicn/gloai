package com.yunke.helper.dialog;
public final class UnauthorizedPermissionsDialog$onCreate$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.dialog.UnauthorizedPermissionsDialog a;

    UnauthorizedPermissionsDialog$onCreate$1(com.yunke.helper.dialog.UnauthorizedPermissionsDialog p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        if (!com.yunke.helper.utils.k.d(com.yunke.helper.dialog.UnauthorizedPermissionsDialog.X(this.a))) {
            com.yunke.common.i.c().d("-2");
            return;
        } else {
            com.yunke.helper.dialog.UnauthorizedPermissionsDialog.W(this.a).finish();
            return;
        }
    }

    public void onTitleRightClick(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "v");
        return;
    }
}
