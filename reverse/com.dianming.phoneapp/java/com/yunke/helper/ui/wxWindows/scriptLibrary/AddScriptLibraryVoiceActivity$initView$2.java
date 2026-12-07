package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddScriptLibraryVoiceActivity$initView$2 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity a;

    AddScriptLibraryVoiceActivity$initView$2(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity v3_4 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.L(this.a);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity v0 = 0;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            v3_4 = 0;
        }
        if (v3_4.exists()) {
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity v3_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.L(this.a);
            if (v3_2 != null) {
                v0 = v3_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recordedFile");
            }
            v0.delete();
        }
        this.a.finish();
        return;
    }
}
