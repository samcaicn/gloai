package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryHomeActivity$initDialog$1 implements com.yunke.helper.dialog.ScriptLibraryGroupDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity a;

    ScriptLibraryHomeActivity$initDialog$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p4)
    {
        android.content.Intent v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.L(this.a);
        if (v0_1 != null) {
            v0_1.t();
        }
        int v4_1;
        android.content.Intent v0_3 = new android.content.Intent(this.a, com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity);
        v0_3.putExtra("identity_type", p4);
        if (p4 != 1) {
            v4_1 = "企业分组管理";
        } else {
            v4_1 = "个人分组管理";
        }
        v0_3.putExtra("title", v4_1);
        int v4_2 = this.a;
        com.demon.core.DeMonActivityResult v1_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v4_2);
        if (v1_2 != null) {
            v1_2.c(v0_3, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity$initDialog$1$onSetting$$inlined$forActivityResult$default$1(v4_2));
            return;
        } else {
            return;
        }
    }

    public void b(com.yunke.common.net.request.MaterialLabelSettingBody p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.a).E(p2);
        return;
    }
}
