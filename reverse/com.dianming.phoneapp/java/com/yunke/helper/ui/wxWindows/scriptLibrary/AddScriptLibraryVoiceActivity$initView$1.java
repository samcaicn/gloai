package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class AddScriptLibraryVoiceActivity$initView$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity a;

    AddScriptLibraryVoiceActivity$initView$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).floatValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(float p3)
    {
        com.yunke.view.AudioWaveView v0_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.audioWaveView.setVolumeLevel((p3 * 1077936128));
        return;
    }
}
