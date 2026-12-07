package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddScriptLibraryVoiceActivity$onClick$1$onDenied$1 implements com.yunke.common.dialog.DialogCommonText$CommonTextConfirmListener {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity b;
    final synthetic java.util.List c;

    AddScriptLibraryVoiceActivity$onClick$1$onDenied$1(boolean p1, com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (this.a) {
            com.hjq.permissions.g0.y(this.b, this.c);
        }
        return;
    }
}
