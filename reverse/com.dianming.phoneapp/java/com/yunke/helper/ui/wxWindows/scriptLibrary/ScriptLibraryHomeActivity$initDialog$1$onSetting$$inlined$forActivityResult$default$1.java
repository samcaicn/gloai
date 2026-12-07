package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryHomeActivity$initDialog$1$onSetting$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity a;

    public ScriptLibraryHomeActivity$initDialog$1$onSetting$$inlined$forActivityResult$default$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p2)
    {
        p2.getData();
        com.yunke.util.j.c("ScriptLibrary", "----forActivityResult---");
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity.N(this.a).j();
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
