package com.yunke.home.ui.remotescript.cloud;
public final class ScriptCategoryManageFragment$e implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment a;
    public final synthetic com.yunke.home.model.response.ScriptCategory b;

    public ScriptCategoryManageFragment$e(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p1, com.yunke.home.model.response.ScriptCategory p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment.J(this.a).i(p3, Integer.valueOf(this.b.getId()), this.b.getSort());
        return;
    }
}
