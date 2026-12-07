package com.yunke.helper.ui.wxWindows.scriptLibrary;
final class AddScriptLibraryVoiceActivity$playRecordedAudio$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity a;

    AddScriptLibraryVoiceActivity$playRecordedAudio$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        com.yunke.util.LogUtils v0_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.audioWaveView.g();
        com.yunke.util.LogUtils v0_2 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.audioWaveView.setVolumeLevel(0);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.S(this.a, 0, 1, 0);
        com.yunke.util.LogUtils.a.c("播放完成");
        return;
    }
}
