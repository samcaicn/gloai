package com.yunke.helper.ui.wxWindows.scriptLibrary.fragment;
public final class ScriptLibraryFragment$onItemChildClickListener$1$1 implements com.yunke.helper.dialog.DeleteDialog$OnClickListener {
    final synthetic com.yunke.common.net.entity.ScriptLibraryEntity a;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment b;

    ScriptLibraryFragment$onItemChildClickListener$1$1(com.yunke.common.net.entity.ScriptLibraryEntity p1, com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.common.net.entity.ScriptLibraryEntity v0 = this.a;
        String v2_3 = this.b.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext()");
        com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryViewModel v1_1 = com.yunke.repository.db.AppDB.Companion.get(v2_3).getScriptLibraryDao();
        String v2_1 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getNotNullAPPUser().userId");
        String v3_1 = v0.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.id");
        v1_1.deleteGroup(v2_1, v3_1);
        com.yunke.helper.ui.wxWindows.scriptLibrary.fragment.ScriptLibraryFragment.r(this.b).h(v0);
        return;
    }

    public void b()
    {
        return;
    }
}
