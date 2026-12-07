package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryGroupSettingActivity$onItemChildClickListener$1$1 implements com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity a;
    final synthetic int b;

    ScriptLibraryGroupSettingActivity$onItemChildClickListener$1$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.L(this.a);
        int v1_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.K(this.a);
        if (v1_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_1.a(((com.yunke.common.net.entity.ScriptGroupNameEntity) v1_5.getData().get(this.b)).getId());
        return;
    }

    public void b()
    {
        return;
    }
}
