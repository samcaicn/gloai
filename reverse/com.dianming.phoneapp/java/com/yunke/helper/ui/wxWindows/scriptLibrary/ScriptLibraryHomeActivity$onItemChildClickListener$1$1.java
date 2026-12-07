package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryHomeActivity$onItemChildClickListener$1$1 implements com.yunke.helper.dialog.DeleteDialog$OnClickListener {
    final synthetic com.yunke.common.net.entity.ScriptLibraryEntity a;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity b;

    ScriptLibraryHomeActivity$onItemChildClickListener$1$1(com.yunke.common.net.entity.ScriptLibraryEntity p1, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.common.net.entity.ScriptLibraryEntity v0 = this.a;
        com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel v1_4 = com.yunke.repository.db.AppDB.Companion.get(this.b).getScriptLibraryDao();
        String v2_2 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getNotNullAPPUser().userId");
        String v3_1 = v0.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.id");
        v1_4.deleteGroup(v2_2, v3_1);
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.b).h(v0);
        return;
    }

    public void b()
    {
        return;
    }
}
