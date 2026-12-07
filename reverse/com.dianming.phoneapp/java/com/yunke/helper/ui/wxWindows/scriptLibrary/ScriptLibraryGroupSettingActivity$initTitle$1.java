package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryGroupSettingActivity$initTitle$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity a;

    ScriptLibraryGroupSettingActivity$initTitle$1(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p3)
    {
        com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("resultCode", Integer.valueOf(1))}));
        return;
    }

    public void onTitleRightClick(android.view.View p1)
    {
        return;
    }
}
