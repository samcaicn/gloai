package com.yunke.home.ui.remotescript.cloud;
public final class ScriptCategoryManageFragment$c implements com.yunke.home.ui.dialog.AddGroupDialog$a {
    public final synthetic com.yunke.home.ui.dialog.AddGroupDialog a;
    public final synthetic com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment b;

    public ScriptCategoryManageFragment$c(com.yunke.home.ui.dialog.AddGroupDialog p1, com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "name");
        this.a.p();
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel.j(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment.J(this.b), p7, 0, 0, 6, 0);
        return;
    }
}
