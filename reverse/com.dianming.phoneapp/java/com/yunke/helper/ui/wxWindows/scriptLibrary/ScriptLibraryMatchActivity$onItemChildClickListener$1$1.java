package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryMatchActivity$onItemChildClickListener$1$1 implements com.yunke.helper.dialog.DeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity a;
    final synthetic int b;

    ScriptLibraryMatchActivity$onItemChildClickListener$1$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.common.net.entity.ScriptLibraryEntity v0_3 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.N(this.a);
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        com.yunke.common.net.entity.ScriptLibraryEntity v0_2 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v0_3.getData().get(this.b));
        com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryMatchViewModel v1_2 = com.yunke.repository.db.AppDB.Companion.get(this.a).getScriptLibraryDao();
        String v2_2 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getNotNullAPPUser().userId");
        String v3_1 = v0_2.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.id");
        v1_2.deleteGroup(v2_2, v3_1);
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryMatchActivity.O(this.a).a(v0_2);
        return;
    }

    public void b()
    {
        return;
    }
}
